package com.tb.pro.common.tbToolsCommonResult;

/**
 * 统一服务端封装
 * @author think
 */
public class TbToolsCommonResult<T> {
    private String code;
    private String message;
    private T data;
    private Throwable e;
    /**
     * 返回错误信息
     * @param message 错误信息
     * @return
     */
    public TbToolsCommonResult() {
        this.code =TbToolsCommonResultCode.SUCCESS;
        this.message = "成功";
    }
    
    /**
     * 返回错误信息
     * @param message 错误信息
     * @return
     */
    public TbToolsCommonResult<T> error(String message) {
        this.code =TbToolsCommonResultCode.FAIL;
        this.message = message;
        return this;
    }
    

    /**
     * 返回错误信息
     * @param message 错误信息
     * @return
     */
    public TbToolsCommonResult<T> error(String message,Throwable e) {
    	error(message);
    	this.e = e;
        return this;
    }
    
    /**
     * 返回错误信息
     * @param message 错误信息
     * @return
     */
    public TbToolsCommonResult<T> success(T data) {
        this.code =TbToolsCommonResultCode.SUCCESS;
        this.message = "成功";
        this.data = data;
        return this;
    }
    
    /**
     * 返回错误信息
     * @param message 错误信息
     * @return
     */
    public TbToolsCommonResult<T> transErrorData(TbToolsCommonResult<?> resultServiceV2Source) {
        this.code =resultServiceV2Source.getCode();
        this.message = resultServiceV2Source.getMessage();
        return this;
    }
    
    public TbToolsCommonResult<T> setCode(String code) {
        this.code = code;
        return this;
    }

    public String getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }

    public TbToolsCommonResult<T> setMessage(String message) {
        this.message = message;
        return this;
    }

    public T getData() {
        return data;
    }

    public TbToolsCommonResult<T> setData(T data) {
        this.data = data;
        return this;
    }

    public boolean isSuccess() {
        return this.code == TbToolsCommonResultCode.SUCCESS;
    }

	public Throwable getE() {
		return e;
	}

	public TbToolsCommonResult<T> setE(Throwable e) {
		this.e = e;
		return this;
	}

	
}
