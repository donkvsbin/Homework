package cn.cdut.springboot.exception;

public class CustomExcpetion extends RuntimeException{
    private String code;

    private String msg;

    public CustomExcpetion(String code,String msg){
        this.code = code;
        this.msg = msg;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

}
