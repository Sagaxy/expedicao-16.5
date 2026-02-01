# Expedição-16.5 - Documentação do Projeto

## Disciplina: Programação Orientada a Objetos (POO)

---

## 1. Descrição do Sistema

Este projeto implementa o RPG de turnos Expedição-16.5 em Java, desenvolvido para demonstrar os conceitos fundamentais de Programação Orientada a Objetos. O jogo é executável via terminal e permite ao jogador escolher uma classe de herói, enfrentar monstros em combates de turno, gerenciar atributos e itens, e progredir através da experiência acumulada.

---

## 2. Arquitetura do Sistema

### 2.1 Estrutura de Pacotes

```
src/
├── model/          # Classes do modelo de domínio
│   ├── Personagem.java      (classe abstrata base)
│   ├── Guerreiro.java       (herói - herda de Personagem)
│   ├── Mago.java            (herói - herda de Personagem, implementa UsaMagia)
│   ├── Slime.java           (inimigo - herda de Personagem)
│   ├── Dragao.java          (inimigo - herda de Personagem)
│   ├── Item.java            (representa itens do jogo)
│   └── UsaMagia.java        (interface para personagens mágicos)
├── controller/     # Lógica de controle
│   └── SistemaCombate.java  (gerencia combates em turnos)
└── main/           # Classe principal
    └── RPGGame.java         (menu e fluxo principal do jogo)
```

---

## 3. Conceitos de POO Implementados

### 3.1 Abstração e Herança

**Classe Abstrata Base: `Personagem`**
- Define atributos comuns: `nome`, `vidaMaxima`, `vidaAtual`, `forca`, `defesa`, `nivel`, `experiencia`
- Declara método abstrato `atacar()` que deve ser implementado pelas subclasses
- Implementa métodos comuns: `receberDano()`, `curar()`, `ganharExperiencia()`, `subirNivel()`

**Hierarquia de Classes:**
```
Personagem (abstrata)
├── Guerreiro (herói)
├── Mago (herói + UsaMagia)
├── Slime (inimigo básico)
└── Dragao (inimigo chefe)
```

### 3.2 Encapsulamento

- **Atributos privados**: Todos os atributos das classes são `private`
- **Getters e Setters**: Acesso controlado aos atributos
- **Validação de dados**: 
  - `setNome()`: valida que o nome não seja vazio
  - `setVidaAtual()`: garante que a vida não ultrapasse o máximo
  - `setForca()` e `setDefesa()`: garantem valores positivos

### 3.3 Polimorfismo

#### Sobrescrita (@Override):
Cada tipo de personagem implementa seu próprio método `atacar()`:
- **Guerreiro**: Ataque físico forte
- **Mago**: Ataque fraco com cajado (básico) ou magia
- **Slime**: Ataque fraco com meleca
- **Dragão**: Alterna entre fogo e garras

#### Sobrecarga (Overload):
Classe `Personagem` possui dois métodos `curar()`:
1. `curar(int pontos)` - cura com valor direto
2. `curar(Item pocao)` - cura usando um item poção

### 3.4 Interfaces

**Interface `UsaMagia`:**
- Define comportamento transversal para personagens que usam magia
- Métodos: `lancarMagia()`, `getManaAtual()`, `restaurarMana()`, `temMana()`
- Implementada pela classe `Mago`

### 3.5 Collections (ArrayList)

**Uso de ArrayList para gerenciar:**
- **Inventário do jogador**: `ArrayList<Item>` nas classes `Guerreiro` e `Mago`
- **Lista de inimigos**: `ArrayList<Personagem>` na classe `RPGGame`

### 3.6 Tratamento de Exceções

**Uso de try-catch em:**
- **Menu principal**: Captura `NumberFormatException` para entradas inválidas
- **Escolha de classe**: Valida entrada do usuário e nome do personagem
- **Sistema de combate**: Trata erros de entrada durante escolha de ações
- **Exceção customizada**: `IllegalArgumentException` para nome vazio

---

## 4. Classes Principais e Responsabilidades

### 4.1 `Personagem` (model/Personagem.java)
- **Responsabilidade**: Classe abstrata base para todos os personagens
- **Atributos**: vida, força, defesa, nível, experiência
- **Métodos principais**: 
  - `atacar()` - abstrato, implementado pelas subclasses
  - `receberDano(int)` - aplica dano considerando defesa
  - `curar(int)` e `curar(Item)` - sobrecarga para cura
  - `ganharExperiencia(int)` - sistema de progressão
  - `subirNivel()` - aumenta atributos ao subir de nível

### 4.2 `Guerreiro` (model/Guerreiro.java)
- **Responsabilidade**: Herói focado em combate físico
- **Herança**: Estende `Personagem`
- **Atributos especiais**: ArrayList de itens (inventário)
- **Métodos especiais**:
  - `atacar()` - ataque físico forte
  - `ataqueEspecial()` - golpe devastador (1.5x força)
  - `usarPocao()` - consome poção do inventário

### 4.3 `Mago` (model/Mago.java)
- **Responsabilidade**: Herói especializado em magia
- **Herança**: Estende `Personagem` e implementa `UsaMagia`
- **Atributos especiais**: mana, ArrayList de itens
- **Métodos especiais**:
  - `atacar()` - ataque físico fraco
  - `lancarMagia()` - bola de fogo (consome 20 mana, 2x força)
  - `restaurarMana(int)` - recupera mana

### 4.4 `Slime` e `Dragao` (model/)
- **Responsabilidade**: Inimigos com comportamentos distintos
- **Slime**: Inimigo básico, fraco, recompensa 30 EXP
- **Dragão**: Chefe forte, alterna ataques, recompensa 100 EXP

### 4.5 `SistemaCombate` (controller/SistemaCombate.java)
- **Responsabilidade**: Gerencia a lógica de combate em turnos
- **Métodos principais**:
  - `iniciarCombate()` - loop principal do combate
  - `turnoJogador()` - processa ações do jogador
  - `turnoInimigo()` - processa ataque do inimigo
  - `exibirStatus()` - mostra informações da batalha

### 4.6 `RPGGame` (main/RPGGame.java)
- **Responsabilidade**: Ponto de entrada e fluxo principal do jogo
- **Funcionalidades**:
  - Menu principal com 4 opções
  - Criação de personagem
  - Loop de jogo com sequência de batalhas
  - Exibição de vitória/derrota
  - Sistema completo de menus

---

## 5. Fluxo do Jogo

1. **Menu Principal**
   - Iniciar Nova Aventura
   - Ver Regras
   - Sobre o Jogo
   - Sair

2. **Criação de Personagem**
   - Escolher classe (Guerreiro ou Mago)
   - Definir nome do herói

3. **Loop de Combate**
   - Encontrar inimigo aleatório
   - Combate em turnos até vitória/derrota
   - Ganhar recompensas (EXP e itens)
   - Continuar ou descansar

4. **Condições de Término**
   - Vitória: Derrotar todos os 5 inimigos
   - Derrota: Vida do herói chegar a 0

---

## 6. Regras de Negócio

### 6.1 Sistema de Combate
- **Turnos alternados**: Jogador ataca → Inimigo ataca
- **Cálculo de dano**: `Dano Real = max(1, Ataque - Defesa)`
- **Condição de vitória**: Um dos lados fica com vida ≤ 0

### 6.2 Sistema de Progressão
- **Experiência**: Cada inimigo dá EXP ao ser derrotado
- **Subir de nível**: A cada 100 EXP acumulados
- **Ganhos por nível**:
  - +10 vida máxima
  - +2 força
  - +1 defesa
  - Mago: +15 mana máxima

### 6.3 Sistema de Itens
- **Poções**: Restauram vida ou mana
- **Drop de itens**: 50% de chance ao vencer combate
- **Inventário**: Gerenciado com ArrayList

---

## 7. Compilação e Execução

### Passo a passo (terminal)
```bash
# Compilar
javac -d bin src/model/*.java src/controller/*.java src/main/*.java

# Executar
java -cp bin main.RPGGame
```

### Compilar o projeto:
```bash
cd /home/sam/git-projects/expedicao-16.5
javac -d bin src/model/*.java src/controller/*.java src/main/*.java
```

### Executar o jogo:
```bash
java -cp bin main.RPGGame
```

---

## 8. Requisitos Atendidos

✅ **Abstração e Herança**: Classe abstrata `Personagem` com 4 subclasses  
✅ **Encapsulamento**: Getters/Setters com validação  
✅ **Polimorfismo Override**: Método `atacar()` sobrescrito em cada classe  
✅ **Polimorfismo Overload**: Método `curar()` com duas assinaturas  
✅ **Interfaces**: Interface `UsaMagia` implementada por `Mago`  
✅ **Collections**: ArrayList para inventário e lista de inimigos  
✅ **Tratamento de Exceções**: try-catch em todas as entradas do usuário  

---

## 9. Melhorias Futuras (Opcionais)

- Sistema de save/load do progresso
- Mais classes de heróis (Arqueiro, Paladino)
- Mais tipos de inimigos
- Sistema de equipamentos (armas, armaduras)
- Loja para comprar itens
- Dungeons com múltiplos andares
- Boss battles especiais

---

## 10. Autor

Projeto desenvolvido como trabalho final da disciplina de Programação Orientada a Objetos (POO).
