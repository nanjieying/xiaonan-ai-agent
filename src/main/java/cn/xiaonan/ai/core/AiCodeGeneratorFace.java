package cn.xiaonan.ai.core;

import cn.xiaonan.ai.ai.AiCodeGeneratorService;
import cn.xiaonan.ai.ai.model.HtmlCodeResult;
import cn.xiaonan.ai.ai.model.MultiFileCodeResult;
import cn.xiaonan.ai.exception.BusinessException;
import cn.xiaonan.ai.exception.ErrorCode;
import cn.xiaonan.ai.model.enums.CodeGenTypeEnum;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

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
    
    private File generateAndSaveHtmlCode(String userMessage) {
        HtmlCodeResult htmlCodeResult = aiCodeGeneratorService.generateHtmlCode(userMessage);
        return CodeFileSave.saveHtmlCodeResult(htmlCodeResult);
        
    }
    
    private File generateAndSaveMultiFileCode(String userMessage) {
        MultiFileCodeResult multiFileCodeResult = aiCodeGeneratorService.generateMultiFileCode(userMessage);
        return CodeFileSave.saveMultiFileCodeResult(multiFileCodeResult);
        
    }
}
