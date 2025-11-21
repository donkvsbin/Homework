package cn.cdut.springboot.common;

public class Result {
    private String code;

    private String msg;

    private Object data;

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public Object getData() {
        return data;
    }

    public void setData(Object data) {
        this.data = data;
    }

    @Override
    public String toString() {
        return "Result{" +
                "code='" + code + '\'' +
                ", msg='" + msg + '\'' +
                ", data=" + data +
                '}';
    }

    public static Result success(){
        Result r = new Result();
        r.setCode("200");
        r.setMsg("成功");
        return r;
    }

    public static Result success(Object data){
        Result r = success();
        r.setData(data);
        return r;
    }

    public static Result error(){
        return error("500","系统错误");
    }
    public static Result error(String code,String msg){
        Result r = new Result();
        r.setCode(code);
        r.setMsg(msg);
        return r;
    }


}
