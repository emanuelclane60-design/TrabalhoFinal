package com.example.warspoils.validator;

import com.example.warspoils.exception.DadosInvalidosException;
import com.example.warspoils.model.Boss;

public class BossValidator {

    public static final String CAMPO_NOME = "nome";
    public static final String CAMPO_DIFICULDADE = "dificuldade";
    public static final String CAMPO_TENTATIVAS = "tentativas";
    public static final String CAMPO_ESTRATEGIA = "estrategia";
    public static final String CAMPO_NOTAS = "notas";

    public static int validarCampos(
            String nome,
            String dificuldade,
            String tentativasTexto,
            String estrategia,
            String notas
    ) throws DadosInvalidosException {
        if (isVazio(nome)) {
            throw new DadosInvalidosException("Preencha o nome do boss!", CAMPO_NOME);
        }
        if (isVazio(dificuldade)) {
            throw new DadosInvalidosException("Preencha a dificuldade!", CAMPO_DIFICULDADE);
        }
        if (isVazio(tentativasTexto)) {
            throw new DadosInvalidosException("Preencha o número de tentativas!", CAMPO_TENTATIVAS);
        }
        if (isVazio(estrategia)) {
            throw new DadosInvalidosException("Preencha a estratégia!", CAMPO_ESTRATEGIA);
        }
        if (isVazio(notas)) {
            throw new DadosInvalidosException("Preencha as notas!", CAMPO_NOTAS);
        }

        int tentativas;
        try {
            tentativas = Integer.parseInt(tentativasTexto.trim());
        } catch (NumberFormatException e) {
            throw new DadosInvalidosException("Digite apenas números válidos!", CAMPO_TENTATIVAS);
        }

        if (tentativas < 0) {
            throw new DadosInvalidosException("O número de tentativas não pode ser negativo!", CAMPO_TENTATIVAS);
        }

        return tentativas;
    }

    public static void validarBoss(Boss boss) throws DadosInvalidosException {
        if (boss == null) {
            throw new DadosInvalidosException("Os dados do boss não podem ser nulos.");
        }
        validarCampos(
                boss.getNome(),
                boss.getDificuldade(),
                String.valueOf(boss.getTentativas()),
                boss.getEstrategia(),
                boss.getNotas()
        );
    }

    private static boolean isVazio(String valor) {
        return valor == null || valor.trim().isEmpty();
    }
}
