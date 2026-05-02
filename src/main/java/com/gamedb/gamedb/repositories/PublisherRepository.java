package com.gamedb.gamedb.repositories;
import com.gamedb.gamedb.models.Publisher;
import org.springframework.data.jpa.repository.JpaRepository;
public interface PublisherRepository extends JpaRepository<Publisher, Long> {boolean existsByName(String name);}
