package com.scriptsculpt.server.controller;

import com.scriptsculpt.server.model.ResponseStruct;
import com.scriptsculpt.server.repository.AppRepository;
import com.scriptsculpt.server.service.AppService;
import org.springframework.web.bind.annotation.*;

@RestController
public class AppController {

    private final AppService appService;
    private final AppRepository appRepository;

    public AppController(AppService appService, AppRepository appRepository) {
        this.appService = appService;
        this.appRepository = appRepository;
    }

    @GetMapping("/posts/{id}")
    public ResponseStruct getPost(@PathVariable int id) {
        return appService.getPost(id);
    }

    @PostMapping("/posts")
    public ResponseStruct createPost(@RequestBody ResponseStruct post) {
        return appService.saveResponse(post);
    }

    @PutMapping("/posts/{id}")
    public ResponseStruct updatePost(@PathVariable int id, @RequestBody ResponseStruct post) {
        return appService.updateResponse(id, post);
    }
}
