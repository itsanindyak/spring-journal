package net.engineeringdigest.journalApp.services;

import net.engineeringdigest.journalApp.service.MailService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles("dev")
public class MailServiceTests {

    @Autowired
    public MailService mailService;

    @Test
    public void sendMailTest(){
        mailService.sendMail("iankoley04@gmail.com",
                "hello fron test java",
                "kemon??"
        );
    }
}
