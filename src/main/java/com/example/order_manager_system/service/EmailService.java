package com.example.order_manager_system.service;

import java.io.File;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class EmailService {
    private final JavaMailSender mailSender;

    public void sendEmail(String to, String subject, String body){
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject(subject); //tiêu đề email
        message.setText(body); //nội dung email

        mailSender.send(message);
    }

    public void sendHtmlEmail(String to, String subject, String htmlBody)
        throws MessagingException{
        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true);

        helper.setTo(to);
        helper.setSubject(subject);
        helper.setText(htmlBody, true);//true để gửi dạng HTML
        
        mailSender.send(message);
    }

    public void sendEmailWithAttachment(String to, String subject, String body, File attachment)
        throws MessagingException{
        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true);

        helper.setTo(to);
        helper.setSubject(subject);
        helper.setText(body);
        helper.addAttachment(attachment.getName(), attachment);
        mailSender.send(message);
    }

    public void sendEmailWithAttachment(String to, String subject, String body, String attachmentPath)
        throws MessagingException{
            File file = new File(attachmentPath);
            sendEmailWithAttachment(to, subject, body, file);
        }
}
