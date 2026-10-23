<table align="center">
  <tr>
    <td align="center" width="170">
      <img src="images/zig.png" alt="Agente ZIG" width="135">
      <br><strong>ZIG</strong>
    </td>
    <td align="center" width="500">
      <h1>🕵️ Agentes ZIG &amp; ZAG</h1>
      <p><strong>Dois agentes. Três níveis. Uma missão.</strong></p>
      <p>Explorar, cooperar e impedir o ataque a Zanarkin.</p>
      <p>🎮 Co-op local &nbsp; · &nbsp; ☕ Java &nbsp; · &nbsp; 🟢 Greenfoot</p>
    </td>
    <td align="center" width="170">
      <img src="images/zag.png" alt="Agente ZAG" width="135">
      <br><strong>ZAG</strong>
    </td>
  </tr>
</table>

<p align="center">
  <a href="#missao">Missão</a> ·
  <a href="#niveis">Níveis</a> ·
  <a href="#controlos">Controlos</a> ·
  <a href="#inimigos">Inimigos</a> ·
  <a href="#executar">Como jogar</a> ·
  <a href="#poo">POO</a>
</p>

<p align="center">
  <img src="images/menuimage.png" alt="Cenário do menu de Agentes ZIG e ZAG" width="900">
</p>

<a id="missao"></a>

## 🎯 A missão

**Agentes ZIG & ZAG** é um jogo de plataformas cooperativo local, desenvolvido em **Java**, na plataforma **Greenfoot**, no âmbito da unidade curricular de **Programação Orientada por Objetos (POO)**.

Dois jogadores partilham o mesmo teclado e assumem o controlo dos agentes secretos **ZIG** e **ZAG**. Para impedir um ataque ao país de **Zanarkin**, precisam de recolher pistas, recuperar pens de acesso e chegar aos computadores que permitem desativar a ameaça.

A cooperação faz parte do percurso: enquanto um agente mantém um botão pressionado, o outro pode atravessar uma zona perigosa, aproveitar uma distração ou utilizar uma plataforma. Nos dois primeiros níveis, **ambos têm de chegar à saída**; no último, precisam de atuar **em simultâneo nos dois computadores**.

<a id="niveis"></a>

## 🗺️ Três níveis, três objetivos

<table>
  <tr>
    <th align="center" width="33%">01 · Recolher as pistas</th>
    <th align="center" width="33%">02 · Recuperar as pens</th>
    <th align="center" width="33%">03 · Desativar o ataque</th>
  </tr>
  <tr>
    <td><img src="images/fundo.png" alt="Cenário exterior do nível 1" width="300"></td>
    <td><img src="images/fundo_nivel2.png" alt="Instalação com vários pisos do nível 2" width="300"></td>
    <td><img src="images/background_nivel3.png" alt="Sala dos computadores do nível 3" width="300"></td>
  </tr>
  <tr>
    <td valign="top">🕵️ Recolher <strong>duas pistas</strong>, ultrapassar os seguranças e o drone, e regressar com os dois agentes à porta superior esquerda.</td>
    <td valign="top">💾 Recolher <strong>uma pista e duas pens</strong>, atravessar os vários pisos e levar os dois agentes até à porta central inferior.</td>
    <td valign="top">💻 Desligar os lasers, coordenar a passagem pelos robôs e utilizar os <strong>dois computadores durante três segundos em simultâneo</strong>.</td>
  </tr>
</table>

### Nível 1 — Distração e passagem

Os agentes exploram um cenário exterior com plataformas, escadas, dois seguranças e um drone aéreo. Os botões permitem chamar a plataforma móvel horizontal, ativar um som de bater à porta para atrair os seguranças e reduzir a velocidade do drone.

**Para avançar:** recolher as duas pistas e reunir ZIG e ZAG junto da saída superior esquerda.

### Nível 2 — Descida pela instalação

O percurso começa na plataforma central superior. Uma plataforma de apoio fixa permite alcançar a pista do canto superior esquerdo. Mais abaixo, os agentes encontram duas pens, guardas em patrulha e um elevador central que sobe e desce automaticamente entre o piso intermédio e o chão da saída.

**Para avançar:** recolher a pista e as duas pens, e reunir os agentes junto da porta central inferior. As pens ficam disponíveis para o nível seguinte.

### Nível 3 — Operação nos computadores

O último nível reúne **dois lasers, quatro robôs terrestres, dois computadores e um elevador automático**. Os lasers são desligados por botões, numa sequência: primeiro o esquerdo e depois o direito. Depois de desligados, permanecem assim.

Dois outros botões permitem imobilizar todos os robôs enquanto pelo menos um deles estiver pressionado. Quando ambos são libertados, os robôs retomam a patrulha. É preciso coordenar a passagem entre os pisos e as salas dos computadores.

**Para concluir o jogo:** ter as duas pens, libertar o acesso aos computadores e colocar um agente em cada um. ZIG mantém **E** e ZAG mantém **L** durante **três segundos contínuos, ao mesmo tempo**. Se a utilização for interrompida, a contagem recomeça.

<a id="controlos"></a>

## 🎮 Controlos

| Ação | 🕵️ ZIG | 🕵️ ZAG |
| --- | :---: | :---: |
| Mover para a esquerda | **A** | **←** |
| Mover para a direita | **D** | **→** |
| Saltar fora de uma escada | **W** | **↑** |
| Subir uma escada | **W** | **↑** |
| Descer uma escada | **S** | **↓** |
| Utilizar um computador no nível 3 | Manter **E** | Manter **L** |

| Comando geral | Ação |
| --- | --- |
| **ENTER**, no menu | Iniciar o nível 1 |
| **ENTER**, após concluir um nível | Avançar para o seguinte; depois do nível 3, voltar ao menu |
| **R**, no ecrã de derrota | Reiniciar o nível em que os agentes perderam |
| **Run / Pause**, no Greenfoot | Executar ou pausar o jogo |

Os botões do cenário são ativados ao colocar um agente em cima deles. **Não é necessária uma tecla de interação para os pressionar.**

<a id="inimigos"></a>

## 🚨 Inimigos e obstáculos

<table>
  <tr>
    <th align="center">👮 Seguranças</th>
    <th align="center">🛸 Drone aéreo</th>
    <th align="center">🤖 Robôs terrestres</th>
  </tr>
  <tr>
    <td align="center"><img src="images/seguranca_lado.png" alt="Segurança em pose de marcha" width="150"></td>
    <td align="center"><img src="images/drone.png" alt="Drone aéreo" width="190"></td>
    <td align="center"><img src="images/robo_terrestre.png" alt="Robô terrestre ativo" width="190"></td>
  </tr>
  <tr>
    <td valign="top">Patrulham zonas delimitadas nos níveis 1 e 2. No primeiro nível, podem ser atraídos pelo som de bater à porta.</td>
    <td valign="top">Patrulha a zona da pista superior no nível 1. Um botão permite reduzir a sua velocidade.</td>
    <td valign="top">Quatro robôs patrulham os pisos do nível 3. Os botões próprios deixam-nos parados e inofensivos enquanto estiverem pressionados.</td>
  </tr>
</table>

<p align="center">
  <img src="images/drone_desativado.png" alt="Aspeto do robô terrestre desativado" width="190">
  <br><em>Os robôs mudam de imagem quando são desativados e mantêm a direção para a qual estavam voltados.</em>
</p>

Os **lasers verticais** do nível 3 bloqueiam os acessos às zonas dos computadores e causam dano quando os agentes tocam no feixe. É necessário desligá-los através dos respetivos botões.

## ⚙️ Mecânicas implementadas

- **Dois jogadores no mesmo teclado**, com controlos independentes.
- **Movimento, salto, gravidade e escadas**, com aterragem nas plataformas.
- **Plataformas fixas, plataforma móvel horizontal e elevadores verticais automáticos**, capazes de transportar os agentes.
- **Mudança de pose e direção:** agentes e seguranças usam imagens laterais ao andar e uma imagem frontal quando param; os robôs viram-se conforme o movimento.
- **Botões com mudança de cor**, associados a plataformas, distrações, velocidade do drone, lasers e desativação dos robôs.
- **Recolha de pistas e pens por contacto com a parte visível do agente**, ignorando as margens transparentes da imagem.
- **Vidas individuais, pontuação conjunta e contadores de objetivos** apresentados no ecrã.
- **Menu, ecrã de derrota, conclusão de cada nível e final da missão**, com fundos próprios.
- **Música de fundo e efeitos sonoros**, incluindo distração, derrota e vitória final.

## ❤️ Vidas e pontuação

Cada agente começa cada nível com **três vidas**. O contacto com um inimigo ativo ou com um laser ligado pode retirar uma vida. Depois de sofrer dano, o agente pisca e fica protegido contra novos danos durante **um segundo**.

Se **qualquer um dos agentes ficar sem vidas**, surge o ecrã de derrota. A tecla **R** reinicia esse nível com a pontuação e as pens que existiam à entrada, permitindo tentar novamente sem reiniciar toda a missão.

| Recolha | Pontos |
| --- | ---: |
| Cada pista | **+100** |
| Cada pen | **+100** |

A pontuação é partilhada pelos jogadores e acompanha a progressão entre níveis. As três pistas e as duas pens permitem acumular **500 pontos** ao longo da missão.

## 🔊 Música e efeitos

| Ficheiro na pasta `sounds` | Utilização |
| --- | --- |
| `background_sound.mp3` | Música em repetição no menu, nos níveis e na conclusão dos níveis 1 e 2 |
| `baterporta.mp3` | Distração dos seguranças no nível 1 |
| `derrota_som.mp3` | Ecrã de derrota |
| `vitoria_final.mp3` | Conclusão do nível 3 e do jogo |

A música de fundo **para para se ouvir o som de derrota ou de vitória final**. Volta ao reiniciar o nível ou regressar ao menu. Também acompanha a pausa do jogo.

Para ajustar o volume, alterar o valor no construtor de `MusicaFundo.java`:

```java
volume = 10; // 0 = silêncio; 100 = volume máximo.
```

Depois de alterar, compilar e carregar em **Reset**. Este valor afeta apenas a música de fundo.

<a id="executar"></a>

## ▶️ Como executar

1. Ter o **Greenfoot** instalado e obter a pasta completa do projeto.
2. Abrir o ficheiro **`project.greenfoot`** no Greenfoot.
3. Manter as pastas **`images`** e **`sounds`** junto das classes Java.
4. Compilar o projeto. Se o menu não estiver criado, clicar com o botão direito em **`MenuWorld`** e escolher **`new MenuWorld()`**.
5. Carregar em **Run** e, no menu, premir **ENTER**.
6. Jogar com duas pessoas, cada uma com as teclas do seu agente.

## 🗂️ Organização do projeto

```text
projeto_poo_1/
├── project.greenfoot       # Projeto Greenfoot
├── README.md              # Apresentação e instruções
├── *.java                 # Classes do jogo
├── images/                # Cenários, personagens e objetos
└── sounds/                # Música e efeitos sonoros
```

<details>
<summary><strong>🔎 Ver a hierarquia das classes</strong></summary>

```text
World
├── MenuWorld
├── MyWorld
│   ├── Nivel1World
│   ├── Nivel2World
│   └── Nivel3World
├── GameOverWorld
└── WinWorld

Actor
├── Entidade
│   ├── Agente
│   │   ├── ZIG
│   │   └── ZAG
│   ├── Inimigo
│   │   ├── Seguranca
│   │   ├── Drone
│   │   └── RoboTerrestre
│   ├── Botao
│   ├── Computador
│   ├── Laser
│   ├── Pista
│   └── Pen
├── Escada
└── Plataforma
    ├── PlataformaMovel
    └── Elevador

MusicaFundo — classe auxiliar independente
```

`MyWorld` reúne os dados e as operações comuns aos três níveis. Cada `NivelXWorld` define o seu cenário, os seus mecanismos e a condição de conclusão. `MusicaFundo` gere o áudio partilhado; não representa um objeto colocado no cenário.

</details>

<a id="poo"></a>

## 🧩 Programação Orientada por Objetos

| Conceito | Aplicação no projeto |
| --- | --- |
| **Encapsulamento** | Atributos `private`, consultados ou alterados através dos métodos das classes |
| **Construtores** | Inicialização das vidas, velocidades, imagens e restantes dados dos objetos |
| **Herança** | Reutilização de código em `Agente`, `Inimigo`, `Plataforma` e `MyWorld`, com subclasses especializadas |
| **Polimorfismo** | Tratamento dos diferentes inimigos através de `Inimigo`; um robô desativado responde que não pode causar dano |
| **Method overriding** | Redefinição de métodos como `act()`, `stopped()` e `podeCausarDano()` |
| **Method overloading** | Versões de `aumentarPontuacao()` com e sem parâmetro e de `acompanharPlataforma()` para transporte horizontal ou vertical |
| **Separação de responsabilidades** | Classes próprias para jogadores, inimigos, recolhas, mecanismos, níveis, ecrãs e música |

## 🛠️ Tecnologias

**Java** · **Greenfoot** · **Git** · **GitHub**

## 👥 Autores e contexto académico

- **Luís Diogo** — [@luisdiogo15](https://github.com/luisdiogo15)
- **Tomás Pita** — [@tpita10](https://github.com/tpita10)
- **Martim Abreu**

Projeto desenvolvido no âmbito da unidade curricular de **Programação Orientada por Objetos**. Os comentários das classes identificam o apoio de IA utilizado na revisão e adaptação do código.

---

<p align="center">
  <strong>🕵️ ZIG &amp; ZAG — A missão só termina quando os dois trabalham em conjunto.</strong>
  <br><sub>Três níveis implementados · Atualização do README: outubro de 2026</sub>
</p>
