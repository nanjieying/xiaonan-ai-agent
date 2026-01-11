package cn.xiaonan.ai.core;




import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import cn.xiaonan.ai.ai.model.HtmlCodeResult;
import cn.xiaonan.ai.ai.model.MultiFileCodeResult;
import cn.xiaonan.ai.model.enums.CodeGenTypeEnum;
import org.springframework.util.IdGenerator;

import java.io.File;
import java.nio.charset.StandardCharsets;

/**
 * 专注和坚持才能胜利
 *
 * @Author xiaonan
 * @Date 2026/1/11 9:14
 * @Version 1.0
 * @Description 文件保存
 */
public class CodeFileSave {
    
    // 文件保存的根目录
    private static final String FILE_SAVE_ROOT_DIR = System.getProperty("user.dir") + "/tmp/code_output/";
    
    
    /**
     * 保存 Html 文件
     * @param htmlCodeResult
     * @return
     */
    public static File saveHtmlCodeResult(HtmlCodeResult htmlCodeResult) {
        String baseDriPath = buildUniqueDir(CodeGenTypeEnum.HTML.getValue());
        writeToFile(baseDriPath, "index.html", htmlCodeResult.getHtmlCode());
        return new File(baseDriPath);
    }
    
    //保存多文件代码
    
    /**
     *
     * @param result
     * @return
     */
    public static File saveMultiFileCodeResult(MultiFileCodeResult result) {
        String baseDirPath = buildUniqueDir(CodeGenTypeEnum.MULTI_FILE.getValue());
        writeToFile(baseDirPath, "index.html", result.getHtmlCode());
        writeToFile(baseDirPath, "style.css", result.getCssCode());
        writeToFile(baseDirPath, "script.js", result.getJsCode());
        return new File(baseDirPath);
    }
    /**
     *
     * @param bizType 代码生成类型
     * @return
     */
    private static String buildUniqueDir(String bizType) {
        String uniqueDirName = StrUtil.format("{}_{},",bizType, IdUtil.getSnowflakeNextIdStr());
        String dirPath = FILE_SAVE_ROOT_DIR + File.separator + uniqueDirName;
        FileUtil.mkdir(dirPath);
        return dirPath;
    }
    
    /**
     * 保存单个文件
     * @param dirPath
     * @param fileName
     * @param content
     */
    public static void writeToFile(String dirPath, String fileName, String content) {
        // file.separator 是在不同的系统都会兼容
        String filepath = dirPath + File.separator + fileName;
        // 写入文件
        FileUtil.writeString(content, filepath, StandardCharsets.UTF_8);
    }
}
