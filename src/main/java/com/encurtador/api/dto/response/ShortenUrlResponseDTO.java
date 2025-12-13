package com.encurtador.api.dto.response;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@Setter
@NoArgsConstructor
public class ShortenUrlResponseDTO {
    private String url;
}
