package com.example.warspoils.UI;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.warspoils.R;
import com.example.warspoils.adapter.BossAdapter;
import com.example.warspoils.dao.BossDAO;
import com.example.warspoils.model.Boss;

import java.util.List;

public class MainActivity extends AppCompatActivity {
    private RecyclerView bossList;
    private Boss bossSelecionadoAtual = null;
    private BossDAO bossDAO;
    private int idBossSelecionadoSalvo = -1;
    private TextView NomeBoss, Anotacoes, Estrategia, Tentativas, Dificuldade;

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
        if (savedInstanceState != null) {
            idBossSelecionadoSalvo = savedInstanceState.getInt("BOSS_ID_SELECIONADO", -1);
        }
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // todas as ids
        NomeBoss = findViewById(R.id.bossName);
        Anotacoes = findViewById(R.id.notas);
        Estrategia = findViewById(R.id.strat);
        Tentativas = findViewById(R.id.tentativas);
        Dificuldade = findViewById(R.id.dificuldade);
        Button btnExcluir = findViewById(R.id.bossDel);
        Button btnBossAdd = findViewById(R.id.bossAdd);
        Button btnBossEdit = findViewById(R.id.bossEdit);
        bossList = findViewById(R.id.bossList);
        bossList.setLayoutManager(new LinearLayoutManager(this));
        bossDAO = new BossDAO(this);

        // botão para adicionar o boss
        btnBossAdd.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, Editor.class);
            startActivity(intent);
        });

        btnBossEdit.setOnClickListener(v -> {
            if (bossSelecionadoAtual == null) {
                Toast.makeText(this, "Selecione um boss na lista primeiro!", Toast.LENGTH_SHORT).show();
                return;
            }
            Intent intent = new Intent(MainActivity.this, Editor.class);
            intent.putExtra("BOSS_ID", bossSelecionadoAtual.getId());
            startActivity(intent);
        });

        // apaga o boss selecionado
        btnExcluir.setOnClickListener(v -> {
            if (bossSelecionadoAtual == null) {
                Toast.makeText(this, "Selecione um boss na lista primeiro!", Toast.LENGTH_SHORT).show();
                return;
            }

            new AlertDialog.Builder(this)
                    .setTitle("Confirmar Exclusão")
                    .setMessage("Deseja realmente excluir " + bossSelecionadoAtual.getNome() + "?")
                    .setPositiveButton("Sim", (dialog, which) -> {
                        bossDAO.excluirBoss(bossSelecionadoAtual.getId());
                        limparFicha();
                        carregarLista();
                        Toast.makeText(this, "Boss excluído!", Toast.LENGTH_SHORT).show();
                    })
                    .setNegativeButton("Não", null)
                    .show();
        });
    }

    // puxa os dados do boss salvo no BossDAO.java
    private void carregarLista() {
        List<Boss> listaDeBosses = bossDAO.listarTodos();

        BossAdapter adapter = new BossAdapter(listaDeBosses, this::exibirFichaBoss);
        bossList.setAdapter(adapter);

        if (idBossSelecionadoSalvo != -1) {
            for (Boss b : listaDeBosses) {
                if (b.getId() == idBossSelecionadoSalvo) {
                    exibirFichaBoss(b);
                    break;
                }
            }
        }
    }

    private void exibirFichaBoss(Boss boss) {
        bossSelecionadoAtual = boss;
        idBossSelecionadoSalvo = boss.getId();

        NomeBoss.setText(boss.getNome());
        Anotacoes.setText(boss.getNotas());
        Estrategia.setText(boss.getEstrategia());
        Tentativas.setText(String.valueOf(boss.getTentativas()));
        Dificuldade.setText(boss.getDificuldade());
    }

    private void limparFicha() {
        bossSelecionadoAtual = null;
        idBossSelecionadoSalvo = -1;

        NomeBoss.setText("Nome do Boss");
        Anotacoes.setText("");
        Estrategia.setText("");
        Tentativas.setText("0");
        Dificuldade.setText("0");
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        if (bossSelecionadoAtual != null) {
            outState.putInt("BOSS_ID_SELECIONADO", bossSelecionadoAtual.getId());
        }
    }
}