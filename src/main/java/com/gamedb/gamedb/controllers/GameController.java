package com.gamedb.gamedb.controllers; // Make sure your package matches!

import com.gamedb.gamedb.models.Game;
import com.gamedb.gamedb.models.Publisher;
import com.gamedb.gamedb.services.GameService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class GameController {

    private final GameService gameService;

    public GameController(GameService gameService) {
        this.gameService = gameService;
    }
    @GetMapping("/games")
    public String listGames(Model model) {
        model.addAttribute("games", gameService.getAllGames());
        return "game-list";
    }
    @GetMapping("/games/add")
    public String showAddForm(Model model) {
        model.addAttribute("game", new Game());
        model.addAttribute("publishers", gameService.getAllPublishers());
        return "game-form";
    }
    @PostMapping("/games/save")
    public String saveGame(@Valid @ModelAttribute("game") Game game, BindingResult result, Model model) {
        if (result.hasErrors()) {
            String errorMessage = result.getAllErrors().get(0).getDefaultMessage();
            model.addAttribute("error", errorMessage);
            model.addAttribute("publishers", gameService.getAllPublishers());
            return "game-form";
        }
        if (game.getId() == null && gameService.gameExists(game.getTitle())) {
            model.addAttribute("error", "A game with the title '" + game.getTitle() + "' already exists!");
            model.addAttribute("publishers", gameService.getAllPublishers());
            return "game-form";
        }
        gameService.saveGame(game);
        return "redirect:/games";
    }
    @GetMapping("/games/edit/{id}")
    public String showUpdateForm(@PathVariable("id") Long id, Model model) {
        model.addAttribute("game", gameService.getGameById(id));
        model.addAttribute("publishers", gameService.getAllPublishers());
        return "game-form";
    }
    @GetMapping("/publishers/add")
    public String showPublisherForm(Model model) {
        model.addAttribute("publisher", new Publisher());
        return "publisher-form";
    }
    @PostMapping("/publishers/save")
    public String savePublisher(@ModelAttribute("publisher") Publisher publisher, Model model) {

        if (gameService.publisherExists(publisher.getName())) {
            model.addAttribute("error", "A Publisher with this name already exists!");
            return "publisher-form";
        }
        gameService.savePublisher(publisher);
        return "redirect:/games";
    }
}
