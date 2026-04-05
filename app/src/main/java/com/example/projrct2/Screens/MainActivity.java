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
import com.example.projrct2.MissonControl;
import com.example.projrct2.R;
import com.example.projrct2.Storage;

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

        MissonControl missonControl = new MissonControl();

        Button attackBtn = findViewById(R.id.button3);
        Button specialBtn = findViewById(R.id.button2);
        Button abortBtn = findViewById(R.id.button);

        attackBtn.setOnClickListener(v -> missonControl.normalAttack());
        specialBtn.setOnClickListener(v -> missonControl.specialAttack());
        abortBtn.setOnClickListener(v -> missonControl.runAway());

    }

    private void prepareNewGame() {
        // Clear old state
        Storage storage = Storage.getInstance();
        storage.clearAll();

        //Reset stats
        MissonControl.setTotalColonyMissions(0);
        CrewMember.idCounter = 0;

        //create new default members
        storage.recruitMember(Medic.createMedic("Pintér"));
        storage.recruitMember(Soldier.createSoldier("MC Isti"));
        storage.recruitMember(Engineer.createEngineer("b"));
        storage.recruitMember(Scientist.createScientist("a"));
        storage.recruitMember(Wizard.createWizard("b"));
    }
}
