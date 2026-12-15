package com.example.warspoils;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class Editor extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_editor);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button BtnStatusVoltar = findViewById(R.id.statusVoltar);
        EditText bossNameAdd = findViewById(R.id.bossNameAdd);
        EditText dificuldadeAdd = findViewById(R.id.dificuldadeAdd);
        EditText tentativasAdd = findViewById(R.id.tentativasAdd);
        EditText notasAdd = findViewById(R.id.notasAdd);
        EditText stratAdd = findViewById(R.id.stratAdd);
        Button btnSalvar = findViewById(R.id.statusEnvio);

        //Voltando para o menu principal
        BtnStatusVoltar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
            finish();
            }
        });

        //Salvando as informações do boss
        btnSalvar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nome = bossNameAdd.getText().toString().trim();
                String notas = notasAdd.getText().toString().trim();
                String estrategia = stratAdd.getText().toString().trim();
                String tentativasTexto = tentativasAdd.getText().toString().trim();
                String dificuldade = dificuldadeAdd.getText().toString().trim();

                //conferindo se cada campo foi preenchido
                if (nome.isEmpty()) {
                    bossNameAdd.setError("Preencha o nome do boss!");
                    bossNameAdd.requestFocus();
                    return;
                }
                if (dificuldade.isEmpty()) {
                    dificuldadeAdd.setError("Preencha a dificuldade!");
                    dificuldadeAdd.requestFocus();
                    return;
                }
                if (tentativasTexto.isEmpty()) {
                    tentativasAdd.setError("Preencha o número de tentativas!");
                    tentativasAdd.requestFocus();
                    return;
                }
                if (estrategia.isEmpty()) {
                    stratAdd.setError("Preencha a estratégia!");
                    stratAdd.requestFocus();
                    return;
                }
                if (notas.isEmpty()) {
                    notasAdd.setError("Preencha as notas!");
                    notasAdd.requestFocus();
                    return;
                }

                //validando se tentativas é um numero
                int tentativas;
                try {
                    tentativas = Integer.parseInt(tentativasTexto);
                } catch (NumberFormatException e) {
                    tentativasAdd.setError("Digite apenas números!");
                    tentativasAdd.requestFocus();
                    return;
                }

                // 5. Salva no SQLite (RF01 / RF03) e fecha a tela
                Banco banco = new Banco(Editor.this);
                banco.inserirBoss(new Boss(nome, dificuldade, tentativas, estrategia, notas));

                Toast.makeText(Editor.this, "Boss cadastrado com sucesso!", Toast.LENGTH_SHORT).show();
                finish();
            }
        });
        }
    }