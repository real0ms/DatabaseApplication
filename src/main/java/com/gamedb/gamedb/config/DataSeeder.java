package com.gamedb.gamedb.config;
import com.gamedb.gamedb.models.Game;
import com.gamedb.gamedb.models.Publisher;
import com.gamedb.gamedb.repositories.GameRepository;
import com.gamedb.gamedb.repositories.PublisherRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataSeeder {
    @Bean
    CommandLineRunner initDatabase(PublisherRepository pubRepo, GameRepository gameRepo) {
        return args -> {
            if (pubRepo.count() == 0) {
                Publisher nintendo = pubRepo.save(new Publisher("Nintendo", "Japan"));
                Publisher ea = pubRepo.save(new Publisher("EA", "USA"));

                gameRepo.save(new Game("Mario Odyssey", "Platformer", nintendo));
                gameRepo.save(new Game("Zelda", "Adventure", nintendo));
                gameRepo.save(new Game("Smash Bros", "Fighting", nintendo));
                gameRepo.save(new Game("Metroid", "Shooter", nintendo));
                gameRepo.save(new Game("Pikmin", "Strategy", nintendo));

                gameRepo.save(new Game("FIFA 23", "Sports", ea));
                gameRepo.save(new Game("Madden", "Sports", ea));
                gameRepo.save(new Game("Apex Legends", "Shooter", ea));
                gameRepo.save(new Game("The Sims", "Simulation", ea));
                gameRepo.save(new Game("Battlefield", "Shooter", ea));
            }
        };
    }
}
