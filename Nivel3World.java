import greenfoot.*;


public class Nivel3World extends MyWorld
{
    private Botao botaoSuperior; // Botão superior para controlar lasers/mecanismos
    private Botao botaoComputador; // Botão associado à zona dos computadores
    private Botao botaoRobo; // Botão para desativar os robôs terrestres
    private Botao botaoRoboSala; // Botão na sala para desativar robôs
    private RoboTerrestre robo; // Referência a um robô terrestre específico
    private Laser laserEsquerdo; // Barreira laser do lado esquerdo
    private Laser laserDireito; // Barreira laser do lado direito
    private Computador computadorEsquerdo; // Computador interativo esquerdo
    private Computador computadorDireito; // Computador interativo direito
    private long inicioDesativacao; // Regista o momento em que começou a desativação do ataque
    private int duracaoDesativacao; // Duração necessária para concluir a desativação (em milissegundos)

<<<<<<< HEAD
    // Permite criar o nível 3 isoladamente, sem pontos nem pens de entrada.
    public Nivel3World()
=======
    public Nivel3World() // construtor padrão do Nível 3
>>>>>>> 91e474279f3a60ed9d0e41a78e24ae72f5b4ebc4
    {
        this(0, 0); // encaminha para o construtor com parâmetros, assumindo 0 pontos e 0 pens iniciais
    }

<<<<<<< HEAD
    // Recebe os dados anteriores e prepara os mecanismos da missão final.
    public Nivel3World(int pontosIniciais, int pensDeEntrada)
=======
    public Nivel3World(int pontosIniciais, int pensDeEntrada) // // Construtor principal do Nível 3
>>>>>>> 91e474279f3a60ed9d0e41a78e24ae72f5b4ebc4
    {
        super(3, pontosIniciais, pensDeEntrada); // chama o construtor da classe mae , nivel 3, pontos e pens recebidos

        botaoSuperior = new Botao(); // inicializa o botão superior
        botaoComputador = new Botao(); // inicializa o botão do computador
        botaoRobo = new Botao(); // inicializa o botão dos robôs
        botaoRoboSala = new Botao(); // inicializa o botão dos robôs na sala
        robo = new RoboTerrestre(640, 820); // inicializa um robô terrestre principal com limites de movimento
        laserEsquerdo = new Laser(259, 45); // cria o laser esquerdo com tamanho e espessura definidos
        laserDireito = new Laser(215, 45); // cria o laser direito com tamanho e espessura definidos
        computadorEsquerdo = new Computador(714); // cria o computador esquerdo
        computadorDireito = new Computador(714); // cria o computador direito
        inicioDesativacao = -1; // inicializa a contagem de desativação como inativa (-1)
        duracaoDesativacao = 3000; // três segundos nos dois computadores 

        setActOrder(Agente.class, Botao.class, Elevador.class, RoboTerrestre.class, Laser.class); // define a ordem de desenho visual dos objetos no ecrã
        prepararMundo(); // chama o método para construir e posicionar os elementos do mapa
    }

    // Distribui os pisos, o elevador, os botões, os robôs, os lasers e os computadores.
    private void prepararMundo()
    {
        GreenfootImage fundo = new GreenfootImage("background_nivel3.png");
        fundo.scale(getWidth(), getHeight());
        setBackground(fundo);

        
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

        // desativa o laser esquerdo a partir da plataforma intermédia direita.
        addObject(botaoSuperior, 900, 494);
        addObject(botaoComputador, 400, 709);
        
        // qualquer um destes botões mantém os quatro robôs desligados.
        addObject(botaoRobo, 900, 251);     // Plataforma superior direita.
        addObject(botaoRoboSala, 150, 709); // Sala do computador esquerdo.
        addObject(robo, 720, 714 - robo.getImage().getHeight() / 2);

        // um robô em cada plataforma
        adicionarRobo(45, 430, 300, 455);    // Plataforma intermédia esquerda.
        adicionarRobo(850, 1160, 1000, 499); // Plataforma intermédia direita.
        adicionarRobo(860, 1160, 1000, 256); // Plataforma superior direita.
        addObject(computadorEsquerdo, 340, 625);
        addObject(computadorDireito, 995, 625);
        
        // barreiras junto às entradas das zonas dos computadores.
        addObject(laserEsquerdo, 575, 584);
        addObject(laserDireito, 885, 606);

    }

    // Cria uma plataforma com o topo na altura indicada.
    private void adicionarPlataforma(int largura, int centroX, int topo)
    {
        addObject(new Plataforma(largura, 16), centroX, topo + 8); // adicionar a plataforma nas respetivas coordenadas
    }

<<<<<<< HEAD
    // Coloca um robô sobre a plataforma e define os seus limites de patrulha.
    private void adicionarRobo(int limiteEsquerdo, int limiteDireito,
                              int x, int topoPlataforma)
=======
    private void adicionarRobo(int limiteEsquerdo, int limiteDireito,int x, int topoPlataforma)
>>>>>>> 91e474279f3a60ed9d0e41a78e24ae72f5b4ebc4
    {
        RoboTerrestre novoRobo = new RoboTerrestre(limiteEsquerdo, limiteDireito); // cria o novo robô com patrulha definida
        addObject(novoRobo, x, topoPlataforma - novoRobo.getImage().getHeight() / 2); // adiciona o robo posicionado em cima da plataforma
    }

    // Atualiza os mecanismos e verifica se os agentes já desativaram o ataque.
    @Override
    public void act()
    {
        super.act(); // executa a lógica hud, pontuacao etc
        atualizarLasers(); // verifica e atualiza o estado das barreiras laser
        atualizarRobo(); // verifica e atualiza o estado dos robôs terrestres
        atualizarComputadores(); // atualiza a disponibilidade dos computadores
        verificarDesativacao(); // monitoriza o progresso da desativação do ataque nos computadores
    }

    // Desliga primeiro o laser esquerdo e só depois permite desligar o direito.
    private void atualizarLasers()
    {
        // Os lasers ficam desligados mesmo depois de largar os botões.
        if (botaoSuperior.estaPressionado())
        {
            laserEsquerdo.desativar();
        }

        if (!laserEsquerdo.estaAtivo() && botaoComputador.estaPressionado()) // desativa o laser direito se o esquerdo já estiver inativo e o botão do computador for premido
        {
            laserDireito.desativar();
        }
    }

    // Liberta cada computador quando o seu laser está desligado e existem duas pens.
    private void atualizarComputadores()
    {
        computadorEsquerdo.definirDisponivel(
            !laserEsquerdo.estaAtivo() && temTodasAsPens() // o computador esquerdo fica disponível se o laser esquerdo estiver desligado e tiver as pens
        );
        computadorDireito.definirDisponivel(
            !laserDireito.estaAtivo() && temTodasAsPens() // o computador direito fica disponível se o laser direito estiver desligado e tiver as pens
        );
    }

    // Liga ou desliga os quatro robôs conforme os dois botões de pressão.
    private void atualizarRobo()
    {
<<<<<<< HEAD
        // Basta um dos botões estar pressionado para manter todos os robôs desligados.
        boolean desativar = botaoRobo.estaPressionado()
                        || botaoRoboSala.estaPressionado();
=======
        // A distração mantém-se durante a passagem de um botão para o outro.
        boolean desativar = botaoRobo.estaPressionado()|| botaoRoboSala.estaPressionado(); // verifica se algum dos botões de distração de robôs está ativo
>>>>>>> 91e474279f3a60ed9d0e41a78e24ae72f5b4ebc4

        for (RoboTerrestre roboAtual : getObjects(RoboTerrestre.class))
        {
            roboAtual.definirAtivo(!desativar); // ativa ou desativa o movimento de cada robô consoante o botão
        }
    }

    // Exige os dois computadores em uso durante três segundos contínuos.
    private void verificarDesativacao()
    {
        if (!temTodasAsPens())
        {
            inicioDesativacao = -1; // reseta o tempo de desativação se faltarem pens
            showText("São necessárias as duas pens recolhidas no nível 2.",600, 65); // mostra aviso de pens em falta
            return;
        }

        if (computadorEsquerdo.estaEmUso() && computadorDireito.estaEmUso())
        {
            long agora = System.currentTimeMillis(); // obtém o tempo atual do sistema em milissegundos

            if (inicioDesativacao < 0)
            {
                inicioDesativacao = agora; // regista o início da contagem se ainda não tiver começado
            }

            long tempoDecorrido = agora - inicioDesativacao; // calcula o tempo que já passou desde o início
            int percentagem = (int) Math.min(100, tempoDecorrido * 100 / duracaoDesativacao); // // Calcula a percentagem de conclusão da tarefa
            
            showText("A desativar o ataque: " + percentagem + "%", 600, 65);

            if (tempoDecorrido >= duracaoDesativacao)
            {
                concluirNivel();
            }
        }
        else
        {
            inicioDesativacao = -1;
            showText("Cada agente num PC: manter E (ZIG) e L (ZAG) durante 3 segundos.",600, 65);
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

