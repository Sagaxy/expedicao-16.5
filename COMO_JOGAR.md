# Como Jogar - Expedição-16.5

## 🎮 Execução no terminal

### Passo a passo
```bash
# Compilar
javac -d bin src/model/*.java src/controller/*.java src/main/*.java

# Executar
java -cp bin main.RPGGame
```
### ou apenas
```bash

java src/main/RPGGame.java
```

---

## 📖 Guia de Jogo

### Escolha de Classe

**🗡️ Guerreiro**
- Vida: 120 HP
- Força: 18
- Defesa: 8
- Ataques: Físico normal e Golpe Devastador
- Vantagem: Alta resistência e dano físico

**🔮 Mago**
- Vida: 80 HP
- Força: 10
- Defesa: 3
- Mana: 100
- Ataques: Cajado (básico) e Bola de Fogo (mágico)
- Vantagem: Alto dano mágico

---

### Combate em Turnos

Durante o combate, você pode:

1. **Atacar** - Ataque básico da sua classe
2. **Habilidade Especial**
   - Guerreiro: Golpe Devastador (1.5x dano)
   - Mago: Bola de Fogo (2x dano, custa 20 mana)
3. **Usar Poção** - Restaura vida (ou mana para Mago)

---

### Inimigos

**Slime** 🟢
- Vida: 40 HP
- Inimigo fraco, bom para iniciantes
- Recompensa: 30 EXP

**Dragão** 🐉
- Vida: 150 HP
- Boss forte com ataques de fogo
- Recompensa: 100 EXP

---

### Sistema de Progressão

- 🌟 **Subir de Nível**: A cada 100 EXP acumulados
- 📈 **Ganhos por Nível**:
  - +10 Vida Máxima
  - +2 Força
  - +1 Defesa
  - Mago ganha +15 Mana Máxima

---

### Objetivo

Derrote todos os 5 inimigos para vencer o jogo!
- 3 Slimes
- 2 Dragões

---

## 💡 Dicas Estratégicas

1. **Guerreiro**: Use poções quando sua vida estiver abaixo de 30%
2. **Mago**: Balance entre magias e ataques básicos para gerenciar mana
3. **Preserve recursos**: Não use todas as poções nos primeiros inimigos
4. **Suba de nível**: Tente ganhar níveis antes de enfrentar os Dragões

---

## 🎯 Requisitos de POO Implementados

✅ Abstração e Herança  
✅ Encapsulamento  
✅ Polimorfismo (Override e Overload)  
✅ Interfaces  
✅ Collections (ArrayList)  
✅ Tratamento de Exceções  

---

Boa sorte, aventureiro! 🗡️✨
