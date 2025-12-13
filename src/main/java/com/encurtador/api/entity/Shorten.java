package com.encurtador.api.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "ENC_SHORTEN")
public class Shorten {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "SHORT_ID", nullable = false, unique = true)
    private Long id;

    @Column(name = "ORIGINAL_URL", nullable = false)
    private String originalUrl;

    @Column(name = "URL_CREATED_DATE")
    private LocalDateTime creationDate;

    public Shorten(String url) {
        this.originalUrl = url;
        this.creationDate = LocalDateTime.now();
    }
}

