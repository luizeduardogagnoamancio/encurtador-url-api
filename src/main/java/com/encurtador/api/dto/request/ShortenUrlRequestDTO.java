package com.encurtador.api.dto.request;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class ShortenUrlRequestDTO {
    private String url;
}
