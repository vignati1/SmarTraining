package com.example.smartraining;

public class EsercizioSvolto {
    private String nome;
    private int serie;
    private int ripetizioni;
    private int peso;
    private int recupero;

    public EsercizioSvolto(String nome, int serie, int ripetizioni, int peso, int recupero) {
        this.nome = nome;
        this.serie = serie;
        this.ripetizioni = ripetizioni;
        this.peso = peso;
        this.recupero = recupero;
    }

    public String getNome() { return nome; }
    public int getSerie() { return serie; }
    public int getRipetizioni() { return ripetizioni; }
    public int getPeso() { return peso; }
    public int getRecupero() { return recupero; }

    public String toString() {
        return nome + " " + serie + "x" + ripetizioni + " " + peso + "kg " + recupero + "s";
    }
}