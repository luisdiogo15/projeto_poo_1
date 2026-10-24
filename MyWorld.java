import greenfoot.*;


public class MyWorld extends World
{
    private ZIG zig; // Variável para o jogador ZIG
    private ZAG zag; // Variável para o jogador ZAG
    private int nivelAtual; // Guarda o número do nível em que estamos
    private int pontuacao; // Guarda a pontuação atual do jogador
    private int pontuacaoInicial; // Guarda a pontuação com que o nível começou
    private int pistasRecolhidas; // Conta as pistas recolhidas
    private int totalPistas; // Número total de pistas exigidas no nível
    private int pensRecolhidas; // Contador de pens recolhidas
    private int totalPens; // Número total de pens existentes
    private int pensIniciais; // Guarda as pens iniciais à entrada do nível

<<<<<<< HEAD
    // Inicializa os dados comuns, usando duas pistas como objetivo por defeito.
    public MyWorld(int nivel, int pontosIniciais, int pensDeEntrada)
=======
    public MyWorld(int nivel, int pontosIniciais, int pensDeEntrada) // Construtor secundário que define 2 pistas por defeito
>>>>>>> 91e474279f3a60ed9d0e41a78e24ae72f5b4ebc4
    {
        this(nivel, pontosIniciais, pensDeEntrada, 2); // Encaminha para o construtor principal com 2 pistas
    }

    // Cada nível pode indicar quantas pistas exige.
    public MyWorld(int nivel, int pontosIniciais, int pensDeEntrada, int numeroPistas)
    {
        super(1200, 800, 1); // criar o mundo

        nivelAtual = nivel; // Atribui o nível recebido
        pontuacao = pontosIniciais; // Atribui a pontuação inicial
        pontuacaoInicial = pontosIniciais; // Guarda a pontuação inicial de referência
        pistasRecolhidas = 0; // Inicializa as pistas recolhidas a zero
        totalPistas = numeroPistas; // Define o total de pistas necessárias
        pensRecolhidas = pensDeEntrada; // Atribui as pens recolhidas à entrada
        pensIniciais = pensDeEntrada; // Guarda as pens iniciais de referência
        totalPens = 2; // Define o total de pens como 2
        zig = new ZIG(); // Instancia o jogador ZIG
        zag = new ZAG(); // Instancia o jogador ZAG

        setActOrder(Agente.class, Botao.class, PlataformaMovel.class);
    }

    // Mantém a música de fundo e atualiza as vidas e a pontuação no ecrã.
    @Override
    public void act()
    {
        MusicaFundo.getInstancia().tocar(); // garantir que a musica de fundo toca durante o jogo
        atualizarHUD(); // atualizando a hud 
    }

<<<<<<< HEAD
    // Mostra as vidas de cada agente e a pontuação partilhada.
    private void atualizarHUD()
=======
    private void atualizarHUD() // mostrar vidas e pontuacao
>>>>>>> 91e474279f3a60ed9d0e41a78e24ae72f5b4ebc4
    {
        showText("Vidas ZIG: " + zig.getVidas(), 150, 30); 
        showText("Vidas ZAG: " + zag.getVidas(), 1050, 30);
        showText("Pontuação: " + pontuacao, 600, 30);
    }

    // Posiciona os dois jogadores no início do nível.
    public void colocarAgentes(int xZig, int yZig, int xZag, int yZag)
    {
        addObject(zig, xZig, yZig);
        addObject(zag, xZag, yZag);
    }

    // Exige que ambos os agentes estejam junto ao ponto indicado.
    public boolean agentesNaSaida(int x, int y)
    {
        return estaNaSaida(zig, x, y) && estaNaSaida(zag, x, y);
    }

    // Verifica se um agente está suficientemente perto do ponto de saída.
    private boolean estaNaSaida(Agente agente, int x, int y)
    {
        return Math.abs(agente.getX() - x) <= 60 // verifica se estao proximos ao ponto x e y com margens de 60 e 5 respectivamente
            && Math.abs(agente.getY() - y) <= 5;
    }

    // Passa ao ecrã de conclusão, guardando a pontuação e as pens.
    public void concluirNivel()
    {
        pararSomPorta();
        Greenfoot.setWorld(new WinWorld(nivelAtual, pontuacao, pensRecolhidas));
    }

    // Conta uma pista e atribui os pontos habituais, até ao limite do nível.
    public void recolherPista()
    {
        if (pistasRecolhidas < totalPistas) // verifica se ainda faltam pistas para apanhar
        {
            pistasRecolhidas++; // incrementa o contador de pistas
            aumentarPontuacao(); // aumenta a pontuacao do jogador
        }
    }

    // Confirma se foi atingido o número de pistas exigido pelo nível.
    public boolean temTodasAsPistas()
    {
        return pistasRecolhidas >= totalPistas;
    }

    // Conta uma pen e atribui pontos, sem ultrapassar o total exigido.
    public void recolherPen()
    {
        if (pensRecolhidas < totalPens) // verifica se ainda falta apanhar pens
        {
            pensRecolhidas++; // contador de pens
            aumentarPontuacao(); // aumenta a pontuacao
        }
    }

    // Confirma se as duas pens necessárias já foram recolhidas.
    public boolean temTodasAsPens()
    {
        return pensRecolhidas >= totalPens;
    }

    // Overloading: a versão sem parâmetros acrescenta os 100 pontos habituais.
    public void aumentarPontuacao()
    {
        aumentarPontuacao(100); // chama a versao e aumenta 100 pontos por defeito
    }

    // a versão com parâmetros permite indicar a quantidade de pontos
    public void aumentarPontuacao(int pontos)
    {
        pontuacao += pontos; // soma a quantidade de pontos especificada à pontuação total
    }

    // Por defeito, não há distração; o nível 1 redefine este método.
    public boolean existeDistracao()
    {
        return false;
    }

    // Por defeito, o drone mantém a velocidade; cada nível pode alterar esta resposta.
    public boolean deveAbrandarDrone()
    {
        return false;
    }

    // Por defeito, a plataforma não é chamada; cada nível pode alterar esta resposta.
    public boolean chamarPlataforma()
    {
        return false;
    }

    // Permite aos níveis com som de distração definir como o interromper.
    public void pararSomPorta()
    {
        // Os níveis sem som de distração não precisam de executar uma ação.
    }

    // Pausa a música e interrompe o som de distração.
    @Override
    public void stopped()
    {
        MusicaFundo.getInstancia().pausar();
        pararSomPorta();
    }

    public int getPistasRecolhidas()
    {
        return pistasRecolhidas;
    }

    public int getTotalPistas()
    {
        return totalPistas;
    }

    public int getPensRecolhidas()
    {
        return pensRecolhidas;
    }

    public int getTotalPens()
    {
        return totalPens;
    }

    public int getPontuacao()
    {
        return pontuacao;
    }

    public int getNivelAtual()
    {
        return nivelAtual;
    }

    public int getPontuacaoInicial()
    {
        return pontuacaoInicial;
    }

    public int getPensIniciais()
    {
        return pensIniciais;
    }

    // Apresenta o número do nível e a sua pontuação atual.
    @Override
    public String toString()
    {
        return "Nível " + nivelAtual + ": " + pontuacao + " pontos";
    }
}
