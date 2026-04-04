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

import com.example.projrct2.MissonControl;
import com.example.projrct2.R;

public class MainActivity extends AppCompatActivity {

    private MissonControl missionControl;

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

        missionControl = new MissonControl();

        Button btnStartGame = findViewById(R.id.btnStartGame);
        btnStartGame.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                missionControl.prepareNewGame();
                Toast.makeText(MainActivity.this, "New Game", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(MainActivity.this, SecondActivity.class);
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
}