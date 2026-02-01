package model;

import java.util.ArrayList;

public class Guerreiro extends Personagem {
    private ArrayList<Item> inventario;

    public Guerreiro(String nome) {
        super(nome, 120, 18, 8);
        this.inventario = new ArrayList<>();
        this.inventario.add(new Item("Poção Pequena", "Poção", 30));
    }

    @Override
    public int atacar() {
        int dano = getForca() + (int)(Math.random() * 5);
        System.out.println(getNome() + " desfere um golpe poderoso!");
        return dano;
    }

    public int ataqueEspecial() {
        int dano = (int)(getForca() * 1.5);
        System.out.println(getNome() + " usa GOLPE DEVASTADOR!");
        return dano;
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
                curar(item);
                System.out.println(getNome() + " usou " + item.getNome() + " e recuperou " + item.getValor() + " de vida!");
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
}
