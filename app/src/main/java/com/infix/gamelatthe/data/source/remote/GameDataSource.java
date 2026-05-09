package com.infix.gamelatthe.data.source.firestore;

import com.google.firebase.firestore.FirebaseFirestore;
import com.infix.gamelatthe.data.model.Player;

public class GameDataSource {

    private final FirebaseFirestore db;

    public GameDataSource() {
        db = FirebaseFirestore.getInstance();
    }

    public void savePlayer(Player player) {

        db.collection("players")
                .add(player)
                .addOnSuccessListener(documentReference -> {

                })
                .addOnFailureListener(e -> {

                });
    }
}