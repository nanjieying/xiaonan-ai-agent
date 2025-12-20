package cn.xiaonan.ai.exception;

import lombok.Getter;

/**
 * 专注和坚持才能胜利
 *
 * @Author xiaonan
 * @Date 2025/12/20 16:34
 * @Version 1.0
 * @Description
 */
@Getter
public class BusinessException extends RuntimeException {
    
    private final int code;
    
    public BusinessException(int code, String message) {
        super(message);
        this.code = code;
    }
    
    public BusinessException(ErrorCode errorCode) {
        super(errorCode.getMessage());
        this.code = errorCode.getCode();
    }
    
    public BusinessException(ErrorCode errorCode, String message) {
        super(message);
        this.code = errorCode.getCode();
    }
}
