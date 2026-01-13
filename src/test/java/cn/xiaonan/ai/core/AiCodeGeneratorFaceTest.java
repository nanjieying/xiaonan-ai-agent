package cn.xiaonan.ai.core;

import cn.xiaonan.ai.model.enums.CodeGenTypeEnum;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import reactor.core.publisher.Flux;

import java.io.File;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * 专注和坚持才能胜利
 *
 * @Author xiaonan
 * @Date 2026/1/11 9:56
 * @Version 1.0
 * @Description
 */
@SpringBootTest
class AiCodeGeneratorFaceTest {
    
    @Resource
    private AiCodeGeneratorFace aiCodeGeneratorFace;
    
    @Test
    void generateAndSaveCode() {
        
        File file = aiCodeGeneratorFace.generateAndSaveCode("生产一个登录页面,总共不超过20行代码", CodeGenTypeEnum.HTML);
        Assertions.assertNotNull(file);
    }
    
    
    @Test
    void generateAndSaveCodeStream() {
        
        Flux<String> stringFlux = aiCodeGeneratorFace.generateAndSaveCodeStream("生产一个登录页面,总共不超过20行代码", CodeGenTypeEnum.HTML);
        
        List<String> block = stringFlux.collectList().block();
        Assertions.assertNotNull(block);
        String join = String.join("", block);
        Assertions.assertNotNull(join);
        
        
    }
    
}