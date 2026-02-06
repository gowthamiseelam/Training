package com.demo.beans;

public class HelloWorld
{
    private String msg;
    public String sayHello(){
        return "Hello World!!";
    }

    public HelloWorld() {
        msg=null;
    }

    public HelloWorld(String msg) {
        this.msg = msg;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    @Override
    public String toString() {
        return "HelloWorld{" +
                "msg='" + msg + '\'' +
                '}';
    }
}
