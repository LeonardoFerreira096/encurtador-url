package com.leonardoferreira.encurtador_url.backend.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/urls")
public class UrlController {
    record UrlResponse  (String shortUrl) {}

    @PostMapping
    public UrlResponse criar() {
        return new UrlResponse("teste");
    }


}
