package com.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.context.WebServerInitializedEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class App implements ApplicationListener<WebServerInitializedEvent> {

    private volatile int actualPort = -1;

    public static void main(String[] args) {
        SpringApplication.run(App.class, args);
    }

    @Override
    public void onApplicationEvent(WebServerInitializedEvent event) {
        this.actualPort = event.getWebServer().getPort();
    }

    @GetMapping("/")
    public String home() {
        return "java-port-serverport (server.port=9090, actual=" + actualPort + ")";
    }
}
