package com.gamedb.gamedb.services;
import com.gamedb.gamedb.models.Game;
import com.gamedb.gamedb.models.Publisher;
import com.gamedb.gamedb.repositories.GameRepository;
import com.gamedb.gamedb.repositories.PublisherRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;

@Service
public class GameService {
    private final GameRepository gameRepo;
    private final PublisherRepository pubRepo;
    @Autowired
    private PublisherRepository publisherRepo;
    public GameService(GameRepository gameRepo, PublisherRepository pubRepo) {
        this.gameRepo = gameRepo; this.pubRepo = pubRepo;
    }
    public List<Game> getAllGames() { return gameRepo.findAllGamesWithPublishers(); }
    public void saveGame(Game game) { gameRepo.save(game); }
    public boolean publisherExists(String name) {
        return publisherRepo.existsByName(name);
    }
    public Game getGameById(Long id) {
        return gameRepo.findById(id).orElseThrow(() -> new IllegalArgumentException("Invalid ID"));
    }
    public void savePublisher(Publisher publisher) {
        publisherRepo.save(publisher);
    }
    public boolean gameExists(String title) {
        return gameRepo.existsByTitle(title);
    }
    public List<Publisher> getAllPublishers() { return pubRepo.findAll(); }
}
