package at.ahmad.dockerlearning.controller;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;

import java.util.Map;

@RestController
public class MainController {

    private final RestClient fastApiClient;
    private final JdbcTemplate jdbcTemplate;

    public MainController(
            RestClient.Builder restClientBuilder,
            JdbcTemplate jdbcTemplate,
            @Value("${fastapi.base-url}") String fastApiBaseUrl) {
        this.fastApiClient = restClientBuilder.baseUrl(fastApiBaseUrl).build();
        this.jdbcTemplate = jdbcTemplate;
    }

    @GetMapping("/")
    public String hello() {
        return "Hello Docker!";
    }

    @GetMapping("/fastapi")
    public Map callFastApi() {
        return fastApiClient.get()
                .uri("/")
                .retrieve()
                .body(Map.class);
    }

    @GetMapping("/database")
    public Map<String, String> database() {
        String databaseName = jdbcTemplate.queryForObject(
                "SELECT current_database()",
                String.class
        );
        return Map.of("database", databaseName);
    }
}
