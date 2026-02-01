package main;

import controller.SistemaCombate;
import model.*;
import java.util.ArrayList;
import java.util.Scanner;

public class RPGGame {
    private static Scanner scanner = new Scanner(System.in);
    private static Personagem heroi;
    private static SistemaCombate sistemaCombate;
    private static ArrayList<Personagem> inimigos;
    private static int inimigosDerrotados = 0;

    public static void main(String[] args) {
        sistemaCombate = new SistemaCombate(scanner);
        
        exibirBanner();
        menuPrincipal();
        
        scanner.close();
    }

    private static void exibirBanner() {
        System.out.println("\n╔══════════════════════════════════════════╗");
        System.out.println("║                                          ║");
        System.out.println("║-------------EXPEDIÇÃO-16.5---------------║");
        System.out.println("║                                          ║");
        System.out.println("╚══════════════════════════════════════════╝\n");
    }

    private static void menuPrincipal() {
        while (true) {
            try {
                System.out.println("╔════════ MENU PRINCIPAL ════════╗");
                System.out.println("║ 1. Iniciar Nova Aventura       ║");
                System.out.println("║ 2. Ver Regras                  ║");
                System.out.println("║ 3. Sobre o Jogo                ║");
                System.out.println("║ 4. Sair                        ║");
                System.out.println("╚════════════════════════════════╝");
                System.out.print("\nEscolha uma opção: ");
                
                int opcao = Integer.parseInt(scanner.nextLine());
                
                switch (opcao) {
                    case 1:
                        iniciarJogo();
                        break;
                    case 2:
                        exibirRegras();
                        break;
                    case 3:
                        exibirSobre();
                        break;
                    case 4:
                        System.out.println("\n╔═══════════════════════════════╗");
                        System.out.println("║  Obrigado por jogar!          ║");
                        System.out.println("║  Até a próxima aventura!      ║");
                        System.out.println("╚═══════════════════════════════╝\n");
                        return;
                    default:
                        System.out.println("\n✗ Opção inválida! Escolha entre 1 e 4.\n");
                }
                
            } catch (NumberFormatException e) {
                System.out.println("\n✗ ERRO: Digite apenas números!\n");
            } catch (Exception e) {
                System.out.println("\n✗ ERRO inesperado: " + e.getMessage() + "\n");
            }
        }
    }

    private static void iniciarJogo() {
        System.out.println("\n════════════════════════════════════");
        System.out.println("    CRIAÇÃO DE PERSONAGEM");
        System.out.println("════════════════════════════════════\n");
        
        heroi = escolherClasse();
        if (heroi == null) {
            return;
        }
        prepararInimigos();
        loopJogo();
    }

    private static Personagem escolherClasse() {
        while (true) {
            try {
                System.out.println("Escolha sua classe:");
                System.out.println("1. Guerreiro - Alta vida e força física");
                System.out.println("   (Vida: 120 | Força: 18 | Defesa: 8)");
                System.out.println("\n2. Mago - Mestre das magias");
                System.out.println("   (Vida: 80 | Força: 10 | Defesa: 3 | Mana: 100)");
                System.out.print("\nEscolha (1 ou 2): ");
                
                int classe = Integer.parseInt(scanner.nextLine());
                
                System.out.print("Digite o nome do seu herói: ");
                String nome = scanner.nextLine().trim();
                
                if (nome.isEmpty()) {
                    throw new IllegalArgumentException("Nome não pode ser vazio!");
                }
                
                Personagem novoHeroi;
                
                if (classe == 1) {
                    novoHeroi = new Guerreiro(nome);
                    System.out.println("\n✓ Guerreiro " + nome + " criado com sucesso!");
                } else if (classe == 2) {
                    novoHeroi = new Mago(nome);
                    System.out.println("\n✓ Mago " + nome + " criado com sucesso!");
                } else {
                    System.out.println("\n✗ Classe inválida! Escolha 1 ou 2.\n");
                    continue;
                }
                
                System.out.println(novoHeroi);
                System.out.println();
                return novoHeroi;
                
            } catch (NumberFormatException e) {
                System.out.println("\n✗ ERRO: Digite apenas números para a classe!\n");
            } catch (IllegalArgumentException e) {
                System.out.println("\n✗ ERRO: " + e.getMessage() + "\n");
            } catch (Exception e) {
                System.out.println("\n✗ ERRO inesperado: " + e.getMessage() + "\n");
            }
        }
    }

    private static void prepararInimigos() {
        inimigos = new ArrayList<>();
        inimigos.add(new Slime());
        inimigos.add(new Slime());
        inimigos.add(new Slime());
        inimigos.add(new Dragao());
        inimigos.add(new Dragao());
        inimigosDerrotados = 0;
    }

    private static void loopJogo() {
        System.out.println("════════════════════════════════════");
        System.out.println("   A JORNADA COMEÇA!");
        System.out.println("════════════════════════════════════\n");
        
        while (heroi.estaVivo() && inimigosDerrotados < inimigos.size()) {
            Personagem inimigoAtual = inimigos.get(inimigosDerrotados);
            
            System.out.println("Um " + inimigoAtual.getNome() + " selvagem apareceu!");
            System.out.println("Prepare-se para a batalha!\n");
            
            aguardarEnter();
            
            boolean vitoria = sistemaCombate.iniciarCombate(heroi, inimigoAtual);
            
            if (!vitoria) {
                exibirGameOver();
                return;
            }
            
            inimigosDerrotados++;
            
            if (inimigosDerrotados < inimigos.size()) {
                System.out.println("Deseja continuar a aventura?");
                System.out.println("1. Continuar");
                System.out.println("2. Descansar e voltar ao menu");
                System.out.print("\nEscolha: ");
                
                try {
                    int escolha = Integer.parseInt(scanner.nextLine());
                    if (escolha == 2) {
                        System.out.println("\nVocê descansou e voltou à cidade...\n");
                        return;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("\nContinuando a aventura...\n");
                }
            }
        }
        
        if (inimigosDerrotados >= inimigos.size()) {
            exibirVitoria();
        }
    }

    private static void aguardarEnter() {
        System.out.print("Pressione ENTER para continuar...");
        scanner.nextLine();
    }

    private static void exibirGameOver() {
        System.out.println("\n╔════════════════════════════════════╗");
        System.out.println("║                                    ║");
        System.out.println("║          GAME OVER                 ║");
        System.out.println("║                                    ║");
        System.out.println("║    Você foi derrotado na batalha   ║");
        System.out.println("║                                    ║");
        System.out.println("╚════════════════════════════════════╝\n");
        System.out.println("Inimigos derrotados: " + inimigosDerrotados + "/" + inimigos.size());
        System.out.println();
        aguardarEnter();
    }

    private static void exibirVitoria() {
        System.out.println("\n╔════════════════════════════════════╗");
        System.out.println("║                                    ║");
        System.out.println("║       ★ VITÓRIA TOTAL! ★          ║");
        System.out.println("║                                    ║");
        System.out.println("║  Você derrotou todos os inimigos!  ║");
        System.out.println("║                                    ║");
        System.out.println("╚════════════════════════════════════╝\n");
        System.out.println("Status Final:");
        System.out.println(heroi);
        System.out.println("\nParabéns, " + heroi.getNome() + "!");
        System.out.println("Você completou a aventura!\n");
        aguardarEnter();
    }

    private static void exibirRegras() {
        System.out.println("\n╔════════════════════════════════════════════════╗");
        System.out.println("║                REGRAS DO JOGO                  ║");
        System.out.println("╚════════════════════════════════════════════════╝");
        System.out.println("\n1. Escolha entre Guerreiro ou Mago");
        System.out.println("   • Guerreiro: Forte e resistente, ataque físico");
        System.out.println("   • Mago: Fraco fisicamente, mas domina magias\n");
        System.out.println("2. Enfrente inimigos em combates de turnos");
        System.out.println("   • Cada turno você escolhe: Atacar, Especial ou Poção\n");
        System.out.println("3. Ganhe experiência ao derrotar inimigos");
        System.out.println("   • A cada 100 EXP você sobe de nível\n");
        System.out.println("4. Gerencie sua vida e recursos");
        System.out.println("   • Use poções estrategicamente\n");
        System.out.println("5. Derrote todos os inimigos para vencer!");
        System.out.println("════════════════════════════════════════════════\n");
        aguardarEnter();
    }

    private static void exibirSobre() {
        System.out.println("\n╔════════════════════════════════════════════════╗");
        System.out.println("║              SOBRE O JOGO                      ║");
        System.out.println("╚════════════════════════════════════════════════╝");
        System.out.println("\nExpedição-16.5 (RPG de Turnos em Java)");
        System.out.println("Desenvolvido para demonstrar conceitos de POO:\n");
        System.out.println("✓ Abstração e Herança");
        System.out.println("✓ Encapsulamento");
        System.out.println("✓ Polimorfismo (Override e Overload)");
        System.out.println("✓ Interfaces");
        System.out.println("✓ Collections (ArrayList)");
        System.out.println("✓ Tratamento de Exceções\n");
        System.out.println("Disciplina: Programação Orientada a Objetos");
        System.out.println("════════════════════════════════════════════════\n");
        aguardarEnter();
    }
}
