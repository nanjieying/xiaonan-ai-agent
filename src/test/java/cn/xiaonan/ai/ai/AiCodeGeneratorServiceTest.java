package cn.xiaonan.ai.ai;

import cn.xiaonan.ai.ai.model.HtmlCodeResult;
import cn.xiaonan.ai.ai.model.MultiFileCodeResult;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * 专注和坚持才能胜利
 *
 * @Author xiaonan
 * @Date 2026/1/11 0:42
 * @Version 1.0
 * @Description
 */
@SpringBootTest
class AiCodeGeneratorServiceTest {
    
    @Resource
    private AiCodeGeneratorService aiCodeGeneratorService;
    
    @Test
    void generateHtmlCode() {
        HtmlCodeResult result = aiCodeGeneratorService.generateHtmlCode("做个程序员小南的博客，不超过20行");
        System.out.println(result);
        Assertions.assertNotNull(result, "生成的HTML代码不应为null");
    }
    
    @Test
    void generateMultiFileCode() {
        MultiFileCodeResult result = aiCodeGeneratorService.generateMultiFileCode("做个程序员小南的留言板，不超过50行");
        System.out.println(result);
        Assertions.assertNotNull(result, "生成的多文件代码不应为null");
    }
}