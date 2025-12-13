package com.encurtador.api.repository;

import com.encurtador.api.entity.Shorten;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ShortenRepository extends JpaRepository<Shorten, Long> {
}
