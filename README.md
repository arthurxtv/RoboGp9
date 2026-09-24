# 🤖 RoboGp9 — Robocode

Robô de batalha desenvolvido para a plataforma **Robocode** como parte do Trabalho Prático 3 (TP3) da disciplina de **Lógica de Programação** do CEFET-MG — Unidade Contagem.

O projeto utiliza conceitos de **Programação Orientada a Objetos (POO)**, **máquina de estados finitos**, **estratégias de movimentação e mira**, além de estruturas de dados como `HashMap`.

---

## 👥 Equipe

* **Arthur Taveira de Morais**
* **Luiz Gustavo Guedes Barbosa**
* **Pedro Jorge**

**Instituição:** Centro Federal de Educação Tecnológica de Minas Gerais — CEFET-MG
**Unidade:** Contagem
**Ano:** 2026

---

## 📌 Sobre o projeto

O **RoboGp9** é um agente autônomo desenvolvido em Java para competir na plataforma Robocode.

O robô foi projetado para atuar em duas etapas principais:

### Etapa 1 — Reconhecimento e missão

Inicialmente, o RoboGp9 deve:

1. Reconhecer a presença do robô `lp2.alisson`.
2. Identificar a parede mais próxima.
3. Deslocar-se até a parede identificada.
4. Sair da região protegida pelo **Border Guard**, caso necessário.
5. Realizar o patrulhamento da arena.
6. Percorrer os quatro cantos da arena.
7. Dirigir-se ao centro da arena.
8. Localizar o robô `lp2.alisson`.
9. Mirar e realizar disparos contra o alvo.

### Etapa 2 — Torneio

Após a execução da missão inicial, o RoboGp9 utiliza estratégias próprias de **movimentação, radar, mira e ataque** para enfrentar outros robôs em batalhas da plataforma Robocode.

---

## 🎯 Objetivos

O projeto teve como principais objetivos:

* Desenvolver um robô funcional utilizando o Robocode;
* Aplicar conceitos de Programação Orientada a Objetos;
* Utilizar **herança e polimorfismo**;
* Implementar uma **Máquina de Estados Finitos (FSM)**;
* Desenvolver estratégias de movimentação;
* Desenvolver estratégias de mira e ataque;
* Utilizar estruturas de dados para armazenamento das informações dos inimigos;
* Organizar o projeto em diferentes classes e responsabilidades;
* Utilizar Git e GitHub para versionamento e colaboração;
* Realizar testes experimentais contra diferentes robôs.

---

## 🛠️ Tecnologias utilizadas

* **Java 25**
* **Robocode**
* **Git**
* **GitHub**
* Programação Orientada a Objetos
* Máquina de Estados Finitos
* `HashMap`
* Estratégias de movimentação e mira

---

## 🧠 Arquitetura do projeto

O projeto foi dividido em diferentes classes e interfaces para separar as responsabilidades do robô.

A estrutura principal pode ser representada da seguinte forma:

```text
RoboGp9
│
├── Arena
│
├── RastreadorInimigo
│   └── HashMap de inimigos
│
├── ZonaBorderGuard
│
├── GerenciadorEstados
│   └── Estado
│       ├── EstadoReconhecimento
│       └── EstadoEtapa1
│
├── MovimentoU
│
├── EstrategiaMovimento
│   └── MovimentoOrbital
│
├── EstrategiaMira
│   └── MiraRadarTravado
│
├── InfoInimigo
└── InfoParede
```

Essa organização permite separar as responsabilidades relacionadas à arena, inimigos, movimentação, mira, estados e informações utilizadas pelo robô.

---

# 🔄 Máquina de Estados

O comportamento principal do RoboGp9 é controlado por uma **Máquina de Estados Finitos**.

A interface `Estado` define o contrato utilizado pelos estados:

```java
public interface Estado {
    void executar();
    Estado proximoEstado();
}
```

O `GerenciadorEstados` mantém uma referência para o estado atual e controla sua execução e transição.

### Estados principais

```text
┌──────────────────────┐
│ EstadoReconhecimento │
└──────────┬───────────┘
           │
           │ Alisson detectado
           ▼
┌──────────────────────┐
│    EstadoEtapa1      │
└──────────┬───────────┘
           │
           ├── PAREDE
           │
           ├── PATRULHA
           │
           └── ATAQUE
```

### Estado de Reconhecimento

Enquanto o robô `lp2.alisson` não é localizado, o RoboGp9 permanece no estado de reconhecimento.

Nesse estado, o robô:

* movimenta-se pela arena;
* utiliza o radar para procurar inimigos;
* registra os inimigos detectados;
* identifica o inimigo mais próximo;
* utiliza a estratégia de mira e ataque;
* verifica se o alvo `lp2.alisson` foi localizado.

Quando o alvo é identificado, ocorre a transição para o `EstadoEtapa1`.

### Estado Etapa 1

O `EstadoEtapa1` concentra três fases:

```text
PAREDE
   ↓
PATRULHA
   ↓
ATAQUE
```

#### PAREDE

Identifica a parede mais próxima e movimenta o robô até ela.

#### PATRULHA

Após chegar à parede, o robô percorre os quatro cantos da arena.

#### ATAQUE

Após concluir a patrulha, o robô desloca-se para o centro da arena e passa a procurar e atacar o `lp2.alisson`.

A utilização de fases dentro do próprio estado foi adotada também como uma forma de reduzir o tamanho final do robô.

---

# 🧱 Identificação da parede mais próxima

A classe `Arena` é responsável por obter informações sobre o campo de batalha.

O método:

```java
paredeMaisProxima()
```

calcula qual das quatro paredes está mais próxima do robô.

O sistema considera as orientações utilizadas pelo Robocode:

```text
              0°
               ↑
               |
270°  ←────────┼────────→  90°
               |
               ↓
              180°
```

A distância entre o robô e os limites da arena é utilizada para determinar a parede mais próxima.

As informações calculadas são armazenadas em um objeto `InfoParede`, que contém:

* ângulo da parede;
* distância até a parede.

---

# 👾 Rastreamento dos inimigos

A classe `RastreadorInimigo` é responsável por armazenar e atualizar as informações dos robôs detectados.

As informações são armazenadas em um:

```java
HashMap<String, InfoInimigo>
```

A chave utilizada é o nome do robô.

Dessa forma, quando um inimigo já registrado é escaneado novamente, suas informações podem ser atualizadas sem criar uma nova entrada duplicada.

Entre os principais métodos estão:

```text
atualizar()
getInimigo()
getInimigoMaisProximo()
detectarRoboAlisson()
```

O `RastreadorInimigo` permite, portanto:

* registrar inimigos;
* atualizar informações;
* consultar um inimigo específico;
* identificar o inimigo mais próximo;
* verificar a presença do `lp2.alisson`.

---

# 🛡️ Border Guard

A classe `ZonaBorderGuard` é responsável por verificar se o robô está dentro da região protegida do Border Guard.

Caso o robô entre nessa região, o método:

```java
fugirDaZona()
```

é utilizado para determinar uma posição segura e retirar o robô da área protegida.

A posição segura é calculada utilizando as coordenadas atuais do robô e os limites da arena.

---

# 🏃 Estratégia de movimentação

O projeto utiliza o padrão de estratégia para permitir a separação entre o robô e sua forma de movimentação.

A interface:

```java
EstrategiaMovimento
```

define o comportamento que uma estratégia de movimentação deve implementar.

A principal implementação utilizada é:

```java
MovimentoOrbital
```

## Movimento Orbital

O RoboGp9 utiliza uma movimentação orbital durante as batalhas.

A estratégia busca manter uma distância aproximada de:

```text
150 pixels
```

do inimigo.

O robô calcula uma direção perpendicular ao inimigo e ajusta sua movimentação para circular ao redor dele.

```text
             RoboGp9
                ↗
              ↗
            ↗
       ┌─────────────┐
       │   INIMIGO   │
       └─────────────┘
            ↘
              ↘
                ↘
```

Essa movimentação evita que o robô permaneça parado ou siga diretamente em direção ao adversário, dificultando a mira do oponente.

---

# 🎯 Estratégia de mira e ataque

A interface:

```java
EstrategiaMira
```

define o comportamento das estratégias de mira.

A implementação utilizada pelo RoboGp9 é:

```java
MiraRadarTravado
```

Essa estratégia calcula a posição absoluta do inimigo a partir do `bearing` obtido pelo radar.

Em seguida:

1. Calcula o ângulo até o inimigo;
2. Ajusta o canhão;
3. Ajusta o radar;
4. Verifica o alinhamento;
5. Realiza o disparo.

O radar utiliza uma velocidade elevada para acompanhar o alvo.

A estratégia de ataque é integrada à estratégia de mira, reduzindo a quantidade de componentes independentes no robô.

---

# 📦 Principais classes

| Classe/Interface       | Responsabilidade                            |
| ---------------------- | ------------------------------------------- |
| `RoboGp9`              | Classe principal do robô                    |
| `Arena`                | Informações e cálculos relacionados à arena |
| `RastreadorInimigo`    | Registro e atualização dos inimigos         |
| `InfoInimigo`          | Armazena informações de um inimigo          |
| `InfoParede`           | Armazena informações da parede mais próxima |
| `ZonaBorderGuard`      | Controle da região protegida                |
| `GerenciadorEstados`   | Controle dos estados do robô                |
| `Estado`               | Interface da máquina de estados             |
| `EstadoReconhecimento` | Estado inicial de reconhecimento            |
| `EstadoEtapa1`         | Controle da missão principal                |
| `MovimentoU`           | Métodos auxiliares de movimentação          |
| `EstrategiaMovimento`  | Interface das estratégias de movimento      |
| `MovimentoOrbital`     | Estratégia de movimento orbital             |
| `EstrategiaMira`       | Interface das estratégias de mira           |
| `MiraRadarTravado`     | Estratégia de radar, mira e disparo         |

---

# 🧪 Testes experimentais

Foram realizados testes de combate contra diferentes robôs para avaliar o comportamento do RoboGp9.

## RoboGp9 vs Crazy

Foram realizadas três batalhas.

**Resultado:** RoboGp9 venceu as três.

As batalhas apresentaram movimentação dinâmica, com os dois robôs utilizando estratégias que aproximavam os adversários durante o combate.

---

## RoboGp9 vs Corners

Nos testes contra o `sample.Corners`, foram observadas diferenças de comportamento dependendo da posição inicial dos robôs.

Quando o RoboGp9 inicia distante do canto ocupado pelo adversário, a movimentação orbital consegue ser estabelecida com maior facilidade.

Quando o RoboGp9 nasce próximo ao adversário, os disparos rápidos e a movimentação do `Corners` podem causar danos antes que o RoboGp9 consiga estabelecer sua estratégia orbital.

---

## Battle Royale

Também foi realizado um teste envolvendo três robôs:

```text
RoboGp9
Crazy
Corners
```

Nesse cenário, o comportamento dependeu significativamente das posições iniciais.

Em uma das batalhas, o RoboGp9 iniciou distante dos demais, enquanto `Crazy` e `Corners` começaram próximos e entraram em combate entre si. Isso permitiu ao RoboGp9 realizar disparos à distância enquanto os outros dois robôs estavam concentrados no confronto.

---

## RoboGp9 vs lp2.alisson

Esse teste teve como objetivo verificar o comportamento solicitado na primeira etapa do trabalho.

O RoboGp9:

1. Reconhece a arena;
2. Localiza o alvo;
3. Identifica a parede mais próxima;
4. Realiza o deslocamento necessário;
5. Executa o patrulhamento;
6. Dirige-se ao centro;
7. Localiza o adversário;
8. Realiza os disparos.

Após chegar ao centro, o robô permanece nessa região enquanto utiliza o radar para procurar o adversário e realizar os disparos.

---

# 📊 Requisitos implementados

| Requisito | Descrição                         | Status |
| --------- | --------------------------------- | :----: |
| RF01      | Inicialização                     |    ✅   |
| RF02      | Utilização de `AdvancedRobot`     |    ✅   |
| RF03      | Reconhecimento do `lp2.alisson`   |    ✅   |
| RF04      | Navegação até a parede            |    ✅   |
| RF05      | Posicionamento seguro             |    ✅   |
| RF06      | Patrulhamento da arena            |    ✅   |
| RF07      | Localização do alvo               |    ✅   |
| RF08      | Ataque ao alvo                    |    ✅   |
| RF09      | Participação em torneios/batalhas |    ✅   |
| RF10      | Máquina de Estados                |    ✅   |
| RF11      | Estratégias de combate            |    ✅   |
| RF12      | Utilização do GitHub              |    ✅   |

### Requisitos não funcionais

* Organização do código;
* Orientação a objetos;
* Desempenho;
* Rastreabilidade;
* Reprodutibilidade;
* Compatibilidade com Java 25 e a versão do Robocode utilizada no laboratório.

---

# ▶️ Como executar

## Pré-requisitos

Para executar o projeto, é necessário ter instalado:

* **Java 25**
* **Robocode**

## 1. Clone o repositório

```bash
git clone https://github.com/luiz9087/RoboGp9.git
```

## 2. Entre no diretório

```bash
cd RoboGp9
```

## 3. Abra o projeto no ambiente utilizado para desenvolvimento

Importe ou copie os arquivos do robô para a estrutura de robôs do Robocode.

## 4. Compile o projeto

Certifique-se de que o projeto esteja configurado para utilizar **Java 25**.

## 5. Execute no Robocode

Abra o Robocode e adicione o `RoboGp9` à batalha.

Em seguida, selecione o robô e inicie a batalha.

---

# 📁 Estrutura conceitual

O funcionamento geral do RoboGp9 pode ser resumido pelo seguinte fluxo:

```text
                    INÍCIO
                       │
                       ▼
              ┌─────────────────┐
              │ Reconhecimento  │
              └────────┬────────┘
                       │
                Alisson detectado?
                    │       │
                   NÃO     SIM
                    │       │
                    │       ▼
                    │  ┌─────────────┐
                    │  │    PAREDE   │
                    │  └──────┬──────┘
                    │         │
                    │         ▼
                    │  ┌─────────────┐
                    │  │  PATRULHA   │
                    │  └──────┬──────┘
                    │         │
                    │         ▼
                    │  ┌─────────────┐
                    │  │    ATAQUE   │
                    │  └─────────────┘
                    │
                    └───► Continua
                         reconhecimento
```

---

# 🧩 Conceitos de POO utilizados

O projeto utiliza diversos conceitos de Programação Orientada a Objetos.

### Herança

A classe principal do robô herda de:

```java
AdvancedRobot
```

permitindo utilizar os recursos disponibilizados pelo Robocode.

### Polimorfismo

O polimorfismo é utilizado principalmente nas estratégias e na máquina de estados.

Por exemplo, diferentes estados podem implementar a mesma interface:

```java
Estado
```

enquanto diferentes estratégias podem implementar:

```java
EstrategiaMovimento
EstrategiaMira
```

Isso permite alterar o comportamento do robô sem modificar diretamente sua estrutura principal.

### Encapsulamento

Informações como distância, bearing e ângulo são armazenadas em classes específicas e acessadas por métodos getters.

### Separação de responsabilidades

As funcionalidades foram divididas entre diferentes classes, evitando concentrar toda a lógica na classe principal.

---

# 📚 Documentação

O desenvolvimento do projeto foi acompanhado por um relatório técnico contendo:

* Introdução;
* Objetivos;
* Requisitos funcionais e não funcionais;
* Estratégias de implementação;
* Máquina de Estados Finitos;
* Testes experimentais;
* Diagramas de classes;
* Resultados obtidos;
* Conclusão;
* Referências.

---

# 🔗 Repositório

GitHub:

**https://github.com/luiz9087/RoboGp9**

---

# 📖 Referências

* PROF. JOSÉ RENATO SOUSA. *Tutorial Robocode*. YouTube, 18 nov. 2020.
* ALVES, Brenda. *Robocode — Manual de Instruções*.
* *Head-On Targeting — The Book of Robocode*.
* *Robocode/FAQ — RoboWiki*.
* *Polymorphic Enemy Cache*.
* *GoTo — RoboWiki*.

---

## 📄 Licença

Projeto desenvolvido para fins **acadêmicos**, como parte do Trabalho Prático 3 da disciplina de Lógica de Programação do CEFET-MG — Unidade Contagem.

© 2026 — Arthur Taveira de Morais, Luiz Gustavo Guedes Barbosa e Pedro Jorge.
