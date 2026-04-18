package com.example.projrct2.Screens;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.projrct2.CrewMembers.CrewMember;
import com.example.projrct2.CrewMembers.Engineer;
import com.example.projrct2.CrewMembers.Medic;
import com.example.projrct2.CrewMembers.Scientist;
import com.example.projrct2.CrewMembers.Soldier;
import com.example.projrct2.CrewMembers.Wizard;
import com.example.projrct2.GameState;
import com.example.projrct2.MissonControl;
import com.example.projrct2.R;
import com.example.projrct2.Storage;
import com.google.gson.Gson;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_start_screen);
        
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button btnStartGame = findViewById(R.id.btnStartGame);
        btnStartGame.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prepareNewGame();
                Toast.makeText(MainActivity.this, "New Game Started", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(MainActivity.this, MissionControlActivity.class);
                startActivity(intent);
            }
        });

        Button btnLoadGame = findViewById(R.id.btnLoadGame);
        btnLoadGame.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (loadGame()) {
                    Toast.makeText(MainActivity.this, "Game Loaded Successfully", Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(MainActivity.this, MissionControlActivity.class);
                    startActivity(intent);
                } else {
                    Toast.makeText(MainActivity.this, "No Save File Found", Toast.LENGTH_SHORT).show();
                }
            }
        });

    }

    private boolean loadGame() {
        try (FileInputStream fis = openFileInput("savegame.json");
             InputStreamReader isr = new InputStreamReader(fis)) {
            
            Gson gson = new Gson();
            GameState state = gson.fromJson(isr, GameState.class);
            
            if (state != null) {
                Storage.getInstance().loadGameState(state);
                return true;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return false;
    }

    private void prepareNewGame() {
        Storage storage = Storage.getInstance();
        storage.clearAll();

        MissonControl.setTotalColonyMissions(0);
        CrewMember.idCounter = 0;

        storage.recruitMember(Medic.createMedic("Dr.Bubó"));
        storage.recruitMember(Soldier.createSoldier("Saddam Warf"));
        storage.recruitMember(Engineer.createEngineer("Ranchhordas"));
        storage.recruitMember(Scientist.createScientist("Micheal"));
        storage.recruitMember(Wizard.createWizard("Gandalf lite"));

        MissonControl missionControl = storage.getMissionControl();
        missionControl.createNewThreat();
    }
}
