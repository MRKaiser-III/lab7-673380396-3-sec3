package com.example.demo.service;

import com.example.demo.model.Game;
import com.example.demo.repository.GameRepository;
import com.example.demo.strategy.DiscountContext;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GameService {

    private final GameRepository gameRepository;
    private final DiscountContext discountContext;

    public GameService(GameRepository gameRepository, DiscountContext discountContext) {
        this.gameRepository = gameRepository;
        this.discountContext = discountContext;
    }

    public List<Game> getAllGames() {
        List<Game> games = gameRepository.findAll();
        games.forEach(this::applyDiscountInfo); // คำนวณส่วนลดผ่าน Strategy Pattern ให้ทุกเกม
        return games;
    }

    public Game getGameById(Long id) {
        Game game = gameRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Game not found with id: " + id));
        applyDiscountInfo(game);
        return game;
    }

    public Game saveGame(Game game) {
        return gameRepository.save(game);
    }

    public Game updateGame(Long id, Game gameDetails) {
        Game game = gameRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Game not found with id: " + id));
        game.setTitle(gameDetails.getTitle());
        game.setGenre(gameDetails.getGenre());
        game.setPlatform(gameDetails.getPlatform());
        game.setRating(gameDetails.getRating());
        game.setReleaseDate(gameDetails.getReleaseDate());
        game.setPrice(gameDetails.getPrice());
        game.setDiscountType(gameDetails.getDiscountType());
        return gameRepository.save(game);
    }

    public void deleteGame(Long id) {
        gameRepository.deleteById(id);
    }

    // ─── ใช้ Strategy Pattern คำนวณราคาสุทธิ + ชื่อส่วนลด แล้วเซ็ตใส่ตัว Game เอง ───
    private void applyDiscountInfo(Game game) {
        double finalPrice = discountContext.calculateFinalPrice(game.getPrice(), game.getDiscountType());
        String discountName = discountContext.getStrategy(game.getDiscountType()).getDescription();

        game.setFinalPrice(finalPrice);
        game.setDiscountName(discountName);
    }
}