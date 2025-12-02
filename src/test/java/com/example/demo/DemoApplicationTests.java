package com.example.demo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webtestclient.autoconfigure.AutoConfigureWebTestClient;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.core.io.buffer.DataBufferUtils;
import org.springframework.test.web.reactive.server.WebTestClient;

import java.time.Duration;

import static org.assertj.core.api.Assertions.assertThat;

@AutoConfigureWebTestClient
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class DemoApplicationTests {
    @Autowired
    private WebTestClient client;

    @Test
    void contextLoads() {
        var res = client.mutate()
                .responseTimeout(Duration.ofSeconds(10))
                .build()
                .get()
                .uri("download")
                .exchange()
                .expectStatus()
                .isOk();

        res.returnResult(DataBuffer.class).getResponseBody().map(DataBufferUtils::release).blockLast();
    }

    @Test
    void contextLeaks() {
      var body = client.mutate()
                .responseTimeout(Duration.ofSeconds(10))
                .build()
                .get()
                .uri("download")
                .exchange()
                .expectStatus()
                .isOk()
                .returnResult()
                .getResponseBodyContent();

      assertThat(body).isNotEmpty();
    }
}
