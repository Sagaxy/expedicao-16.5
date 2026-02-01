package model;

public abstract class Personagem {
    private String nome;
    private int vidaMaxima;
    private int vidaAtual;
    private int forca;
    private int defesa;
    private int nivel;
    private int experiencia;

    public Personagem(String nome, int vidaMaxima, int forca, int defesa) {
        this.nome = nome;
        this.vidaMaxima = vidaMaxima;
        this.vidaAtual = vidaMaxima;
        this.forca = forca;
        this.defesa = defesa;
        this.nivel = 1;
        this.experiencia = 0;
    }

    public abstract int atacar();

    public void receberDano(int dano) {
        int danoReal = Math.max(1, dano - this.defesa);
        this.vidaAtual -= danoReal;
        if (this.vidaAtual < 0) {
            this.vidaAtual = 0;
        }
    }

    public void curar(int pontos) {
        this.vidaAtual += pontos;
        if (this.vidaAtual > this.vidaMaxima) {
            this.vidaAtual = this.vidaMaxima;
        }
    }

    public void curar(Item pocao) {
        if (pocao != null && pocao.getTipo().equals("Poção")) {
            this.curar(pocao.getValor());
        }
    }

    public void ganharExperiencia(int exp) {
        this.experiencia += exp;
        while (this.experiencia >= 100) {
            subirNivel();
            this.experiencia -= 100;
        }
    }

    protected void subirNivel() {
        this.nivel++;
        this.vidaMaxima += 10;
        this.vidaAtual = this.vidaMaxima;
        this.forca += 2;
        this.defesa += 1;
    }

    public boolean estaVivo() {
        return this.vidaAtual > 0;
    }

    public String getNome() {
        return nome;
    }

    public int getVidaMaxima() {
        return vidaMaxima;
    }

    public int getVidaAtual() {
        return vidaAtual;
    }

    public int getForca() {
        return forca;
    }

    public int getDefesa() {
        return defesa;
    }

    public int getNivel() {
        return nivel;
    }

    public int getExperiencia() {
        return experiencia;
    }

    public void setNome(String nome) {
        if (nome != null && !nome.trim().isEmpty()) {
            this.nome = nome;
        }
    }

    public void setVidaAtual(int vidaAtual) {
        if (vidaAtual >= 0 && vidaAtual <= this.vidaMaxima) {
            this.vidaAtual = vidaAtual;
        }
    }

    protected void setForca(int forca) {
        if (forca > 0) {
            this.forca = forca;
        }
    }

    protected void setDefesa(int defesa) {
        if (defesa >= 0) {
            this.defesa = defesa;
        }
    }

    @Override
    public String toString() {
        return String.format("%s (Nível %d) - Vida: %d/%d | Força: %d | Defesa: %d | EXP: %d/100",
                nome, nivel, vidaAtual, vidaMaxima, forca, defesa, experiencia);
    }
}
