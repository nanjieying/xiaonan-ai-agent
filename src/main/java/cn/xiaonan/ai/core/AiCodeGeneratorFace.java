package cn.xiaonan.ai.core;

import cn.xiaonan.ai.ai.AiCodeGeneratorService;
import cn.xiaonan.ai.ai.model.HtmlCodeResult;
import cn.xiaonan.ai.ai.model.MultiFileCodeResult;
import cn.xiaonan.ai.exception.BusinessException;
import cn.xiaonan.ai.exception.ErrorCode;
import cn.xiaonan.ai.model.enums.CodeGenTypeEnum;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

import java.io.File;

/**
 * 专注和坚持才能胜利
 *
 * @Author xiaonan
 * @Date 2026/1/11 9:43
 * @Version 1.0
 * @Description AI门面模式
 */
@Service
@Slf4j
public class AiCodeGeneratorFace {
    
    @Resource
    private AiCodeGeneratorService aiCodeGeneratorService;
    
    /**
     * 生成代码并保存,统一生成
     * @param userMessage
     * @param codeGenTypeEnum
     * @return
     */
    public File generateAndSaveCode(String userMessage, CodeGenTypeEnum codeGenTypeEnum) {
        
        if (codeGenTypeEnum == null) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "请选择生成代码的模式");
        }
        return switch (codeGenTypeEnum) {
            case HTML -> generateAndSaveHtmlCode(userMessage);
            case MULTI_FILE -> generateAndSaveMultiFileCode(userMessage);
            default -> {
                String errorMessage = "不支持的生成模式：" + codeGenTypeEnum.getValue();
                throw new BusinessException(ErrorCode.PARAMS_ERROR, errorMessage);
            }
        };
    }
    
    /**
     * 生成代码并保存,统一生成 (流式)
     * @param userMessage
     * @param codeGenTypeEnum
     * @return
     */
    public Flux<String> generateAndSaveCodeStream(String userMessage, CodeGenTypeEnum codeGenTypeEnum) {
        
        if (codeGenTypeEnum == null) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "请选择生成代码的模式");
        }
        return switch (codeGenTypeEnum) {
            case HTML -> generateAndSaveHtmlCodeStream(userMessage);
            case MULTI_FILE -> generateAndSaveMultiFileCodeStream(userMessage);
            default -> {
                String errorMessage = "不支持的生成模式：" + codeGenTypeEnum.getValue();
                throw new BusinessException(ErrorCode.PARAMS_ERROR, errorMessage);
            }
        };
    }
    
    private Flux<String> generateAndSaveHtmlCodeStream(String userMessage) {
        Flux<String> result = aiCodeGeneratorService.generateHtmlCodeStream(userMessage);
        // 字符串拼接器，用于当流失返回所有代码之后，再保存代码
        StringBuilder codeBuilder = new StringBuilder();
        return result.doOnNext(chunk -> {
            // 实时接收代码片段
            codeBuilder.append(chunk);
        }).doOnComplete(() -> {
            try {
                String string = codeBuilder.toString();
                HtmlCodeResult htmlCodeResult = CodeParser.parseHtmlCode(string);
                File file = CodeFileSave.saveHtmlCodeResult(htmlCodeResult);
                log.info("保存文件成功：{}", file.getAbsolutePath());
            } catch (Exception e) {
                log.error("保存文件失败：{}", e.getMessage());
            }
          
        });
        
    }
    
    private Flux<String> generateAndSaveMultiFileCodeStream(String userMessage) {
        Flux<String> result = aiCodeGeneratorService.generateMultiFileCodeStream(userMessage);
        // 字符串拼接器，用于当流失返回所有代码之后，再保存代码
        StringBuilder codeBuilder = new StringBuilder();
        return result.doOnNext(chunk -> {
            // 实时接收代码片段
            codeBuilder.append(chunk);
        }).doOnComplete(() -> {
            try {
                String string = codeBuilder.toString();
                MultiFileCodeResult multiFileCodeResult = CodeParser.parseMultiFileCode(string);
                File file = CodeFileSave.saveMultiFileCodeResult(multiFileCodeResult);
                log.info("保存文件成功：{}", file.getAbsolutePath());
            } catch (Exception e) {
                log.error("保存文件失败：{}", e.getMessage());
            }
        
        });
    }
    
    private File generateAndSaveHtmlCode(String userMessage) {
        HtmlCodeResult htmlCodeResult = aiCodeGeneratorService.generateHtmlCode(userMessage);
        return CodeFileSave.saveHtmlCodeResult(htmlCodeResult);
        
    }
    
    private File generateAndSaveMultiFileCode(String userMessage) {
        MultiFileCodeResult multiFileCodeResult = aiCodeGeneratorService.generateMultiFileCode(userMessage);
        return CodeFileSave.saveMultiFileCodeResult(multiFileCodeResult);
        
    }
}
