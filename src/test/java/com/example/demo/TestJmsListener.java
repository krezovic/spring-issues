package com.example.demo;

import lombok.extern.slf4j.Slf4j;
import org.springframework.jms.annotation.EnableJms;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Component;

import java.util.Set;
import java.util.concurrent.ConcurrentSkipListSet;

@Slf4j
@EnableJms
@Component
public class TestJmsListener {
    public static final Set<String> messages = new ConcurrentSkipListSet<>();

    @JmsListener(destination = "test")
    public void listen(Message<String> msg) {
        log.info("Message received: {}", msg);
        messages.add(msg.getPayload());
    }
}
