
package com.rays.service;

import java.util.HashMap;

import javax.mail.internet.MimeMessage;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import com.rays.dto.UserDTO;
import com.rays.util.EmailBuilder;
import com.rays.util.EmailMessage;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;
   
//    public void sendWelcomeEmail(UserDTO dto) {
//
//        EmailMessage email = new EmailMessage();
//
//        email.setTo(dto.getLoginId());
//        email.setSubject("Welcome to Rays Technologies");
//        email.setMessage(
//            EmailBuilder.getUserRegistrationMessage(
//                new HashMap<String, String>() {{
//                    put("firstName", dto.getFirstName());
//                    put("lastName", dto.getLastName());
//                }}
//            )
//        );
//        email.setMessageType(EmailMessage.HTML_MSG);
//
//        sendEmail(email);
//    }

   
    public void sendEmail(EmailMessage emailMessage) {

        try {

            MimeMessage mimeMessage = mailSender.createMimeMessage();

            MimeMessageHelper helper =
                    new MimeMessageHelper(mimeMessage, true, "UTF-8");

            helper.setTo(emailMessage.getTo());

            if (emailMessage.getFrom() != null) {
                helper.setFrom(emailMessage.getFrom());
            }

            if (emailMessage.getCc() != null) {
                helper.setCc(emailMessage.getCc());
            }

            if (emailMessage.getBcc() != null) {
                helper.setBcc(emailMessage.getBcc());
            }

            helper.setSubject(emailMessage.getSubject());

            boolean isHtml =
                    emailMessage.getMessageType() == EmailMessage.HTML_MSG;

            helper.setText(emailMessage.getMessage(), isHtml);

            mailSender.send(mimeMessage);

        } catch (Exception e) {
            throw new RuntimeException("Failed to send email", e);
        }
    }
}
