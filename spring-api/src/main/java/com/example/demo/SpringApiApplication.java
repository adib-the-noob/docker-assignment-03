package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@RestController
public class SpringApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringApiApplication.class, args);
    }

    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }

    @GetMapping("/")
    public String home() {
        return """
                <html>
                <head><title>Spring Boot + FastAPI Demo</title></head>
                <body>
                    <h1>Spring Boot Application</h1>
                    <p><a href="/hello">Hello Endpoint</a></p>
                    <p><a href="/call-fastapi">Call FastAPI Health</a></p>
                    <p><a href="/fastapi-secrets">Get FastAPI Secrets</a></p>
                </body>
                </html>
                """;
    }

    @GetMapping("/hello")
    public String hello() {
        return "Hello, world!";
    }

    @GetMapping("/call-fastapi")
    public String callFastApi() {
        try {
            RestTemplate restTemplate = new RestTemplate();
            // Call FastAPI server (py_app container is accessible by container name in Docker network)
            String fastApiUrl = "http://py_app:8080/heath"; // Use container name for inter-container communication
            String response = restTemplate.getForObject(fastApiUrl, String.class);
            return """
                    <html>
                    <head><title>FastAPI Health Response</title></head>
                    <body>
                        <h1>FastAPI Health Check Response</h1>
                        <p><strong>Response from FastAPI:</strong></p>
                        <pre>%s</pre>
                        <p><a href="/">Back to Home</a></p>
                    </body>
                    </html>
                    """.formatted(response);
        } catch (Exception e) {
            return "Error calling FastAPI: " + e.getMessage();
        }
    }

    @GetMapping("/fastapi-secrets")
    public String getFastApiSecrets() {
        try {
            RestTemplate restTemplate = new RestTemplate();
            // Call FastAPI secrets endpoint
            String fastApiUrl = "http://py_app:8080/secrets";
            String response = restTemplate.getForObject(fastApiUrl, String.class);
            return """
                    <html>
                    <head><title>FastAPI Secrets Response</title></head>
                    <body>
                        <h1>FastAPI Secrets Response</h1>
                        <p><strong>Response from FastAPI /secrets endpoint:</strong></p>
                        <pre>%s</pre>
                        <p><a href="/">Back to Home</a></p>
                    </body>
                    </html>
                    """.formatted(response);
        } catch (Exception e) {
            return """
                    <html>
                    <head><title>Error</title></head>
                    <body>
                        <h1>Error calling FastAPI</h1>
                        <p>%s</p>
                        <p><a href="/">Back to Home</a></p>
                    </body>
                    </html>
                    """.formatted(e.getMessage());
        }
    }
}
