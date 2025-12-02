package com.example.demo;

import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.reactive.function.BodyExtractors;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;

@Controller
@RequestMapping("download")
public class DemoController {
    private final WebClient webclient;

    public DemoController(WebClient.Builder builder) {
        this.webclient = builder.build();
    }

    @GetMapping
    @ResponseBody
    public Flux<DataBuffer> get() {
        return webclient.get()
                .uri("https://github.com/spring-projects/spring-boot/archive/refs/tags/v4.0.0.zip")
                .exchangeToFlux(res -> res.body(BodyExtractors.toDataBuffers()));
    }
}
