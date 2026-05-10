package net.engineeringdigest.journalApp.api.Response;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;

public class QuotesResponse {

    @JsonProperty("quote")
    private String quote;

    @JsonProperty("author")
    private String author;

    private String work;

    private ArrayList<String> categories;
}
