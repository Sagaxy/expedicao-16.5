package model;

public class Dragao extends Personagem {
    private boolean podeUsarFogo;

    public Dragao() {
        super("Dragão", 150, 25, 10);
        this.podeUsarFogo = true;
    }

    @Override
    public int atacar() {
        if (podeUsarFogo && Math.random() > 0.3) {
            return ataqueComFogo();
        } else {
            return ataqueGarra();
        }
    }

    private int ataqueComFogo() {
        int dano = (int)(getForca() * 1.5) + (int)(Math.random() * 10);
        System.out.println(getNome() + " cospe FOGO INFERNAL!");
        podeUsarFogo = false;
        return dano;
    }

    private int ataqueGarra() {
        int dano = getForca() + (int)(Math.random() * 8);
        System.out.println(getNome() + " ataca com suas garras afiadas!");
        podeUsarFogo = true;
        return dano;
    }

    public int getRecompensaExp() {
        return 100;
    }
}
