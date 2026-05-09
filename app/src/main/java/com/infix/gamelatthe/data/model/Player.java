package com.example.memorygame.model;

public class Player {

    private String playerName;
    private String difficulty;

    public PlayerConfig() {
    }

    public PlayerConfig(String playerName,
                        String difficulty) {
        this.playerName = playerName;
        this.difficulty = difficulty;
    }

    public String getPlayerName() {
        return playerName;
    }

    public String getDifficulty() {
        return difficulty;
    }
}