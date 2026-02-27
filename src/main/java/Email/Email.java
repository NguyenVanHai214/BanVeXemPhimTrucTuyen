package Email;

import java.util.Properties;
import jakarta.mail.Authenticator;
import jakarta.mail.Message;
import jakarta.mail.PasswordAuthentication;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;

public class Email {
    private static final String fromEmail = "luxcine.vn@gmail.com"; 
    private static final String password = "nffh rzwg sfpb foae";

    public static void sendEmail(String toEmail, String subject, String body) {
        try {
            // Cấu hình SMTP
            Properties props = new Properties();
            props.put("mail.smtp.host", "smtp.gmail.com");
            props.put("mail.smtp.port", "587");
            props.put("mail.smtp.auth", "true");
            props.put("mail.smtp.starttls.enable", "true");
            // Thêm dòng này để fix lỗi SSL/TLS trên một số phiên bản Java mới
            props.put("mail.smtp.ssl.protocols", "TLSv1.2");

            // Tạo session
            Session session = Session.getInstance(props, new Authenticator() {
                protected PasswordAuthentication getPasswordAuthentication() {
                    return new PasswordAuthentication(fromEmail, password);
                }
            });

            // Tạo message
            MimeMessage message = new MimeMessage(session);
            
            // Set người gửi (Thêm UTF-8 để chữ Luxcine không bị lỗi font nếu có dấu)
            message.setFrom(new InternetAddress(fromEmail, "Luxcine", "UTF-8"));
            
            // Set người nhận
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(toEmail));
            
            // Set tiêu đề (Thêm UTF-8 để hiển thị tiếng Việt)
            message.setSubject(subject, "UTF-8");

            // --- QUAN TRỌNG NHẤT: SỬA ĐOẠN NÀY ---
            // Thay vì setText(body), ta dùng setContent với kiểu text/html
            message.setContent(body, "text/html; charset=UTF-8");
            // -------------------------------------

            // Gửi mail
            Transport.send(message);
            System.out.println("📩 Email HTML đã gửi thành công tới: " + toEmail);

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("❌ Lỗi gửi mail: " + e.getMessage());
        }
    }
}