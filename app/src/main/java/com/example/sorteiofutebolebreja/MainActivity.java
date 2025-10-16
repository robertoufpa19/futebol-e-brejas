package com.example.sorteiofutebolebreja;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private Button btnSortearTime, btnSortearJogador;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnSortearTime = findViewById(R.id.btnSortearTime);
        btnSortearJogador = findViewById(R.id.btnSortearJogador);

        btnSortearTime.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Envia para tela de HomeActivity(sortear time
                Intent intent = new Intent(MainActivity.this, SortearTimeActivity.class);
                startActivity(intent);
            }
        });

        btnSortearJogador.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Envia para tela de HomeActivity(sortear time
                Intent intent = new Intent(MainActivity.this, SortearJogadorActivity.class);
                startActivity(intent);
            }
        });
    }

}