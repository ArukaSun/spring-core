package org.example;


import org.springframework.stereotype.Service;

//@Service
public class UserMessageService {
    public String createMessage(String name) {
        return "Hello " + name + ", welcome!" ;

    }
}
