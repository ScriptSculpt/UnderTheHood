package com.scriptsculpt.server.service;

import com.scriptsculpt.server.model.ResponseStruct;
import com.scriptsculpt.server.repository.AppRepository;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.client.RestClient;

import java.time.Duration;

@Service
public class AppService {
    private final RestClient restClient;
    private final RedisTemplate<String, ResponseStruct> redisTemplate;
    private final AppRepository appRepository;

    public AppService(RestClient restClient, RedisTemplate<String, ResponseStruct> redisTemplate, AppRepository appRepository) {
        this.restClient = restClient;
        this.redisTemplate = redisTemplate;
        this.appRepository = appRepository;
    }


    public ResponseStruct getPost(int id) {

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
        ResponseStruct response = appRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Post not found"));

        // SET in Redis
        redisTemplate.opsForValue().set(key, response, Duration.ofSeconds(5));

        System.out.println("SAVED TO REDIS");

        return response;
    }

    public ResponseStruct saveResponse(ResponseStruct post) {
        return appRepository.save(post);
    }

    public ResponseStruct updateResponse(int id, ResponseStruct updatedPost) {
        ResponseStruct currPost = appRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Post not found"));

        currPost.setTitle(updatedPost.getTitle());
        currPost.setBody(updatedPost.getBody());
        currPost.setUserId(updatedPost.getUserId());

        ResponseStruct response = appRepository.save(currPost);

        // Cache invalidation - delete the cached entry for this post
        redisTemplate.delete("posts:" + id);

        return response;
    }
}
