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
@Description("生成多个代码文件的结果")
public class MultiFileCodeResult {
    
    @Description("HTML代码")
    private String htmlCode;
    
    @Description("CSS代码")
    private String cssCode;
    
    @Description("JS代码")
    private String jsCode;
    
    @Description("描述")
    private String description;
}
