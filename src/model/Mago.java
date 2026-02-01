package model;

import java.util.ArrayList;

public class Mago extends Personagem implements UsaMagia {
    private int manaMaxima;
    private int manaAtual;
    private ArrayList<Item> inventario;

    public Mago(String nome) {
        super(nome, 80, 10, 3);
        this.manaMaxima = 100;
        this.manaAtual = 100;
        this.inventario = new ArrayList<>();
        this.inventario.add(new Item("Poção de Mana", "Poção", 40));
        this.inventario.add(new Item("Poção Pequena", "Poção", 25));
    }

    @Override
    public int atacar() {
        int dano = getForca() + (int)(Math.random() * 3);
        System.out.println(getNome() + " ataca com seu cajado!");
        return dano;
    }

    @Override
    public int lancarMagia() {
        if (manaAtual >= 20) {
            manaAtual -= 20;
            int dano = (getForca() * 2) + (int)(Math.random() * 10);
            System.out.println(getNome() + " lança uma BOLA DE FOGO! (Mana: " + manaAtual + "/" + manaMaxima + ")");
            return dano;
        } else {
            System.out.println(getNome() + " não tem mana suficiente! Ataque básico...");
            return atacar();
        }
    }

    @Override
    public int getManaAtual() {
        return manaAtual;
    }

    @Override
    public void restaurarMana(int quantidade) {
        manaAtual += quantidade;
        if (manaAtual > manaMaxima) {
            manaAtual = manaMaxima;
        }
    }

    @Override
    public boolean temMana() {
        return manaAtual >= 20;
    }

    @Override
    protected void subirNivel() {
        super.subirNivel();
        this.manaMaxima += 15;
        this.manaAtual = this.manaMaxima;
    }

    public void adicionarItem(Item item) {
        inventario.add(item);
    }

    public ArrayList<Item> getInventario() {
        return inventario;
    }

    public void usarPocao() {
        for (int i = 0; i < inventario.size(); i++) {
            Item item = inventario.get(i);
            if (item.getTipo().equals("Poção")) {
                if (item.getNome().contains("Mana")) {
                    restaurarMana(item.getValor());
                    System.out.println(getNome() + " usou " + item.getNome() + " e recuperou " + item.getValor() + " de mana!");
                } else {
                    curar(item);
                    System.out.println(getNome() + " usou " + item.getNome() + " e recuperou " + item.getValor() + " de vida!");
                }
                inventario.remove(i);
                return;
            }
        }
        System.out.println("Você não tem poções!");
    }

    public boolean temPocao() {
        for (Item item : inventario) {
            if (item.getTipo().equals("Poção")) {
                return true;
            }
        }
        return false;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Mana: %d/%d", manaAtual, manaMaxima);
    }
}
