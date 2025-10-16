package com.example.sorteiofutebolebreja;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SortearJogadorActivity extends AppCompatActivity {

    private EditText editLista;
    private Button btnSortear;
    private TextView txtResultado;

    private final List<String> listaJogadores = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_sortear_jogador);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        editLista = findViewById(R.id.editLista);
        btnSortear = findViewById(R.id.btnSortearJogador);
        txtResultado = findViewById(R.id.txtResultado);

        // Detecta quando o texto é colado
        editLista.addTextChangedListener(new TextWatcher() {
            private String lastValue = "";

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                lastValue = s.toString();
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}

            @Override
            public void afterTextChanged(Editable s) {
                if (s.length() - lastValue.length() > 10) {
                    processarListaColada(s.toString());
                }
            }
        });

        btnSortear.setOnClickListener(v -> sortearJogador());

    }

    private void processarListaColada(String texto) {
        listaJogadores.clear();
        texto = texto.replaceAll("\\r", "").trim();

        List<String> goleiros = new ArrayList<>();

        if (texto.toLowerCase().contains("goleiros") && texto.toLowerCase().contains("jogadores")) {
            String goleirosTexto = texto.substring(
                    texto.toLowerCase().indexOf("goleiros"),
                    texto.toLowerCase().indexOf("jogadores")
            );
            String jogadoresTexto = texto.substring(texto.toLowerCase().indexOf("jogadores"));

            for (String linha : goleirosTexto.split("\n")) {
                linha = linha.trim();
                if (linha.matches("\\d+\\s+.+")) {
                    goleiros.add(linha.replaceFirst("\\d+\\s+", "").trim());
                }
            }

            for (String linha : jogadoresTexto.split("\n")) {
                linha = linha.trim();
                if (linha.matches("\\d+\\s*.+")) {
                    String nome = linha.replaceFirst("\\d+\\s*", "").trim();
                    if (!nome.isEmpty()) listaJogadores.add(nome);
                }
            }

            listaJogadores.addAll(goleiros);
        } else {
            // Se não tem goleiros definidos
            for (String linha : texto.split("\n")) {
                linha = linha.trim();
                if (linha.matches("\\d+[-–.]?\\s*.+")) {
                    String nome = linha.replaceFirst("\\d+[-–.]?\\s*", "").trim();
                    if (!nome.isEmpty()) listaJogadores.add(nome);
                }
            }
        }

        if (listaJogadores.isEmpty()) {
            Toast.makeText(this, "Nenhum jogador válido encontrado.", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Lista de jogadores carregada!", Toast.LENGTH_SHORT).show();
        }
    }

    private void sortearJogador() {
        if (listaJogadores.isEmpty()) {
            Toast.makeText(this, "Cole a lista de jogadores primeiro!", Toast.LENGTH_SHORT).show();
            return;
        }

        Collections.shuffle(listaJogadores);
        String sorteado = listaJogadores.get(0);
        txtResultado.setText("🎉 Jogador sorteado:\n" + sorteado);
    }

}