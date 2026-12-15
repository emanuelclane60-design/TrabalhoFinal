package com.example.warspoils.model;

public class Boss {
    private int id;
    private String nome;
    private String dificuldade;
    private int tentativas;
    private String estrategia;
    private String notas;

    public Boss(int id, String nome, String dificuldade, int tentativas, String estrategia, String notas) {
        this.id = id;
        this.nome = nome;
        this.dificuldade = dificuldade;
        this.tentativas = tentativas;
        this.estrategia = estrategia;
        this.notas = notas;
    }

    public Boss(String nome, String dificuldade, int tentativas, String estrategia, String notas) {
        this.nome = nome;
        this.dificuldade = dificuldade;
        this.tentativas = tentativas;
        this.estrategia = estrategia;
        this.notas = notas;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getDificuldade() {
        return dificuldade;
    }

    public int getTentativas() {
        return tentativas;
    }

    public String getEstrategia() {
        return estrategia;
    }

    public String getNotas() {
        return notas;
    }

    @Override
    public String toString() {
        return nome + "  |  Dif: " + dificuldade + "  |  Tentativas: " + tentativas;
    }
}