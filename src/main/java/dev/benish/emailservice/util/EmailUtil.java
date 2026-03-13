package dev.benish.emailservice.util;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.mail.Authenticator;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import java.util.Properties;

@Component
public class EmailUtil {

    @Value("${email.password}")
    private String password;
    @Value("${email.fromEmail}")
    private String fromEmail;

    /*
     Link for generating app password in gmail after enable 2step verification
     https://myaccount.google.com/apppasswords
     */
    public Session getEmailConfig(){
        System.out.println("Get Email Config : Gmail App Password "+password);
     /**
         Outgoing Mail (SMTP) Server
         requires TLS or SSL: smtp.gmail.com (use authentication)
         Use Authentication: Yes
         Port for TLS/STARTTLS: 587
         */
            //final String fromEmail = "benishvijay1@gmail.com"; //requires valid gmail id
            //final String password = "password"; // correct password for gmail id
           // final String toEmail = "myemail@yahoo.com"; // can be any email id
            Properties props = new Properties();
            props.put("mail.smtp.host", "smtp.gmail.com"); //SMTP Host
            props.put("mail.smtp.port", "587"); //TLS Port
            props.put("mail.smtp.auth", "true"); //enable authentication
            props.put("mail.smtp.starttls.enable", "true"); //enable STARTTLS

            //create Authenticator object to pass in Session.getInstance argument
            Authenticator auth = new Authenticator() {
                //override the getPasswordAuthentication method
                protected PasswordAuthentication getPasswordAuthentication() {
                    return new PasswordAuthentication(fromEmail, password);
                }
            };
            Session session = Session.getInstance(props, auth);
            return session;
        }
    }


