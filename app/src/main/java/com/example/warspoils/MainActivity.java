package com.example.warspoils;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.List;

public class MainActivity extends AppCompatActivity {
    private ListView bossList;
    private List<Boss> listaDeBosses;
    private Boss bossSelecionadoAtual = null;
    private Banco banco;
    //puxa os dados do boss salvo no Banco.java
    private void carregarLista() {
        listaDeBosses = banco.listarTodos();

        ArrayAdapter<Boss> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                listaDeBosses
        );
        bossList.setAdapter(adapter);
    }
    //esqueci disso para a lista atualizar
    @Override
    protected void onResume() {
        super.onResume();
        carregarLista();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //todas as ids
        TextView NomeBoss = findViewById(R.id.bossName);
        TextView Anotacoes = findViewById(R.id.notas);
        TextView Estrategia = findViewById(R.id.strat);
        TextView Tentativas = findViewById(R.id.tentativas);
        TextView Dificuldade = findViewById(R.id.dificuldade);
        Button btnExcluir = findViewById(R.id.bossDel);
        Button btnBossAdd = findViewById(R.id.bossAdd);
        bossList = findViewById(R.id.bossList);
        banco = new Banco(this);

        //botão para adicionar o boss
        btnBossAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, Editor.class);
                startActivity(intent);
            }
        });

        //quando clica na lista ela abre o boss selecionado
        bossList.setOnItemClickListener((parent, view, position, id) -> {
            bossSelecionadoAtual = listaDeBosses.get(position);

            NomeBoss.setText(bossSelecionadoAtual.getNome());
            Anotacoes.setText(bossSelecionadoAtual.getNotas());
            Estrategia.setText(bossSelecionadoAtual.getEstrategia());
            Tentativas.setText(String.valueOf(bossSelecionadoAtual.getTentativas()));
            Dificuldade.setText(bossSelecionadoAtual.getDificuldade());
        });

        //apaga o boss selecionado(ainda nao testei)
        btnExcluir.setOnClickListener(v -> {
            if (bossSelecionadoAtual == null) {
                Toast.makeText(MainActivity.this, "Selecione um boss na lista primeiro!", Toast.LENGTH_SHORT).show();
                return;
            }

            banco.excluirBoss(bossSelecionadoAtual.getId());
            bossSelecionadoAtual = null;

            //reseta as informações do boss
            NomeBoss.setText("Nome do Boss");
            Anotacoes.setText("");
            Estrategia.setText("");
            Tentativas.setText("0");
            Dificuldade.setText("0");

            carregarLista();
            Toast.makeText(MainActivity.this, "Boss excluído!", Toast.LENGTH_SHORT).show();
        });

    }
}