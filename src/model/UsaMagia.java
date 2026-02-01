package model;

public interface UsaMagia {
    int lancarMagia();
    int getManaAtual();
    void restaurarMana(int quantidade);
    boolean temMana();
}
