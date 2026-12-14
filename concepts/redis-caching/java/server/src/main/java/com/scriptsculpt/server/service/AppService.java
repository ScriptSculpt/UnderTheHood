package com.scriptsculpt.server.service;

import com.scriptsculpt.server.model.ResponseStruct;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.time.Duration;

@Service
public class AppService {
    private final RestClient restClient;
    private final RedisTemplate<String, ResponseStruct> redisTemplate;

    public AppService(RestClient restClient, RedisTemplate<String, ResponseStruct> redisTemplate) {
        this.restClient = restClient;
        this.redisTemplate = redisTemplate;
    }


    public ResponseStruct getResponse(int id) {

        String key = "posts:" + id;
        System.out.println("Checking Redis for: " + key);

        // GET from Redis
        ResponseStruct cachedResponse = redisTemplate.opsForValue().get(key);

        if(cachedResponse != null) {
            System.out.println("CACHE HIT");
            return cachedResponse;
        }

        System.out.println("CACHE MISS - Calling external API");

        // Cache miss - external api call
        ResponseStruct response = restClient.get()
                .uri("https://jsonplaceholder.typicode.com/posts/{id}", id)
                .retrieve()
                .body(ResponseStruct.class);

        if(response == null) throw new IllegalStateException("API returned an empty response");

        // SET in Redis
        redisTemplate.opsForValue().set(key, response, Duration.ofSeconds(5));

        System.out.println("SAVED TO REDIS");

        return response;
    }
}
