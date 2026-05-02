package com.gamedb.gamedb.repositories;
import com.gamedb.gamedb.models.Game;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface GameRepository extends JpaRepository<Game, Long> {
    @Query("SELECT g FROM Game g JOIN FETCH g.publisher")
    List<Game> findAllGamesWithPublishers();
    boolean existsByTitle(String title);
}
