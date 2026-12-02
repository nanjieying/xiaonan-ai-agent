package cn.xiaonan.datasource.support;

import cn.xiaonan.datasource.model.ColumnStructure;
import cn.xiaonan.datasource.model.DatabaseStructure;
import cn.xiaonan.datasource.model.TableStructure;
import cn.hutool.core.util.StrUtil;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.springframework.stereotype.Component;

/**
 * 数据库表结构内省器。
 *
 * <p>使用 {@link DriverManager} 打开一次性连接，并通过
 * {@link DatabaseMetaData} 读取表、列、主键与注释。</p>
 *
 * @since 2026/8/27
 */
@Component
public class DatabaseIntrospector {

    /**
     * 内省数据库表结构。
     *
     * @param dbType 数据库类型
     * @param url 连接 URL
     * @param username 用户名
     * @param password 密码
     * @param schema 目标 schema（Oracle / PostgreSQL 使用，可为空）
     */
    public DatabaseStructure introspect(String dbType, String url, String username, String password, String schema) throws SQLException {
        DatasourceType type = DatasourceType.fromCode(dbType);
        if (type == null) {
            throw new SQLException("不支持的数据库类型: " + dbType);
        }

        try (Connection connection = open(url, username, password, type)) {
            String schemaName = resolveSchema(type, schema);
            type.configureConnectionSchema(connection, schemaName);
            DatabaseMetaData metaData = connection.getMetaData();
            String catalog = resolveCatalog(connection, type);
            String schemaPattern = schemaName;
            if (type == DatasourceType.POSTGRESQL) {
                schemaPattern = escapeMetadataPattern(schemaName, metaData.getSearchStringEscape());
            }

            try (ResultSet tableRs = metaData.getTables(catalog, schemaPattern, "%", new String[]{"TABLE"})) {
                if (type == DatasourceType.POSTGRESQL) {
                    return new DatabaseStructure(readPostgresTables(
                            metaData, catalog, schemaName, schemaPattern, tableRs));
                }
                List<TableStructure> tables = new ArrayList<>();
                while (tableRs.next()) {
                    String tableName = tableRs.getString("TABLE_NAME");
                    String tableComment = tableRs.getString("REMARKS");
                    List<ColumnStructure> columns = readColumns(metaData, catalog, schemaName, tableName);
                    if (columns.isEmpty()) {
                        continue;
                    }
                    tables.add(new TableStructure(tableName, tableComment, columns));
                }
                return new DatabaseStructure(tables);
            }
        }
    }

    private List<TableStructure> readPostgresTables(
            DatabaseMetaData metaData,
            String catalog,
            String schemaName,
            String schemaPattern,
            ResultSet tableRs) throws SQLException {
        Map<String, String> tableComments = new LinkedHashMap<>();
        while (tableRs.next()) {
            tableComments.put(tableRs.getString("TABLE_NAME"), tableRs.getString("REMARKS"));
        }
        if (tableComments.isEmpty()) {
            return List.of();
        }

        Map<String, Set<String>> primaryKeysByTable = new HashMap<>();
        // pgJDBC 的表名参数为 null 时，返回指定模式的所有主键。
        try (ResultSet keyRs = metaData.getPrimaryKeys(catalog, schemaName, null)) {
            while (keyRs.next()) {
                primaryKeysByTable.computeIfAbsent(keyRs.getString("TABLE_NAME"), name -> new HashSet<>())
                        .add(keyRs.getString("COLUMN_NAME"));
            }
        }

        Map<String, List<ColumnStructure>> columnsByTable = new HashMap<>();
        try (ResultSet columnRs = metaData.getColumns(catalog, schemaPattern, "%", "%")) {
            while (columnRs.next()) {
                String tableName = columnRs.getString("TABLE_NAME");
                if (tableComments.containsKey(tableName)) {
                    ColumnStructure column = readColumn(columnRs, primaryKeysByTable.getOrDefault(tableName, Set.of()));
                    columnsByTable.computeIfAbsent(tableName, name -> new ArrayList<>()).add(column);
                }
            }
        }

        List<TableStructure> tables = new ArrayList<>();
        for (Map.Entry<String, String> table : tableComments.entrySet()) {
            List<ColumnStructure> columns = columnsByTable.get(table.getKey());
            if (columns != null) {
                tables.add(new TableStructure(table.getKey(), table.getValue(), columns));
            }
        }
        return tables;
    }

    private List<ColumnStructure> readColumns(
            DatabaseMetaData metaData,
            String catalog,
            String schemaName,
            String tableName) throws SQLException {
        Set<String> primaryKeys = readPrimaryKeys(metaData, catalog, schemaName, tableName);
        Map<String, ColumnStructure> columnMap = new LinkedHashMap<>();
        try (ResultSet columnRs = metaData.getColumns(catalog, schemaName, tableName, "%")) {
            while (columnRs.next()) {
                ColumnStructure column = readColumn(columnRs, primaryKeys);
                columnMap.put(column.name(), column);
            }
        }
        return new ArrayList<>(columnMap.values());
    }

    private ColumnStructure readColumn(ResultSet columnRs, Set<String> primaryKeys) throws SQLException {
        String columnName = columnRs.getString("COLUMN_NAME");
        String dbType = columnRs.getString("TYPE_NAME");
        int size = columnRs.getInt("COLUMN_SIZE");
        return new ColumnStructure(
                columnName,
                normalizeType(dbType, size),
                size,
                columnRs.getString("REMARKS"),
                primaryKeys.contains(columnName),
                columnRs.getInt("NULLABLE") != DatabaseMetaData.columnNoNulls
        );
    }

    private Set<String> readPrimaryKeys(
            DatabaseMetaData metaData,
            String catalog,
            String schemaName,
            String tableName) throws SQLException {
        Set<String> primaryKeys = new HashSet<>();
        try (ResultSet rs = metaData.getPrimaryKeys(catalog, schemaName, tableName)) {
            while (rs.next()) {
                primaryKeys.add(rs.getString("COLUMN_NAME"));
            }
        }
        return primaryKeys;
    }

    /**
     * 打开连接。
     */
    private Connection open(String url, String username, String password, DatasourceType type) throws SQLException {
        try {
            Class.forName(type.driverClass());
        } catch (ClassNotFoundException ex) {
            throw new SQLException("未找到 JDBC 驱动: " + type.driverClass(), ex);
        }
        return DriverManager.getConnection(url, username, password);
    }

    private String resolveCatalog(Connection connection, DatasourceType type) throws SQLException {
        return switch (type) {
            case MYSQL, POSTGRESQL, SQLSERVER -> connection.getCatalog();
            case ORACLE -> null;
        };
    }

    private String resolveSchema(DatasourceType type, String schema) {
        return switch (type) {
            case MYSQL, ORACLE -> StrUtil.blankToDefault(schema, null);
            case POSTGRESQL -> DatasourceType.resolvePostgresSchema(schema);
            case SQLSERVER -> StrUtil.blankToDefault(schema, "dbo");
        };
    }

    private String escapeMetadataPattern(String name, String escape) {
        return name.replace(escape, escape + escape)
                .replace("%", escape + "%")
                .replace("_", escape + "_");
    }

    /**
     * 归一化数据类型，保留长度。
     */
    private String normalizeType(String typeName, int size) {
        if (StrUtil.isBlank(typeName)) {
            return "UNKNOWN";
        }
        String upper = typeName.toUpperCase(Locale.ROOT);
        // 常见字符类型附加长度，便于前端展示
        if (size > 0 && isLengthType(upper)) {
            return upper + "(" + size + ")";
        }
        return upper;
    }

    private boolean isLengthType(String type) {
        return type.equals("VARCHAR")
                || type.equals("CHAR")
                || type.equals("NVARCHAR")
                || type.equals("NCHAR")
                || type.equals("VARCHAR2")
                || type.equals("NVARCHAR2")
                || type.equals("VARBINARY")
                || type.equals("BINARY");
    }
}
