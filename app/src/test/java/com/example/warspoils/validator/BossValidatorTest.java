package com.example.warspoils.validator;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import com.example.warspoils.exception.DadosInvalidosException;

import org.junit.Test;

public class BossValidatorTest {

    @Test
    public void deveValidarCamposCorretosERetornarTentativas_RF01_RF03() throws DadosInvalidosException {
        int tentativas = BossValidator.validarCampos(
                "Ricardo, Irmãozão do meio",
                "Moderada",
                "6",
                "Usar ishmael Zwei",
                "Fraco contra bleed"
        );

        assertEquals(6, tentativas);
    }

    @Test
    public void deveLancarExcecaoQuandoNomeEstiverVazio_RF06() {
        try {
            BossValidator.validarCampos(
                    "   ",
                    "Difícil",
                    "10",
                    "Não deixar ele stackar burn",
                    "Sim"
            );
            fail("Deveria ter lançado DadosInvalidosException para nome vazio");
        } catch (DadosInvalidosException e) {
            assertEquals(BossValidator.CAMPO_NOME, e.getCampo());
        }
    }

    @Test
    public void deveLancarExcecaoQuandoTentativasNaoForNumero_RF06() {
        try {
            BossValidator.validarCampos(
                    "Buffet",
                    "Extrema",
                    "FALA PROFESSOR JONATHAN!!!",
                    "Rezar",
                    "não deixar ele stackar os ossos nos sinners"
            );
            fail("Deveria ter lançado DadosInvalidosException para tentativas não numéricas");
        } catch (DadosInvalidosException e) {
            assertEquals(BossValidator.CAMPO_TENTATIVAS, e.getCampo());
        }
    }

    @Test
    public void deveLancarExcecaoQuandoTentativasForNegativo_RF06() {
        try {
            BossValidator.validarCampos(
                    "Lei Heng",
                    "Facil",
                    "-5",
                    "Winrate",
                    "Nerfaram ele e hoje em dia ta bem fraquinho"
            );
            fail("Deveria ter lançado DadosInvalidosException para tentativas negativas");
        } catch (DadosInvalidosException e) {
            assertEquals(BossValidator.CAMPO_TENTATIVAS, e.getCampo());
        }
    }

    @Test(expected = DadosInvalidosException.class)
    public void deveLancarExcecaoQuandoBossForNulo_RF01_RF06() throws DadosInvalidosException {
        BossValidator.validarBoss(null);
    }
}