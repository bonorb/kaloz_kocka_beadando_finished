package com.example.beadando1215;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    ImageView diceImage;
    TextView soronJovoText, korAranyText, kaloz1Text, kaloz2Text, lastRollText;
    EditText player1Input, player2Input;
    Button dobasButton, stopButton, saveNamesButton;

    int[] diceImages = {
            R.drawable.dice1,
            R.drawable.dice2,
            R.drawable.dice3,
            R.drawable.dice4,
            R.drawable.dice5,
            R.drawable.dice6
    };

    int currentPlayer = 0;
    int korArany = 0;
    int[] osszPont = {0, 0};
    int dobasszam = 0;
    String[] playerNames = {"Kalóz 1", "Kalóz 2"};

    Random random = new Random();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Összekötés az XML elemekkel
        diceImage = findViewById(R.id.dice_id);
        soronJovoText = findViewById(R.id.soron_jovo_id);
        korAranyText = findViewById(R.id.pontszam_id);
        kaloz1Text = findViewById(R.id.kaloz1_text);
        kaloz2Text = findViewById(R.id.kaloz2_text);
        lastRollText = findViewById(R.id.last_roll_id);
        dobasButton = findViewById(R.id.dobas_id);
        stopButton = findViewById(R.id.stop_id);
        saveNamesButton = findViewById(R.id.save_names_button);
        player1Input = findViewById(R.id.player1_name_input);
        player2Input = findViewById(R.id.player2_name_input);

        // Nevek mentése
        saveNamesButton.setOnClickListener(v -> {
            if (!player1Input.getText().toString().isEmpty()) {
                playerNames[0] = player1Input.getText().toString();
            }
            if (!player2Input.getText().toString().isEmpty()) {
                playerNames[1] = player2Input.getText().toString();
            }
            // Pontok alaphelyzetbe
            osszPont[0] = 0;
            osszPont[1] = 0;
            korArany = 0;
            dobasszam = 0;
            currentPlayer = 0;
            lastRollText.setText(playerNames[currentPlayer] + " jön");
            frissitUI();
        });

        dobasButton.setOnClickListener(v -> dobas());
        stopButton.setOnClickListener(v -> megall());

        frissitUI();
    }

    void dobas() {
        if (dobasszam >= 3) {
            lastRollText.setText("Már 3 dobás volt ezen a körön!");
            return;
        }

        int dobott = random.nextInt(6) + 1;
        diceImage.setImageResource(diceImages[dobott - 1]);
        dobasszam++;

        if (dobott == 1) {
            korArany = 0;
            lastRollText.setText(playerNames[currentPlayer] + " dobott 1-et! Kör elveszett.");
            jatekosValtas();
            dobasszam = 0;
        } else {
            korArany += dobott;
            lastRollText.setText("Dobás: " + dobott + " (összesen ebben a körben: " + korArany + ")");
        }

        frissitUI();
    }

    void megall() {
        osszPont[currentPlayer] += korArany;
        korArany = 0;
        dobasszam = 0;

        if (osszPont[currentPlayer] >= 20) {
            gyozelem();
        } else {
            jatekosValtas();
        }

        frissitUI();
    }

    void jatekosValtas() {
        currentPlayer = (currentPlayer == 0) ? 1 : 0;
        lastRollText.setText(playerNames[currentPlayer] + " következik.");
    }

    void frissitUI() {
        soronJovoText.setText(playerNames[currentPlayer] + " jön");
        korAranyText.setText("Kör arany: " + korArany);
        kaloz1Text.setText(playerNames[0] + ": " + osszPont[0]);
        kaloz2Text.setText(playerNames[1] + ": " + osszPont[1]);
    }

    void gyozelem() {
        new AlertDialog.Builder(this)
                .setTitle("Győzelem!")
                .setMessage(playerNames[currentPlayer] + " nyert!")
                .setPositiveButton("Új játék", (dialog, which) -> ujJatek())
                .setCancelable(false)
                .show();
    }

    void ujJatek() {
        osszPont[0] = 0;
        osszPont[1] = 0;
        korArany = 0;
        dobasszam = 0;
        currentPlayer = 0;
        lastRollText.setText(playerNames[currentPlayer] + " jön");
        frissitUI();
    }
}
