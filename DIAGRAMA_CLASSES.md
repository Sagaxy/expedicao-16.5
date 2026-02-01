# Diagrama de Classes - RPG de Turnos

## Hierarquia de Classes

```
┌─────────────────────────────────────┐
│      <<abstract>>                   │
│        Personagem                   │
├─────────────────────────────────────┤
│ - nome: String                      │
│ - vidaMaxima: int                   │
│ - vidaAtual: int                    │
│ - forca: int                        │
│ - defesa: int                       │
│ - nivel: int                        │
│ - experiencia: int                  │
├─────────────────────────────────────┤
│ + atacar(): int [abstract]          │
│ + receberDano(int): void            │
│ + curar(int): void                  │
│ + curar(Item): void                 │
│ + ganharExperiencia(int): void      │
│ # subirNivel(): void                │
│ + estaVivo(): boolean               │
│ + getters/setters                   │
└─────────────────────────────────────┘
                   △
                   │
         ┌─────────┼─────────┐
         │         │         │
    ┌────┴────┐ ┌──┴───┐ ┌──┴────┐ ┌───────┐
    │Guerreiro│ │ Mago │ │ Slime │ │Dragao │
    └─────────┘ └──────┘ └───────┘ └───────┘
                   │
                   │ implements
                   ▼
            ┌─────────────┐
            │<<interface>>│
            │  UsaMagia   │
            └─────────────┘
```

---

## Classes Detalhadas

### Guerreiro extends Personagem
```
┌─────────────────────────────────────┐
│           Guerreiro                 │
├─────────────────────────────────────┤
│ - inventario: ArrayList<Item>       │
├─────────────────────────────────────┤
│ + atacar(): int [@Override]         │
│ + ataqueEspecial(): int             │
│ + adicionarItem(Item): void         │
│ + usarPocao(): void                 │
│ + temPocao(): boolean               │
│ + getInventario(): ArrayList<Item>  │
└─────────────────────────────────────┘
```

### Mago extends Personagem implements UsaMagia
```
┌─────────────────────────────────────┐
│              Mago                   │
├─────────────────────────────────────┤
│ - manaMaxima: int                   │
│ - manaAtual: int                    │
│ - inventario: ArrayList<Item>       │
├─────────────────────────────────────┤
│ + atacar(): int [@Override]         │
│ + lancarMagia(): int                │
│ + getManaAtual(): int               │
│ + restaurarMana(int): void          │
│ + temMana(): boolean                │
│ + adicionarItem(Item): void         │
│ + usarPocao(): void                 │
│ + temPocao(): boolean               │
│ + toString(): String [@Override]    │
└─────────────────────────────────────┘
```

### Slime extends Personagem
```
┌─────────────────────────────────────┐
│              Slime                  │
├─────────────────────────────────────┤
│ (sem atributos adicionais)          │
├─────────────────────────────────────┤
│ + atacar(): int [@Override]         │
│ + getRecompensaExp(): int           │
└─────────────────────────────────────┘
```

### Dragao extends Personagem
```
┌─────────────────────────────────────┐
│             Dragao                  │
├─────────────────────────────────────┤
│ - podeUsarFogo: boolean             │
├─────────────────────────────────────┤
│ + atacar(): int [@Override]         │
│ - ataqueComFogo(): int              │
│ - ataqueGarra(): int                │
│ + getRecompensaExp(): int           │
└─────────────────────────────────────┘
```

---

## Interface UsaMagia
```
┌─────────────────────────────────────┐
│      <<interface>>                  │
│         UsaMagia                    │
├─────────────────────────────────────┤
│ + lancarMagia(): int                │
│ + getManaAtual(): int               │
│ + restaurarMana(int): void          │
│ + temMana(): boolean                │
└─────────────────────────────────────┘
```

---

## Classe Item
```
┌─────────────────────────────────────┐
│              Item                   │
├─────────────────────────────────────┤
│ - nome: String                      │
│ - tipo: String                      │
│ - valor: int                        │
├─────────────────────────────────────┤
│ + getNome(): String                 │
│ + getTipo(): String                 │
│ + getValor(): int                   │
│ + toString(): String                │
└─────────────────────────────────────┘
```

---

## Controller: SistemaCombate
```
┌─────────────────────────────────────┐
│         SistemaCombate              │
├─────────────────────────────────────┤
│ - scanner: Scanner                  │
├─────────────────────────────────────┤
│ + iniciarCombate(                   │
│     Personagem, Personagem          │
│   ): boolean                        │
│ - turnoJogador(                     │
│     Personagem, Personagem          │
│   ): boolean                        │
│ - turnoInimigo(                     │
│     Personagem, Personagem          │
│   ): void                           │
│ - exibirStatus(                     │
│     Personagem, Personagem          │
│   ): void                           │
└─────────────────────────────────────┘
```

---

## Main: RPGGame
```
┌─────────────────────────────────────┐
│            RPGGame                  │
├─────────────────────────────────────┤
│ - scanner: Scanner [static]         │
│ - heroi: Personagem [static]        │
│ - sistemaCombate: [static]          │
│   SistemaCombate                    │
│ - inimigos: [static]                │
│   ArrayList<Personagem>             │
│ - inimigosDerrotados: int [static]  │
├─────────────────────────────────────┤
│ + main(String[]): void [static]     │
│ - exibirBanner(): void [static]     │
│ - menuPrincipal(): void [static]    │
│ - iniciarJogo(): void [static]      │
│ - escolherClasse(): [static]        │
│   Personagem                        │
│ - prepararInimigos(): void [static] │
│ - loopJogo(): void [static]         │
│ - exibirGameOver(): void [static]   │
│ - exibirVitoria(): void [static]    │
│ - exibirRegras(): void [static]     │
│ - exibirSobre(): void [static]      │
└─────────────────────────────────────┘
```

---

## Relacionamentos

```
RPGGame ──uses──> SistemaCombate
RPGGame ──creates──> Personagem (Guerreiro, Mago)
RPGGame ──manages──> ArrayList<Personagem> (inimigos)

SistemaCombate ──processes──> Personagem (combate)

Guerreiro ──has──> ArrayList<Item>
Mago ──has──> ArrayList<Item>
Mago ──implements──> UsaMagia

Personagem ──uses──> Item (no método curar)
```

---

## Conceitos de POO por Classe

| Classe | Abstração | Herança | Encap. | Polimorf. | Interface | Collections |
|--------|-----------|---------|--------|-----------|-----------|-------------|
| Personagem | ✓ (abstract) | ✓ (base) | ✓ | ✓ (overload) | - | - |
| Guerreiro | - | ✓ | ✓ | ✓ (override) | - | ✓ |
| Mago | - | ✓ | ✓ | ✓ (override) | ✓ | ✓ |
| Slime | - | ✓ | ✓ | ✓ (override) | - | - |
| Dragao | - | ✓ | ✓ | ✓ (override) | - | - |
| RPGGame | - | - | - | - | - | ✓ |
