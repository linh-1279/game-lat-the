package com.infix.gamelatthe.ui.viewmodel;

import androidx.lifecycle.ViewModel;
import java.util.Collections;
import java.util.List;

public class HomeViewModel extends ViewModel {

    private GameRepository repository;

    public MutableLiveData<List<String>> levels =
            new MutableLiveData<>();

    public MutableLiveData<List<Card>> board =
            new MutableLiveData<>();

    public MutableLiveData<String> error =
            new MutableLiveData<>();

    public MutableLiveData<Boolean> loading =
            new MutableLiveData<>();

    public HomeViewModel() {
        repository = new GameRepository();
    }

    // load levels
    public void loadLevels(Context context) {

        if (!NetworkUtils.isNetworkAvailable(context)) {

            error.setValue("No internet connection");

            return;
        }

        loading.setValue(true);

        repository.getLevels(new GameRepository.LevelCallback() {

            @Override
            public void onSuccess(List<String> levelList) {

                loading.setValue(false);

                if (levelList.isEmpty()) {

                    error.setValue(
                            "Không có cấp độ khả dụng");

                    return;
                }

                levels.setValue(levelList);
            }

            @Override
            public void onError(Exception e) {

                loading.setValue(false);

                error.setValue(e.getMessage());
            }
        });
    }

    // start game
    public void startGame(
            String playerName,
            String difficulty) {

        if (difficulty == null ||
                difficulty.isEmpty()) {

            error.setValue("Vui lòng chọn độ khó");

            return;
        }

        if (playerName == null ||
                playerName.trim().isEmpty()) {

            playerName = "User1";
        }

        loading.setValue(true);

        repository.getBoardByDifficulty(
                difficulty,
                new GameRepository.CardCallback() {

                    @Override
                    public void onSuccess(
                            List<Card> cards) {

                        loading.setValue(false);

                        // shuffle cards
                        Collections.shuffle(cards);

                        board.setValue(cards);
                    }

                    @Override
                    public void onError(Exception e) {

                        loading.setValue(false);

                        error.setValue(e.getMessage());
                    }
                });
    }
}