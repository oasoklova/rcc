package io.student.rcc.data.repository;

import io.student.rcc.data.entity.MuseumEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface MuseumRepository extends JpaRepository<MuseumEntity, UUID> {
  Page<MuseumEntity> findAllByTitleContainsIgnoreCase(String title, Pageable pageable);
}
