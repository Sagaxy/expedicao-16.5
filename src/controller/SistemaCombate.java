package controller;

import model.*;
import java.util.Scanner;

public class SistemaCombate {
    private Scanner scanner;

    public SistemaCombate(Scanner scanner) {
        this.scanner = scanner;
    }

    private void limparTela() {
        try {
            if (System.getProperty("os.name").contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                new ProcessBuilder("clear").inheritIO().start().waitFor();
            }
        } catch (Exception e) {
        }
    }

    public boolean iniciarCombate(Personagem heroi, Personagem inimigo) {
        System.out.println("\n╔════════════════════════════════════╗");
        System.out.println("║      COMBATE INICIADO!            ║");
        System.out.println("╚════════════════════════════════════╝");
        System.out.println(heroi.getNome() + " VS " + inimigo.getNome());
        System.out.println("════════════════════════════════════\n");

        int turno = 1;

        while (heroi.estaVivo() && inimigo.estaVivo()) {
            System.out.println("─── TURNO " + turno + " ───");
            exibirStatus(heroi, inimigo);

            boolean heroisurvived = turnoJogador(heroi, inimigo);
            if (!heroisurvived) {
                break;
            }

            if (!inimigo.estaVivo()) {
                break;
            }

            turnoInimigo(heroi, inimigo);

            turno++;
            System.out.println();
        }

        System.out.println("\n════════════════════════════════════");
        if (heroi.estaVivo()) {
            System.out.println("✓ VITÓRIA! " + heroi.getNome() + " derrotou " + inimigo.getNome() + "!");
            
            int expGanha = 0;
            if (inimigo instanceof Slime) {
                expGanha = ((Slime) inimigo).getRecompensaExp();
            } else if (inimigo instanceof Dragao) {
                expGanha = ((Dragao) inimigo).getRecompensaExp();
            }
            
            System.out.println("+ " + expGanha + " EXP");
            heroi.ganharExperiencia(expGanha);
            
            if (Math.random() > 0.5) {
                Item itemGanho = new Item("Poção Pequena", "Poção", 30);
                System.out.println("+ Item encontrado: " + itemGanho.getNome());
                
                if (heroi instanceof Guerreiro) {
                    ((Guerreiro) heroi).adicionarItem(itemGanho);
                } else if (heroi instanceof Mago) {
                    ((Mago) heroi).adicionarItem(itemGanho);
                }
            }
            
            System.out.println("════════════════════════════════════\n");
            aguardarEnter();
            limparTela();
            return true;
        } else {
            System.out.println("✗ DERROTA! " + heroi.getNome() + " foi derrotado...");
            System.out.println("════════════════════════════════════\n");
            aguardarEnter();
            limparTela();
            return false;
        }
    }

    private void aguardarEnter() {
        System.out.print("Pressione ENTER para continuar...");
        scanner.nextLine();
    }

    private boolean turnoJogador(Personagem heroi, Personagem inimigo) {
        System.out.println("\n→ Turno de " + heroi.getNome());
        System.out.println("Escolha sua ação:");
        System.out.println("1. Atacar");
        
        if (heroi instanceof Mago && ((Mago) heroi).temMana()) {
            System.out.println("2. Lançar Magia");
        } else if (heroi instanceof Guerreiro) {
            System.out.println("2. Ataque Especial");
        }
        
        if ((heroi instanceof Guerreiro && ((Guerreiro) heroi).temPocao()) ||
            (heroi instanceof Mago && ((Mago) heroi).temPocao())) {
            System.out.println("3. Usar Poção");
        }
        
        System.out.print("\nEscolha: ");
        
        try {
            int escolha = Integer.parseInt(scanner.nextLine());
            
            switch (escolha) {
                case 1:
                    int dano = heroi.atacar();
                    inimigo.receberDano(dano);
                    System.out.println("→ " + inimigo.getNome() + " recebeu " + dano + " de dano!");
                    break;
                    
                case 2:
                    if (heroi instanceof Mago) {
                        Mago mago = (Mago) heroi;
                        int danoMagia = mago.lancarMagia();
                        inimigo.receberDano(danoMagia);
                        System.out.println("→ " + inimigo.getNome() + " recebeu " + danoMagia + " de dano!");
                    } else if (heroi instanceof Guerreiro) {
                        Guerreiro guerreiro = (Guerreiro) heroi;
                        int danoEspecial = guerreiro.ataqueEspecial();
                        inimigo.receberDano(danoEspecial);
                        System.out.println("→ " + inimigo.getNome() + " recebeu " + danoEspecial + " de dano!");
                    }
                    break;
                    
                case 3:
                    if (heroi instanceof Guerreiro) {
                        ((Guerreiro) heroi).usarPocao();
                    } else if (heroi instanceof Mago) {
                        ((Mago) heroi).usarPocao();
                    }
                    break;
                    
                default:
                    System.out.println("Ação inválida! Você perdeu o turno.");
            }
            return true;
            
        } catch (NumberFormatException e) {
            System.out.println("Entrada inválida! Digite um número. Você perdeu o turno.");
            return true;
        }
    }

    private void turnoInimigo(Personagem heroi, Personagem inimigo) {
        System.out.println("\n→ Turno de " + inimigo.getNome());
        
        try {
            Thread.sleep(800);
        } catch (InterruptedException e) {
        }
        
        int dano = inimigo.atacar();
        heroi.receberDano(dano);
        System.out.println("→ " + heroi.getNome() + " recebeu " + dano + " de dano!");
    }

    private void exibirStatus(Personagem heroi, Personagem inimigo) {
        System.out.println("\n╔═══════════════════════════════════════╗");
        System.out.println("║ HERÓI                                 ║");
        System.out.println("╠═══════════════════════════════════════╣");
        System.out.println("║ " + String.format("%-36s", heroi.getNome()).substring(0, Math.min(36, heroi.getNome().length())) + " ║");
        System.out.println("║ Vida: " + String.format("%-30s", heroi.getVidaAtual() + "/" + heroi.getVidaMaxima()).substring(0, 30) + " ║");
        System.out.println("║ Força: " + String.format("%-29s", heroi.getForca() + " | Defesa: " + heroi.getDefesa()).substring(0, 29) + " ║");
        System.out.println("║ Nível: " + String.format("%-29s", heroi.getNivel() + " | EXP: " + heroi.getExperiencia() + "/100").substring(0, 29) + " ║");
        System.out.println("╚═══════════════════════════════════════╝");
        
        System.out.println("\n╔═══════════════════════════════════════╗");
        System.out.println("║ INIMIGO                               ║");
        System.out.println("╠═══════════════════════════════════════╣");
        System.out.println("║ " + String.format("%-36s", inimigo.getNome()).substring(0, Math.min(36, inimigo.getNome().length())) + " ║");
        System.out.println("║ Vida: " + String.format("%-30s", inimigo.getVidaAtual() + "/" + inimigo.getVidaMaxima()).substring(0, 30) + " ║");
        System.out.println("║ Força: " + String.format("%-29s", inimigo.getForca() + " | Defesa: " + inimigo.getDefesa()).substring(0, 29) + " ║");
        System.out.println("╚═══════════════════════════════════════╝");
        System.out.println();
    }
}
