package cn.xiaonan.ai.ai.model;

import dev.langchain4j.model.output.structured.Description;
import lombok.Data;

/**
 * 专注和坚持才能胜利
 *
 * @Author xiaonan
 * @Date 2026/1/11 9:00
 * @Version 1.0
 * @Description
 */
@Data
@Description("HTML代码结果")
public class HtmlCodeResult {
    @Description("HTML代码")
    private String htmlCode;
    
    @Description("HTML代码描述")
    private String description;
}
