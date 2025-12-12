package mirea.bikmag.pract4.service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@RequiredArgsConstructor
public class LogExportService {

    private final RestTemplate restTemplate;

    @Value("${graylog.url}")
    private String graylogUrl; // https://graylog.example.com/api

    @Value("${graylog.apiToken:}")
    private String graylogApiToken;

    public String exportCsv(String query, int limit, int range) {

        // Формируем URL — подстройте под свой Graylog endpoint
        // http://localhost:9000/api/search/universal/relative?query=ERROR,STATEMENT&range=3600&limit=150&fields=timestamp,source,message
        String api = graylogUrl + "/search/universal/relative?"
                + "query=" + encode(query)
                + "&range" + range
                + "&limit=" + limit
                + "&fields=timestamp,source,message";

        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(MediaType.parseMediaTypes("text/csv,text/plain"));

        if (graylogApiToken != null && !graylogApiToken.isBlank()) {
            String auth = java.util.Base64.getEncoder().encodeToString((graylogApiToken).getBytes());
            headers.set(HttpHeaders.AUTHORIZATION, "Basic " + auth);
        }

        HttpEntity<Void> entity = new HttpEntity<>(headers);

        ResponseEntity<String> response =
                restTemplate.exchange(api, HttpMethod.GET, entity, String.class);

        if (!response.getStatusCode().is2xxSuccessful()) {
            throw new RuntimeException(
                    "Graylog returned error: " + response.getStatusCode()
            );
        }

        // Graylog уже вернул CSV → просто отдаём клиенту
        return response.getBody();
    }

    private String encode(String s) {
        return s.replace(" ", "%20");
    }
}
