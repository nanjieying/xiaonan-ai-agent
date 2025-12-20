package cn.xiaonan.ai.common;

import cn.xiaonan.ai.exception.ErrorCode;
import lombok.Data;

import java.io.Serializable;

/**
 * 专注和坚持才能胜利
 *
 * @Author xiaonan
 * @Date 2025/12/20 16:39
 * @Version 1.0
 * @Description
 */
@Data
public class BaseResponse<T> implements Serializable {
    
    private int code;
    
    private T data;
    
    private String message;
    
    public BaseResponse(int code, T data, String message) {
        this.code = code;
        this.data = data;
        this.message = message;
    }
    
    public BaseResponse(int code, T data) {
        this(code, data, "");
    }
    
    public BaseResponse(ErrorCode errorCode) {
        this(errorCode.getCode(), null, errorCode.getMessage());
    }
}
