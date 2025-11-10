package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Controller
@RequestMapping("demo")
public class DemoController {
    @GetMapping
    public Mono<ServerResponse> get() {
        return ServerResponse.noContent().build();
    }
}
