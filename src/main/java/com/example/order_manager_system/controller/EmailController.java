package com.example.order_manager_system.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.order_manager_system.dto.FeedbackDto;
import com.example.order_manager_system.service.EmailService;

import jakarta.mail.MessagingException;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;




@Controller
@RequestMapping("/users")
@RequiredArgsConstructor
public class EmailController {
    private final EmailService emailService;

    @GetMapping("/send-email")
    @ResponseBody //để cho return "" ở cuối
    public String sendEmail() {
        String to = "mdat93972@gmail.com";
        String subject = "Test gửi Email";
        String body = """
        Gửi người dùng,
        Đây là một email mẫu với mục đích kiểm thử chức năng

        Trân trọng,
        Quản trị hệ thống.
        """;

        emailService.sendEmail(to, subject, body);
        return "Emaill sent successfully!";
    }

    @GetMapping("/send-html-email")
    @ResponseBody
    public String sendHtmlEmail() {
        String to = "mdat93972@gmail.com";
        String subject = "Test gửi HTML Email";
        String htmlBody = """
        <h1>Gửi người dùng</h1>
        <p>Đây là mẫu HTML Email kiểm thử!!!</p>
        <p>Trân trọng, <br>Quản trị hệ thống.</p>
        """;
        try{//service ném ra lỗi nên controller phải bắt lỗi và xử lí
            emailService.sendHtmlEmail(to, subject, htmlBody);
        } catch(MessagingException e){
            e.printStackTrace();
            return "Error sending HTML Email!";
        }
       
        return "HTML Email sent successfully";
    }
    @GetMapping("/send-attachment-email")
    @ResponseBody
    public String sendEmailWithAttachment() {
        String to = "mdat93972@gmail.com";
        String subject = "Test Email kèm tệp đính kèm";
        String body = """
        Gửi người dùng,
        Đây là một Email kèm tệp đính kèm với mục đích kiểm thử chức năng

        Trân trọng,
        Quản trị hệ thống.
        """;
        String attachmentPath = "D:/Photo/embes_2y_01.jpg";

        try{
            emailService.sendEmailWithAttachment(to, subject, body, attachmentPath);
        } catch (MessagingException e){
            e.printStackTrace();
            return "Error sending attachment email";
        }
        return "Attachment Email sent successfully";
    }

    @GetMapping("/feedback")
    public String showFeedbackForm() {
        return "email/feedback";
    }

    @PostMapping("/feedback")
    public String postFeedback(@ModelAttribute FeedbackDto feedbackDto) {
        String content = """
        Xin chào %s,

        Cảm ơn bạn đã dành thời gian gửi phản hồi cho chúng tôi!

        Chúng tôi đã ghi nhận ý kiến của bạn với nội dung như sau:

        **%s**

        Những đóng góp của bạn là nguồn động lực để chúng tôi không ngừng cải thiện chất lượng dịch vụ và mang đến trải nghiệm tốt hơn.

        Trân trọng,
        **Đội ngũ Quản trị Hệ thống**
        """;

        emailService.sendEmail(
            feedbackDto.getEmail(),
            feedbackDto.getSubject(),
            String.format(content, 
                feedbackDto.getName(), 
                feedbackDto.getFeedback()));

        return "redirect:/users/feedback";
    }
    

    
    
}
