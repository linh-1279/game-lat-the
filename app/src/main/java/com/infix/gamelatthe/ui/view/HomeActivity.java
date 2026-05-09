package com.example.memorygame.view;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.example.memorygame.R;
import com.example.memorygame.viewmodel.HomeViewModel;

public class HomeActivity extends AppCompatActivity {

    private HomeViewModel viewModel;

    private Button btnStart;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_home);

        btnStart = findViewById(R.id.btnStart);

        viewModel =
                new ViewModelProvider(this)
                        .get(HomeViewModel.class);

        observeData();

        btnStart.setOnClickListener(v -> {

            viewModel.loadLevels(this);
        });
    }

    private void observeData() {

        // levels
        viewModel.levels.observe(this, levels -> {

            showStartDialog(levels);
        });

        // error
        viewModel.error.observe(this, error -> {

            Toast.makeText(
                    this,
                    error,
                    Toast.LENGTH_SHORT
            ).show();
        });

        // board
        viewModel.board.observe(this, cards -> {

            Intent intent =
                    new Intent(
                            this,
                            GameActivity.class);

            startActivity(intent);
        });
    }

    private void showStartDialog(
            java.util.List<String> levels) {

        AlertDialog.Builder builder =
                new AlertDialog.Builder(this);

        LayoutInflater inflater =
                LayoutInflater.from(this);

        android.view.View view =
                inflater.inflate(
                        R.layout.dialog_start_game,
                        null);

        builder.setView(view);

        EditText edtPlayer =
                view.findViewById(R.id.edtPlayerName);

        Spinner spinner =
                view.findViewById(R.id.spinnerLevel);

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_spinner_item,
                        levels);

        adapter.setDropDownViewResource(
                android.R.layout
                        .simple_spinner_dropdown_item);

        spinner.setAdapter(adapter);

        builder.setPositiveButton(
                "Confirm",
                (dialog, which) -> {

                    String playerName =
                            edtPlayer.getText()
                                    .toString();

                    String difficulty =
                            spinner.getSelectedItem()
                                    .toString();

                    viewModel.startGame(
                            playerName,
                            difficulty);
                });

        builder.show();
    }
}