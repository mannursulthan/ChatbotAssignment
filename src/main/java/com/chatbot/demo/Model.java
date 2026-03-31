package com.chatbot.demo;

public class Model {
    private String message;
    // to reduce the biolerplate code of getter and setter method we can use lombok package
    //which reduce the code..
    public String getMessage()
    {
        return message;
    }
    public void setMessage(String message)
    {
        this.message=message;
    }

}
