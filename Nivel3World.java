import greenfoot.*;

/**
 * Coordena os lasers, os robôs e a utilização dos computadores do terceiro nível.
 * Revisão com apoio de Codex (IA); conversa a incluir no anexo do relatório.
 */
public class Nivel3World extends MyWorld
{
    private Botao botaoSuperior;
    private Botao botaoComputador;
    private Botao botaoRobo;
    private Botao botaoRoboSala;
    private RoboTerrestre robo;
    private Laser laserEsquerdo;
    private Laser laserDireito;
    private Computador computadorEsquerdo;
    private Computador computadorDireito;
    private long inicioDesativacao;
    private int duracaoDesativacao;

    // Permite criar o nível 3 isoladamente, sem pontos nem pens de entrada.
    public Nivel3World()
    {
        this(0, 0);
    }

    // Recebe os dados anteriores e prepara os mecanismos da missão final.
    public Nivel3World(int pontosIniciais, int pensDeEntrada)
    {
        super(3, pontosIniciais, pensDeEntrada);

        botaoSuperior = new Botao();
        botaoComputador = new Botao();
        botaoRobo = new Botao();
        botaoRoboSala = new Botao();
        robo = new RoboTerrestre(640, 820);
        // Comprimento e espessura: os lasers ficam na vertical entre os pisos.
        laserEsquerdo = new Laser(259, 45);
        laserDireito = new Laser(215, 45);
        computadorEsquerdo = new Computador(714);
        computadorDireito = new Computador(714);
        inicioDesativacao = -1;
        duracaoDesativacao = 3000; // Três segundos nos dois computadores.

        setActOrder(Agente.class, Botao.class, Elevador.class,
                    RoboTerrestre.class, Laser.class);
        prepararMundo();
    }

    // Distribui os pisos, o elevador, os botões, os robôs, os lasers e os computadores.
    private void prepararMundo()
    {
        GreenfootImage fundo = new GreenfootImage("background_nivel3.png");
        fundo.scale(getWidth(), getHeight());
        setBackground(fundo);

        // Largura, centro X e topo Y de cada plataforma.
        adicionarPlataforma(288, 144, 217);
        adicionarPlataforma(594, 297, 455);
        adicionarPlataforma(378, 1011, 256);
        adicionarPlataforma(392, 1004, 499);
        adicionarPlataforma(1200, 600, 714);

        // Liga os pisos da direita: topo em Y=256 até Y=499.
        Elevador elevador = new Elevador(110, 256, 499);
        addObject(elevador, 745, 499 + elevador.getImage().getHeight() / 2);

        // Mantêm-se apenas as escadas entre os dois pisos superiores.
        addObject(new Escada(20, 124), 232, 279);
        addObject(new Escada(20, 128), 1102, 320);

        colocarAgentes(100, 167, 180, 167);

        // Desativa o laser esquerdo a partir da plataforma intermédia direita.
        addObject(botaoSuperior, 900, 494);
        addObject(botaoComputador, 400, 709);
        // Qualquer um destes botões mantém os quatro robôs desligados.
        addObject(botaoRobo, 900, 251);     // Plataforma superior direita.
        addObject(botaoRoboSala, 150, 709); // Sala do computador esquerdo.
        addObject(robo, 720, 714 - robo.getImage().getHeight() / 2);

        // Mais um robô em cada plataforma, mantendo livre a zona de partida.
        adicionarRobo(45, 430, 300, 455);    // Plataforma intermédia esquerda.
        adicionarRobo(850, 1160, 1000, 499); // Plataforma intermédia direita.
        adicionarRobo(860, 1160, 1000, 256); // Plataforma superior direita.
        addObject(computadorEsquerdo, 340, 625);
        addObject(computadorDireito, 995, 625);
        // Barreiras junto às entradas das zonas dos computadores.
        addObject(laserEsquerdo, 575, 584);
        addObject(laserDireito, 885, 606);

    }

    // Cria uma plataforma com o topo na altura indicada.
    private void adicionarPlataforma(int largura, int centroX, int topo)
    {
        addObject(new Plataforma(largura, 16), centroX, topo + 8);
    }

    // Coloca um robô sobre a plataforma e define os seus limites de patrulha.
    private void adicionarRobo(int limiteEsquerdo, int limiteDireito,
                              int x, int topoPlataforma)
    {
        RoboTerrestre novoRobo = new RoboTerrestre(limiteEsquerdo, limiteDireito);
        addObject(novoRobo, x, topoPlataforma - novoRobo.getImage().getHeight() / 2);
    }

    // Atualiza os mecanismos e verifica se os agentes já desativaram o ataque.
    @Override
    public void act()
    {
        super.act();
        atualizarLasers();
        atualizarRobo();
        atualizarComputadores();
        verificarDesativacao();
    }

    // Desliga primeiro o laser esquerdo e só depois permite desligar o direito.
    private void atualizarLasers()
    {
        // Os lasers ficam desligados mesmo depois de largar os botões.
        if (botaoSuperior.estaPressionado())
        {
            laserEsquerdo.desativar();
        }

        if (!laserEsquerdo.estaAtivo() && botaoComputador.estaPressionado())
        {
            laserDireito.desativar();
        }
    }

    // Liberta cada computador quando o seu laser está desligado e existem duas pens.
    private void atualizarComputadores()
    {
        computadorEsquerdo.definirDisponivel(
            !laserEsquerdo.estaAtivo() && temTodasAsPens()
        );
        computadorDireito.definirDisponivel(
            !laserDireito.estaAtivo() && temTodasAsPens()
        );
    }

    // Liga ou desliga os quatro robôs conforme os dois botões de pressão.
    private void atualizarRobo()
    {
        // Basta um dos botões estar pressionado para manter todos os robôs desligados.
        boolean desativar = botaoRobo.estaPressionado()
                        || botaoRoboSala.estaPressionado();

        for (RoboTerrestre roboAtual : getObjects(RoboTerrestre.class))
        {
            roboAtual.definirAtivo(!desativar);
        }
    }

    // Exige os dois computadores em uso durante três segundos contínuos.
    private void verificarDesativacao()
    {
        if (!temTodasAsPens())
        {
            inicioDesativacao = -1;
            showText("São necessárias as duas pens recolhidas no nível 2.",
                     600, 65);
            return;
        }

        if (computadorEsquerdo.estaEmUso() && computadorDireito.estaEmUso())
        {
            long agora = System.currentTimeMillis();

            if (inicioDesativacao < 0)
            {
                inicioDesativacao = agora;
            }

            long tempoDecorrido = agora - inicioDesativacao;
            int percentagem = (int) Math.min(
                100, tempoDecorrido * 100 / duracaoDesativacao
            );
            showText("A desativar o ataque: " + percentagem + "%", 600, 65);

            if (tempoDecorrido >= duracaoDesativacao)
            {
                concluirNivel();
            }
        }
        else
        {
            inicioDesativacao = -1;
            showText("Cada agente num PC: manter E (ZIG) e L (ZAG) durante 3 segundos.",
                     600, 65);
        }
    }

    // Pausa os sons e reinicia a contagem dos computadores.
    @Override
    public void stopped()
    {
        super.stopped();
        inicioDesativacao = -1; // A pausa não conta como tempo de utilização.
    }
}

