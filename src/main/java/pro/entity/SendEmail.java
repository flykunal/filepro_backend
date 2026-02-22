package pro.entity;

import java.io.File;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.FileSystemResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import jakarta.mail.internet.MimeMessage;


@Service
public class SendEmail {

    @Autowired
    private JavaMailSender mailSender;

    public void sendEmail(String toEmail, String subject, String body, String attachmentPath) {

        try {

            MimeMessage mimeMessage = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true);

            helper.setFrom("weelscroll@gmail.com");
            helper.setTo(toEmail);
            helper.setSubject(subject);
            helper.setText(body, true); // enable HTML

            if (attachmentPath != null && !attachmentPath.isBlank()) {

                File fileObj = new File(attachmentPath);
                FileSystemResource file = new FileSystemResource(fileObj);

                if (file.exists()) {
                    helper.addAttachment(file.getFilename(), file);
                } else {
                    System.out.println("Attachment file not found: " + attachmentPath);
                }
            }

            mailSender.send(mimeMessage);

            System.out.println("Email sent successfully ✅");

        } catch (Exception e) {
            System.err.println("Email failed ❌");
            e.printStackTrace();
        }
    }
}