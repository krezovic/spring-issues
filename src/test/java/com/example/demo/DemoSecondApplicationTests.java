package com.example.demo;

import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.test.annotation.DirtiesContext;

import java.time.Duration;

import static org.awaitility.Awaitility.await;

@Slf4j
@SpringBootTest
@DirtiesContext
class DemoSecondApplicationTests {
    @Autowired
    private JmsTemplate jmsTemplate;

    @Test
    void contextLoads() {
        var resolver = jmsTemplate.getDestinationResolver();
        var destination = jmsTemplate.execute(session -> resolver.resolveDestinationName(session, "test", false));

        jmsTemplate.send(destination, session -> session.createTextMessage("message 2"));
        await().atMost(Duration.ofSeconds(10)).until(() -> TestJmsListener.messages.contains("message 2"));
    }
}
