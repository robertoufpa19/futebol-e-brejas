package com.example.sorteiofutebolebreja;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class SortearTimeActivity extends AppCompatActivity {

    private EditText editJogadores, editGoleiro1, editGoleiro2;
    private Button btnSortear;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_sortear_time);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        editJogadores = findViewById(R.id.editJogadores);
        editGoleiro1 = findViewById(R.id.editGoleiro1);
        editGoleiro2 = findViewById(R.id.editGoleiro2);
        btnSortear = findViewById(R.id.btnSortear);

        // 👉 Detecta quando o texto é colado
        editJogadores.setOnFocusChangeListener((v, hasFocus) -> {
            if (!hasFocus) {
                processarListaColada(editJogadores.getText().toString());
            }
        });

        editJogadores.addTextChangedListener(new TextWatcher() {
            private String lastValue = "";

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                lastValue = s.toString();
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}

            @Override
            public void afterTextChanged(Editable s) {
                // Detecta se houve uma colagem (mudança grande de texto de uma vez)
                if (s.length() - lastValue.length() > 10) {
                    processarListaColada(s.toString());
                }
            }
        });

        btnSortear.setOnClickListener(v -> sortearTimes());

        /*btnSortear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String textoJogadores = editJogadores.getText().toString().trim();
                String goleiro1 = editGoleiro1.getText().toString().trim();
                String goleiro2 = editGoleiro2.getText().toString().trim();

                if (textoJogadores.isEmpty() || goleiro1.isEmpty() || goleiro2.isEmpty()) {
                    Toast.makeText(HomeActivity.this, "Preencha todos os campos!", Toast.LENGTH_SHORT).show();
                    return;
                }

                List<String> jogadores = new ArrayList<>(Arrays.asList(textoJogadores.split(",")));
                for (int i = 0; i < jogadores.size(); i++) {
                    jogadores.set(i, jogadores.get(i).trim());
                }

                // Remover goleiros da lista, se existirem nela
                jogadores.remove(goleiro1);
                jogadores.remove(goleiro2);

                // Embaralhar a lista
                Collections.shuffle(jogadores);

                List<String> time1 = new ArrayList<>();
                List<String> time2 = new ArrayList<>();

                // Adiciona goleiros
                time1.add("🧤 " + goleiro1 + " (Goleiro)");
                time2.add("🧤 " + goleiro2 + " (Goleiro)");

                // Divide os demais jogadores
                for (int i = 0; i < jogadores.size(); i++) {
                    if (i % 2 == 0) {
                        time1.add(jogadores.get(i));
                    } else {
                        time2.add(jogadores.get(i));
                    }
                }

                // Enviar para tela de resultado
                Intent intent = new Intent(HomeActivity.this, ResultadoActivity.class);
                intent.putStringArrayListExtra("time1", new ArrayList<>(time1));
                intent.putStringArrayListExtra("time2", new ArrayList<>(time2));
                startActivity(intent);
            }
        });*/
    }

    private void processarListaColada(String texto) {
        if (texto.isEmpty()) return;

        texto = texto.replaceAll("\\r", "").trim();

        List<String> jogadores = new ArrayList<>();
        List<String> goleiros = new ArrayList<>();

        // 🧤 Caso tenha seção "Goleiros" e "Jogadores"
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
                    if (!nome.isEmpty()) jogadores.add(nome);
                }
            }
        } else {
            // ⚽ Caso não tenha seção "Goleiros"
            for (String linha : texto.split("\n")) {
                linha = linha.trim();
                if (linha.matches("\\d+[-–.]?\\s*.+")) {
                    String nome = linha.replaceFirst("\\d+[-–.]?\\s*", "").trim();
                    if (!nome.isEmpty()) jogadores.add(nome);
                }
            }
        }

        // 🔹 Se não tiver goleiros, sorteia 2 aleatoriamente dos jogadores
        if (goleiros.isEmpty() && jogadores.size() >= 2) {
            Collections.shuffle(jogadores);
            goleiros.add(jogadores.get(0));
            goleiros.add(jogadores.get(1));
            jogadores.remove(0);
            jogadores.remove(0);
            Toast.makeText(this, "Goleiros sorteados automaticamente!", Toast.LENGTH_SHORT).show();
        }

        // Preenche campos visuais
        if (goleiros.size() >= 2) {
            editGoleiro1.setText(goleiros.get(0));
            editGoleiro2.setText(goleiros.get(1));
        }

        editJogadores.setText(TextUtils.join(", ", jogadores));
        Toast.makeText(this, "Lista processada com sucesso!", Toast.LENGTH_SHORT).show();
    }

    private void sortearTimes() {
        String textoJogadores = editJogadores.getText().toString().trim();
        String goleiro1 = editGoleiro1.getText().toString().trim();
        String goleiro2 = editGoleiro2.getText().toString().trim();

        if (textoJogadores.isEmpty() || goleiro1.isEmpty() || goleiro2.isEmpty()) {
            Toast.makeText(this, "Preencha todos os campos!", Toast.LENGTH_SHORT).show();
            return;
        }

        List<String> jogadores = new ArrayList<>(Arrays.asList(textoJogadores.split(",")));
        for (int i = 0; i < jogadores.size(); i++) {
            jogadores.set(i, jogadores.get(i).trim());
        }

        // Goleiros disponíveis
        List<String> goleiros = new ArrayList<>();
        goleiros.add(goleiro1);
        goleiros.add(goleiro2);

        // 🔀 Sorteia aleatoriamente qual goleiro vai pra cada time
        Collections.shuffle(goleiros);
        String goleiroTime1 = goleiros.get(0);
        String goleiroTime2 = goleiros.get(1);

        Collections.shuffle(jogadores);

        List<String> time1 = new ArrayList<>();
        List<String> time2 = new ArrayList<>();

        // Adiciona goleiros sorteados
        time1.add("🧤 " + goleiroTime1 + " (Goleiro)");
        time2.add("🧤 " + goleiroTime2 + " (Goleiro)");

        // Divide os demais jogadores
        for (int i = 0; i < jogadores.size(); i++) {
            if (i % 2 == 0) {
                time1.add(jogadores.get(i));
            } else {
                time2.add(jogadores.get(i));
            }
        }

        // Caso número ímpar — time 1 fica com 1 jogador a mais
        if (jogadores.size() % 2 != 0) {
            time1.add(jogadores.get(jogadores.size() - 1));
        }

        // Envia para tela de resultado
        Intent intent = new Intent(SortearTimeActivity.this, ResultadoActivity.class);
        intent.putStringArrayListExtra("time1", new ArrayList<>(time1));
        intent.putStringArrayListExtra("time2", new ArrayList<>(time2));
        startActivity(intent);
    }

}