package com.example.sorteiofutebolebreja;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class ResultadoActivity extends AppCompatActivity {

    private TextView tvTime1, tvTime2;
    private Button btnVoltar, btnCompartilhar;
    private String textoCompartilhar;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_resultado);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tvTime1 = findViewById(R.id.tvTime1);
        tvTime2 = findViewById(R.id.tvTime2);
        btnVoltar = findViewById(R.id.btnVoltar);
        btnCompartilhar = findViewById(R.id.btnCompartilhar);

        ArrayList<String> time1 = getIntent().getStringArrayListExtra("time1");
        ArrayList<String> time2 = getIntent().getStringArrayListExtra("time2");

        String textoTime1 = "⚽️ TIME 1:\n" + String.join("\n", time1);
        String textoTime2 = "⚽️ TIME 2:\n" + String.join("\n", time2);

        tvTime1.setText(textoTime1);
        tvTime2.setText(textoTime2);

        textoCompartilhar = "📋 *Pelada Monstra*\n\n" +
                textoTime1 + "\n\n" + textoTime2 + "\n\n" +
                "*Futebol e Breja* ⚽";

        // Botão voltar
        btnVoltar.setOnClickListener(v -> finish());

        // Botão compartilhar no WhatsApp
        btnCompartilhar.setOnClickListener(v -> compartilharWhatsApp());
    }

    private void compartilharWhatsApp() {
        try {
            Intent intent = new Intent();
            intent.setAction(Intent.ACTION_SEND);
            intent.setType("text/plain");
            intent.putExtra(Intent.EXTRA_TEXT, textoCompartilhar);
            intent.setPackage("com.whatsapp"); // abre diretamente o WhatsApp

            startActivity(intent);
        } catch (Exception e) {
            Toast.makeText(this, "WhatsApp não encontrado!", Toast.LENGTH_SHORT).show();
        }
    }
}