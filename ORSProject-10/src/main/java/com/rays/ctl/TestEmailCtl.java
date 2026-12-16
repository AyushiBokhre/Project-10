
package com.rays.ctl;

import java.util.HashMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.rays.service.EmailService;
import com.rays.util.EmailBuilder;
import com.rays.util.EmailMessage;

@RestController
public class TestEmailCtl {

    @Autowired
    private EmailService emailService;

    @PostMapping("/Email/send")
    public String sendEmail(@RequestParam String to) {

        HashMap<String, String> map = new HashMap<>();

        map.put("firstName", "Ayushi");
        map.put("lastName", "Bokhre");

        String message =
                EmailBuilder.getUserRegistrationMessage(map);

        EmailMessage email = new EmailMessage();

        email.setTo(to);
        email.setSubject("Welcome to ORS Project 10");
        email.setMessage(message);
        email.setMessageType(EmailMessage.HTML_MSG);

        emailService.sendEmail(email);

        return "Email sent successfully";
    }
}
