package com.encurtador.api.service.impl;

import com.encurtador.api.dto.request.ShortenUrlRequestDTO;
import com.encurtador.api.dto.response.ShortenUrlResponseDTO;
import com.encurtador.api.entity.Shorten;
import com.encurtador.api.repository.ShortenRepository;
import com.encurtador.api.service.ShortenerService;
import com.encurtador.api.utils.ShortenUtils;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Log4j2
public class ShortenerServiceImpl implements ShortenerService {
    private final ShortenRepository shortenRepository;

    @Autowired
    public ShortenerServiceImpl(ShortenRepository shortenRepository) {
        this.shortenRepository = shortenRepository;
    }

    @Override
    public ShortenUrlResponseDTO shortenUrl(ShortenUrlRequestDTO urlDto) {
        Long shortId = saveUrl(urlDto.getUrl());
        ShortenUrlResponseDTO responseDTO = new ShortenUrlResponseDTO();
        responseDTO.setUrl(ShortenUtils.shortenUrl(shortId));

        return responseDTO;
    }

    private Long saveUrl(String url) {
        Shorten shorten = new Shorten(url);
        Shorten savedShorten = this.shortenRepository.save(shorten);

        log.info("Url Shortened saved with ID: {}", savedShorten.getId());
        return savedShorten.getId();
    }

}
