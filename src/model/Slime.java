package model;

public class Slime extends Personagem {
    
    public Slime() {
        super("Slime", 40, 8, 2);
    }

    @Override
    public int atacar() {
        int dano = getForca() + (int)(Math.random() * 3);
        System.out.println(getNome() + " lança meleca!");
        return dano;
    }

    public int getRecompensaExp() {
        return 30;
    }
}
