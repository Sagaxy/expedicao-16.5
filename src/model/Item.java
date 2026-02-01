package model;

public class Item {
    private String nome;
    private String tipo; // "Poção", "Arma", "Armadura"
    private int valor;

    public Item(String nome, String tipo, int valor) {
        this.nome = nome;
        this.tipo = tipo;
        this.valor = valor;
    }

    public String getNome() {
        return nome;
    }

    public String getTipo() {
        return tipo;
    }

    public int getValor() {
        return valor;
    }

    @Override
    public String toString() {
        return String.format("%s (%s) - Valor: %d", nome, tipo, valor);
    }
}
