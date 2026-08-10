package com.example.project.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class ExternalBookClientService {

    @Autowired
    private RestTemplate restTemplate;

    // Yeh method aik public free API se random post/data fetch karega (Testing ke liye)
    public String getExternalData() {
        String url = "https://jsonplaceholder.typicode.com/posts/1";

        // RestTemplate ke zariye GET request bhej rahe hain
        String response = restTemplate.getForObject(url, String.class);

        return response;
    }
}