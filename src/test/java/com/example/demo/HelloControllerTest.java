package com.example.demo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
public class HelloControllerTest {

    @LocalServerPort
    int port;

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void helloReturns200() {
        ResponseEntity<String> res = restTemplate.getForEntity("http://localhost:" + port + "/", String.class);
        assertEquals(200, res.getStatusCodeValue());
        assertEquals("Hello, World", res.getBody());
    }

    @Test
    void brokenReturns500() {
        ResponseEntity<String> res = restTemplate.getForEntity("http://localhost:" + port + "/broken", String.class);
        assertEquals(500, res.getStatusCodeValue());
    }
}
