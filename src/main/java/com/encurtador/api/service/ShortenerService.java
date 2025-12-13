package com.encurtador.api.service;

import com.encurtador.api.dto.request.ShortenUrlRequestDTO;
import com.encurtador.api.dto.response.ShortenUrlResponseDTO;


public interface ShortenerService {
    ShortenUrlResponseDTO shortenUrl(ShortenUrlRequestDTO url);
}
