package dev.benish.emailservice.impl;

import dev.benish.emailservice.util.EmailUtil;
import dev.benish.emailservice.service.INotifyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.mail.Message;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

@Service
public class NotifyService implements INotifyService {

    @Autowired
    private EmailUtil emailUtil;

    @Override
    public void sendEmail(String fromEmail, String toEmail, String subject, String body) {
        System.out.println("Send Email triggered .....");
        Session session = emailUtil.getEmailConfig();
        System.out.println("Session Obj retrieved");
        try {
            Message mimeMessage = new MimeMessage(session);

            mimeMessage.setFrom(new InternetAddress(fromEmail));
            mimeMessage.setRecipients(
                    Message.RecipientType.TO,
                    InternetAddress.parse(toEmail)
            );

            mimeMessage.setSubject(subject);
            mimeMessage.setText(body);

            Transport.send(mimeMessage);

            System.out.println("Email Sent Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
