package com.chatbot.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;



@RestController
public class Controller {

    @Autowired //nothing but dependency injection
    public ServiceLayer servicelayer;
    @PostMapping("/Webhook")
    public String displaymsg(@RequestBody Model msg) {
        

        System.out.println("recieved Message:"+msg.getMessage());
        String reply=servicelayer.getreply(msg.getMessage());
        
        return reply;
    }
    
    
    
}
