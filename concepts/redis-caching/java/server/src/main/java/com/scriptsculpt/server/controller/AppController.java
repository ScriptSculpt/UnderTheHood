package com.scriptsculpt.server.controller;

import com.scriptsculpt.server.model.ResponseStruct;
import com.scriptsculpt.server.service.AppService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AppController {

    private final AppService appService;

    public AppController(AppService appService) {
        this.appService = appService;
    }

    @GetMapping("/{id}")
    public ResponseStruct getResponse(@PathVariable int id) {
        return appService.getResponse(id);
    }
}
