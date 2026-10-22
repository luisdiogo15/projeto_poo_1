import greenfoot.*;

/**
 * Coordena os lasers e a utilização dos dois computadores do terceiro nível.
 * Revisão com apoio de Codex (IA); conversa a incluir no anexo do relatório.
 */
public class Nivel3World extends MyWorld
{
    private Botao botaoSuperior;
    private Botao botaoComputador;
    private Laser laserEsquerdo;
    private Laser laserDireito;
    private Computador computadorEsquerdo;
    private Computador computadorDireito;
    private long inicioDesativacao;
    private int duracaoDesativacao;

    public Nivel3World()
    {
        this(0, 0);
    }

    public Nivel3World(int pontosIniciais, int pensDeEntrada)
    {
        super(3, pontosIniciais, pensDeEntrada);

        botaoSuperior = new Botao();
        botaoComputador = new Botao();
        // Comprimento e espessura: os lasers ficam na vertical entre os pisos.
        laserEsquerdo = new Laser(259, 45);
        laserDireito = new Laser(215, 45);
        computadorEsquerdo = new Computador(714);
        computadorDireito = new Computador(714);
        inicioDesativacao = -1;
        duracaoDesativacao = 3000; // Três segundos nos dois computadores.

        setActOrder(Agente.class, Botao.class, Laser.class);
        prepararMundo();
    }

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

        // Mantêm-se apenas as escadas entre os dois pisos superiores.
        addObject(new Escada(20, 124), 232, 279);
        addObject(new Escada(20, 128), 1102, 320);

        colocarAgentes(100, 167, 180, 167);

        addObject(botaoSuperior, 240, 212);
        addObject(botaoComputador, 400, 709);
        addObject(computadorEsquerdo, 340, 625);
        addObject(computadorDireito, 995, 625);
        // Barreiras junto às entradas das zonas dos computadores.
        addObject(laserEsquerdo, 575, 584);
        addObject(laserDireito, 885, 606);

        showText("Laser esquerdo", 240, 250);
        showText("Laser direito", 400, 760);
    }

    private void adicionarPlataforma(int largura, int centroX, int topo)
    {
        addObject(new Plataforma(largura, 16), centroX, topo + 8);
    }

    @Override
    public void act()
    {
        super.act();
        atualizarLasers();
        atualizarComputadores();
        atualizarMensagens();
        verificarDesativacao();
    }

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

    private void atualizarComputadores()
    {
        computadorEsquerdo.definirDisponivel(
            !laserEsquerdo.estaAtivo() && temTodasAsPens()
        );
        computadorDireito.definirDisponivel(
            !laserDireito.estaAtivo() && temTodasAsPens()
        );
    }

    private void atualizarMensagens()
    {
        String estadoEsquerdo = "desligado";
        String estadoDireito = "desligado";

        if (laserEsquerdo.estaAtivo())
        {
            estadoEsquerdo = "ligado";
        }

        if (laserDireito.estaAtivo())
        {
            estadoDireito = "ligado";
        }

        showText("Lasers: esquerdo " + estadoEsquerdo
                 + " | direito " + estadoDireito, 600, 65);
        showText("Pens de acesso: " + getPensRecolhidas() + "/" + getTotalPens(),
                 600, 100);
        showText("Primeiro o botão superior; depois o botão junto ao PC esquerdo.",
                 600, 135);
    }

    private void verificarDesativacao()
    {
        if (!temTodasAsPens())
        {
            inicioDesativacao = -1;
            showText("São necessárias as duas pens recolhidas no nível 2.",
                     600, 165);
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
            showText("A desativar o ataque: " + percentagem + "%", 600, 165);

            if (tempoDecorrido >= duracaoDesativacao)
            {
                concluirNivel();
            }
        }
        else
        {
            inicioDesativacao = -1;
            showText("Cada agente num PC: manter E (ZIG) e L (ZAG) durante 3 segundos.",
                     600, 165);
        }
    }

    @Override
    public void stopped()
    {
        super.stopped();
        inicioDesativacao = -1; // A pausa não conta como tempo de utilização.
    }
}
