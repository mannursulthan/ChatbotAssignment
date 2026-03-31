package com.chatbot.demo;

import org.springframework.stereotype.Service;

@Service
public class ServiceLayer {
    public String getreply(String message)
    {
        if(message==null)
        {
            return "Invalid message";  //if string is empty then it returns
        }
        message=message.toLowerCase();  //converting to lowercase to avoid conflicts
        switch(message)
        {
            case "hii": return "Hello";
            case "bye":return "GoodBye";
            default: return "wait for reply"; //if two cases are are not match then default one is returned
        }
    }
}
