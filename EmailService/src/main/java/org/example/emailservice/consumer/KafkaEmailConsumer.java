package org.example.emailservice.consumer;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.emailservice.dto.EmailDTO;
import org.example.emailservice.utility.EmailUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import javax.mail.Authenticator;
import javax.mail.Session;
import java.util.Properties;

@Component
public class KafkaEmailConsumer {

    @Value("${mail.from.email}")
    private String username;

    @Value("${mail.from.password}")
    private String password;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private EmailUtil emailUtil;

    @KafkaListener(topics = {"signup","login"}, groupId = "emailservice")
    public void sendEmail(String message) {

        try{

            EmailDTO emailDTO = objectMapper.readValue(message,EmailDTO.class);

            Properties props = new Properties();
            props.put("mail.smtp.host", "smtp.gmail.com");
            props.put("mail.smtp.port", "587");
            props.put("mail.smtp.auth", "true");
            props.put("mail.smtp.starttls.enable", "true");

            Authenticator auth = new javax.mail.Authenticator() {
                protected javax.mail.PasswordAuthentication getPasswordAuthentication() {
                    return new javax.mail.PasswordAuthentication(username, password);
                }
            };

            Session session = Session.getInstance(props, auth);

            emailUtil.sendEmail(session, emailDTO.getTo(), emailDTO.getSubject(), emailDTO.getBody());

        }
        catch (JsonMappingException e) {
            throw new RuntimeException(e);
        }
        catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }
}
