package com.encurtador.api.controller;

import com.encurtador.api.dto.request.ShortenUrlRequestDTO;
import com.encurtador.api.dto.response.ShortenUrlResponseDTO;
import com.encurtador.api.service.ShortenerService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/shorten")
public class ShortenerController {

    @Autowired
    private ShortenerService shortenerService;

    @PostMapping
    public ResponseEntity<ShortenUrlResponseDTO> shortenUrl(@RequestBody @Valid ShortenUrlRequestDTO urlRequestDTO) {
        return ResponseEntity.ok(shortenerService.shortenUrl(urlRequestDTO));
    }

}
