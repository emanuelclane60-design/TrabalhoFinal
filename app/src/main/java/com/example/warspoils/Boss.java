package com.example.warspoils;
public class Boss {
    private int id;
    private String nome;
    private String dificuldade;
    private int tentativas;

    public Boss(int id, String nome, String dificuldade, int tentativas){
        this.id = id;
        this.nome = nome;
        this.dificuldade = dificuldade;
        this.tentativas = tentativas;
    }

    public Boss(String nome, String dificuldade, int tentativas){
        this.nome = nome;
        this.dificuldade = dificuldade;
        this.tentativas = tentativas;
    }

    public int getId(){
        return id;
    }
    public String getNome(){
        return nome;
    }
    public String getDificuldade(){
        return dificuldade;
    }
    public int getTentativas(){
        return tentativas;
    }

    @Override
    public String toString() {
        return nome + "  |  Dificuldade: " + dificuldade + "  |  Tentativas: " + tentativas;
    }
}