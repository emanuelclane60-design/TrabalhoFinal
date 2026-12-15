package com.example.warspoils.UI;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import com.example.warspoils.R;
import com.example.warspoils.dao.BossDAO;
import com.example.warspoils.model.Boss;
import com.example.warspoils.exception.DadosInvalidosException;
import com.example.warspoils.validator.BossValidator;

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

        BossDAO bossDAO = new BossDAO(this);
        int bossId = getIntent().getIntExtra("BOSS_ID", -1);
        if (bossId != -1) {
            Boss bossExistente = bossDAO.buscarPorId(bossId);
            if (bossExistente != null) {
                bossNameAdd.setText(bossExistente.getNome());
                dificuldadeAdd.setText(bossExistente.getDificuldade());
                tentativasAdd.setText(String.valueOf(bossExistente.getTentativas()));
                notasAdd.setText(bossExistente.getNotas());
                stratAdd.setText(bossExistente.getEstrategia());
                btnSalvar.setText("Atualizar");
            } else {
                Toast.makeText(this, "Boss não encontrado!", Toast.LENGTH_SHORT).show();
                finish();
                return;
            }
        }

        //Voltando para o menu principal
        BtnStatusVoltar.setOnClickListener(v -> finish());

        //Salvando as informações do boss
        btnSalvar.setOnClickListener(v -> {
            String nome = bossNameAdd.getText().toString().trim();
            String notas = notasAdd.getText().toString().trim();
            String estrategia = stratAdd.getText().toString().trim();
            String tentativasTexto = tentativasAdd.getText().toString().trim();
            String dificuldade = dificuldadeAdd.getText().toString().trim();

            try {
                int tentativas = BossValidator.validarCampos(
                        nome, dificuldade, tentativasTexto, estrategia, notas
                );

                if (bossId == -1) {
                    bossDAO.inserirBoss(new Boss(nome, dificuldade, tentativas, estrategia, notas));
                    Toast.makeText(Editor.this, "Boss cadastrado com sucesso!", Toast.LENGTH_SHORT).show();
                } else {
                    bossDAO.atualizarBoss(new Boss(bossId, nome, dificuldade, tentativas, estrategia, notas));
                    Toast.makeText(Editor.this, "Boss atualizado com sucesso!", Toast.LENGTH_SHORT).show();
                }
                finish();
            } catch (DadosInvalidosException e) {
                String campo = e.getCampo();
                if (BossValidator.CAMPO_NOME.equals(campo)) {
                    bossNameAdd.setError(e.getMessage());
                    bossNameAdd.requestFocus();
                } else if (BossValidator.CAMPO_DIFICULDADE.equals(campo)) {
                    dificuldadeAdd.setError(e.getMessage());
                    dificuldadeAdd.requestFocus();
                } else if (BossValidator.CAMPO_TENTATIVAS.equals(campo)) {
                    tentativasAdd.setError(e.getMessage());
                    tentativasAdd.requestFocus();
                } else if (BossValidator.CAMPO_ESTRATEGIA.equals(campo)) {
                    stratAdd.setError(e.getMessage());
                    stratAdd.requestFocus();
                } else if (BossValidator.CAMPO_NOTAS.equals(campo)) {
                    notasAdd.setError(e.getMessage());
                    notasAdd.requestFocus();
                } else {
                    Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
                }
            }
        });

    }
}