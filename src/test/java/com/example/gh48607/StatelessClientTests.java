package com.example.gh48607;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.restclient.RestTemplateBuilder;
import org.springframework.boot.resttestclient.TestRestTemplate;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureTestRestTemplate;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.MediaType;
import org.springframework.test.context.TestPropertySource;
import org.springframework.web.client.RestClient;

import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureTestRestTemplate
class StatelessClientTests {

    @Nested
    @TestPropertySource(properties = "spring.http.clients.imperative.factory=jdk")
    class JdkClientTests {
        @Autowired private RestClient.Builder restClient;
        @Autowired private RestTemplateBuilder restTemplate;
        @Autowired private TestRestTemplate testRestTemplate;

        @Test
        public void restClient(@LocalServerPort int port) {
            assertTrue(restClient.build().get()
                    .uri("http://localhost:" + port)
                    .retrieve()
                    .toBodilessEntity().getHeaders().containsHeader("Set-Cookie"));
            assertTrue(restClient.build().get()
                    .uri("http://localhost:" + port)
                    .retrieve()
                    .toBodilessEntity().getHeaders().containsHeader("Set-Cookie"));
        }

        @Test
        public void restTemplate(@LocalServerPort int port) {
            assertTrue(restTemplate.build()
                    .getForEntity("http://localhost:" + port, String.class)
                    .getHeaders().containsHeader("Set-Cookie"));
            assertTrue(restTemplate.build()
                    .getForEntity("http://localhost:" + port, String.class)
                    .getHeaders().containsHeader("Set-Cookie"));
        }

        @Test
        public void testRestTemplate() {
            assertTrue(testRestTemplate
                    .getForEntity("/", String.class)
                    .getHeaders().containsHeader("Set-Cookie"));
            assertTrue(testRestTemplate
                    .getForEntity("/", String.class)
                    .getHeaders().containsHeader("Set-Cookie"));
        }
    }

    @Nested
    @TestPropertySource(properties = "spring.http.clients.imperative.factory=jetty")
    class JettyClientTests {
        @Autowired private RestClient.Builder restClient;
        @Autowired private RestTemplateBuilder restTemplate;
        @Autowired private TestRestTemplate testRestTemplate;

        @Test
        public void restClient(@LocalServerPort int port) {
            assertTrue(restClient.build().get()
                    .uri("http://localhost:" + port)
                    .accept(MediaType.TEXT_HTML)
                    .retrieve()
                    .toBodilessEntity().getHeaders().containsHeader("Set-Cookie"));
            assertTrue(restClient.build().get()
                    .uri("http://localhost:" + port)
                    .accept(MediaType.TEXT_HTML)
                    .retrieve()
                    .toBodilessEntity().getHeaders().containsHeader("Set-Cookie"));
        }

        @Test
        public void restTemplate(@LocalServerPort int port) {
            assertTrue(restTemplate.build()
                    .getForEntity("http://localhost:" + port, String.class)
                    .getHeaders().containsHeader("Set-Cookie"));
            assertTrue(restTemplate.build()
                    .getForEntity("http://localhost:" + port, String.class)
                    .getHeaders().containsHeader("Set-Cookie"));
        }

        @Test
        public void testRestTemplate() {
            assertTrue(testRestTemplate
                    .getForEntity("/", String.class)
                    .getHeaders().containsHeader("Set-Cookie"));
            assertTrue(testRestTemplate
                    .getForEntity("/", String.class)
                    .getHeaders().containsHeader("Set-Cookie"));
        }
    }

    @Nested
    @TestPropertySource(properties = "spring.http.clients.imperative.factory=http_components")
    class ApacheClientTests {
        @Autowired private RestClient.Builder restClient;
        @Autowired private RestTemplateBuilder restTemplate;
        @Autowired private TestRestTemplate testRestTemplate;

        @Test
        public void restClient(@LocalServerPort int port) {
            assertTrue(restClient.build().get()
                    .uri("http://localhost:" + port)
                    .retrieve()
                    .toBodilessEntity().getHeaders().containsHeader("Set-Cookie"));
            assertTrue(restClient.build().get()
                    .uri("http://localhost:" + port)
                    .retrieve()
                    .toBodilessEntity().getHeaders().containsHeader("Set-Cookie"));
        }

        @Test
        public void restTemplate(@LocalServerPort int port) {
            assertTrue(restTemplate.build()
                    .getForEntity("http://localhost:" + port, String.class)
                    .getHeaders().containsHeader("Set-Cookie"));
            assertTrue(restTemplate.build()
                    .getForEntity("http://localhost:" + port, String.class)
                    .getHeaders().containsHeader("Set-Cookie"));
        }

        @Test
        public void testRestTemplate() {
            assertTrue(testRestTemplate
                    .getForEntity("/", String.class)
                    .getHeaders().containsHeader("Set-Cookie"));
            assertTrue(testRestTemplate
                    .getForEntity("/", String.class)
                    .getHeaders().containsHeader("Set-Cookie"));
        }
    }

}
