package net.engineeringdigest.journalApp.service;

import net.engineeringdigest.journalApp.api.Response.QuotesResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;


@Service
public class QuoteService {
    // Don’t make it static because Spring can’t reliably inject/configure values (like @Value("${api.key}")) into static fields; keep it as an instance field (or constructor-injected) so Spring can set it.
    @Value("{quote.api.key}")
    private  String APIKEY;
    @Value("{quote.api.url")
    private  String API ;

    private final RestTemplate restTemplate;

    public QuoteService() {
        this.restTemplate = new RestTemplate();
    }

    public QuotesResponse[] getQuotes() {

        HttpHeaders headers = new HttpHeaders();

        headers.add("X-Api-Key", APIKEY);

        HttpEntity<Void> entity = new HttpEntity<>(headers);

        try {

            ResponseEntity<QuotesResponse[]> res =
                    restTemplate.exchange(API, HttpMethod.GET, entity, QuotesResponse[].class);
            return res.getBody();

        } catch (Exception e) {
            System.out.println(e.toString());
            return new QuotesResponse[0];
        }
    }
}
