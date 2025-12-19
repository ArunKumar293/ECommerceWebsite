package org.example.emailservice.consumer;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.emailservice.dto.EmailDTO;
import org.example.emailservice.utility.EmailUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import javax.mail.Authenticator;
import javax.mail.Session;
import java.util.Properties;

@Component
public class KafkaEmailConsumer {

    @Autowired
    private ObjectMapper objectMapper;

    @KafkaListener(topics = {"signup","login"}, groupId = "emailservice")
    public void sendEmail(String message) {

        try{

            EmailDTO emailDTO = objectMapper.readValue(message,EmailDTO.class);

            Properties props = new Properties();
            props.put("mail.smtp.host", "smtp.gmail.com"); //SMTP Host
            props.put("mail.smtp.port", "587"); //TLS Port
            props.put("mail.smtp.auth", "true"); //enable authentication
            props.put("mail.smtp.starttls.enable", "true"); //enable STARTTLS

            Authenticator auth = new javax.mail.Authenticator() {
                protected javax.mail.PasswordAuthentication getPasswordAuthentication() {
                    return new javax.mail.PasswordAuthentication("arunkumar2932000@gmail.com", "cqbw dqcu odmp ntzv");
                }
            };

            Session session = Session.getInstance(props, auth);

            EmailUtil.sendEmail(session, emailDTO.getTo(), emailDTO.getSubject(), emailDTO.getBody());

        }
        catch (JsonMappingException e) {
            throw new RuntimeException(e);
        }
        catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }
}
