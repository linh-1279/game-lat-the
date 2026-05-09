package com.infix.gamelatthe.data.repository;

import com.infix.gamelatthe.data.source.remote.RemoteDataSource;

public class GameRepository {
    private RemoteDataSource remoteDataSource;
    private FirebaseFirestore db;

    public GameRepository(RemoteDataSource remoteDataSource) {
        this.remoteDataSource = remoteDataSource;
    }

        public GameRepository() {
            db = FirebaseFirestore.getInstance();
        }

        // lấy levels
        public void getLevels(LevelCallback callback) {

            db.collection("levels")
                    .get()
                    .addOnSuccessListener(queryDocumentSnapshots -> {

                        List<String> levels = new ArrayList<>();

                        for (QueryDocumentSnapshot doc :
                                queryDocumentSnapshots) {

                            levels.add(doc.getId());
                        }

                        callback.onSuccess(levels);

                    })
                    .addOnFailureListener(callback::onError);
        }

        // lấy board theo difficulty
        public void getBoardByDifficulty(
                String difficulty,
                CardCallback callback) {

            db.collection("boards")
                    .document(difficulty)
                    .collection("cards")
                    .get()
                    .addOnSuccessListener(queryDocumentSnapshots -> {

                        List<Card> cards = new ArrayList<>();

                        for (QueryDocumentSnapshot doc :
                                queryDocumentSnapshots) {

                            Card card = doc.toObject(Card.class);

                            cards.add(card);
                        }

                        callback.onSuccess(cards);

                    })
                    .addOnFailureListener(callback::onError);
        }

        // callback levels
        public interface LevelCallback {
            void onSuccess(List<String> levels);

            void onError(Exception e);
        }

        // callback cards
        public interface CardCallback {
            void onSuccess(List<Card> cards);

            void onError(Exception e);
        }
    }
}
