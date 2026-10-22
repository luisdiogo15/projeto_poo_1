import greenfoot.*;

public class MyWorld extends World
{
    private int pontuacao;
    private ZIG zig;
    private ZAG zag;
    private Botao botaoDireito;
    private Botao botaoEsquerdo;
    private Botao botaoGuardas;
    private Botao botaoDrone;
    private GreenfootSound somPorta;
    private int pistasRecolhidas;
    private int totalPistas;
    private int nivelAtual;
    private int pontuacaoInicial;
    private int pensRecolhidas;
    private int totalPens;

    public MyWorld()
    {
        this(1, 0); // O menu continua a iniciar o nível 1.
    }

    public MyWorld(int nivel, int pontosIniciais)
    {
        super(1200, 800, 1);
        if (nivel != 1 && nivel != 2)
        {
            throw new IllegalArgumentException("Estão disponíveis os níveis 1 e 2.");
        }

        nivelAtual = nivel;
        pontuacaoInicial = pontosIniciais;
        pensRecolhidas = 0;
        totalPens = 2;
        // Valores iniciais e objetos usados pelo mundo.
        pontuacao = pontosIniciais;
        pistasRecolhidas = 0;
        totalPistas = 2;
        somPorta = new GreenfootSound("baterporta.mp3");

        zig = new ZIG();
        zag = new ZAG();
        botaoDireito = new Botao();
        botaoEsquerdo = new Botao();
        botaoGuardas = new Botao();
        botaoDrone = new Botao();

        setActOrder(Agente.class, Botao.class, PlataformaMovel.class);
        prepararMundo();
    }

    private void prepararMundo()
    {
        if (nivelAtual == 1)
        {
            prepararNivel1();
        }
        else
        {
            prepararNivel2();
        }
    }

    private void prepararNivel2()
    {
        GreenfootImage fundo = new GreenfootImage("fundo_nivel2.png");
        fundo.scale(getWidth(), getHeight());
        setBackground(fundo);

        // Cada chamada recebe: largura, centro X e altura do topo.
        adicionarPlataforma(310, 600, 149); // Partida central.
        adicionarPlataforma(222, 111, 177);
        adicionarPlataforma(222, 1089, 177);
        adicionarPlataforma(198, 337, 281);
        adicionarPlataforma(198, 863, 281);
        adicionarPlataforma(384, 192, 455); // Piso da pen esquerda.
        adicionarPlataforma(137, 479, 455);
        adicionarPlataforma(137, 722, 455);
        adicionarPlataforma(384, 1008, 455); // Piso da pen direita.
        adicionarPlataforma(1200, 600, 723); // Piso da saída.

        // Permitem recuperar uma pen se o jogador descer antes de a apanhar.
        addObject(new Escada(20, 154), 40, 532);
        addObject(new Escada(20, 154), 1160, 532);

        addObject(zig, 560, 99);
        addObject(zag, 640, 99);

        // Os guardas mantêm-se nos respetivos pisos e zonas de patrulha.
        addObject(new Seguranca(45, 350, 200), 240, 405);
        addObject(new Seguranca(850, 1155, 1000), 960, 405);

        addObject(new Pen(), 130, 438);
        addObject(new Pen(), 1070, 438);
    }

    private void adicionarPlataforma(int largura, int centroX, int topo)
    {
        // A plataforma tem 16 píxeis de altura; o seu centro fica 8 abaixo do topo.
        addObject(new Plataforma(largura, 16), centroX, topo + 8);
    }

    private void prepararNivel1()
    {
        // Fundo do Mundo
        GreenfootImage fundo = new GreenfootImage("fundo.png");
        fundo.scale(1200, 800);
        setBackground(fundo);

        // Chão principal
        addObject(new Plataforma(1200, 20), 600, 630);

        // Varanda superior esquerda
        addObject(new Plataforma(340, 20), 110, 280);

        // Estrutura central esquerda
        addObject(new Plataforma(250, 20), 370, 365);

        // Varanda intermédia da direita
        addObject(new Plataforma(350, 20), 965, 415);

        // Telhado superior da direita
        addObject(new Plataforma(200, 20), 1000, 170);
        
        // Primeira pista: no telhado, perto do drone.
        addObject(new Pista(), 980, 140);

        // Segunda pista: no meio do chão, entre os seguranças.
        addObject(new Pista(), 600, 600);

        // Muro pequeno do meio
        addObject(new Plataforma(120, 20), 770, 490);
        
        // Começa junto à varanda direita.
        addObject(new PlataformaMovel(), 720, 292);

        // Escada da direita: topo alinhado com o telhado.
        addObject(new Escada(30, 130), 1070, 225);

        // Escada da esquerda
        addObject(new Escada(30, 240), 195, 390);





        // Primeiro botão: na plataforma de ZIG.
        addObject(botaoDireito, 900, 400);

        // Segundo botão: na plataforma superior esquerda.
        addObject(botaoEsquerdo, 230, 265);
        
        // Plataforma central esquerda.
        addObject(botaoGuardas, 750, 475);
        
        // Muro pequeno da direita.
        addObject(botaoDrone, 460, 350);
        
        


        addObject(zig, 100, 220);
        addObject(zag, 180, 220);

        // Ficam um de cada lado da mesma porta durante a distração.
        addObject(new Seguranca(35, 565, 1000), 300, 570);
        addObject(new Seguranca(635, 1165, 1080), 900, 570);

        addObject(new Drone(830, 1020), 850, 100);

    }

    private void atualizarSomPorta()
    {
        // Permite jogar enquanto ainda não existe o ficheiro de áudio.
        if (somPorta == null)
        {
            return;
        }

        if (existeDistracao())
        {
            if (!somPorta.isPlaying())
            {
                somPorta.playLoop();
            }
        }
        else
        {
            pararSomPorta();
        }
    }

    public void pararSomPorta()
    {
        if (somPorta != null)
        {
            somPorta.stop();
        }
    }

    public void stopped()
    {
        // Para o áudio quando pausamos o jogo.
        pararSomPorta();
    }
    
    public void recolherPista()
    {
        if (pistasRecolhidas < totalPistas)
        {
            pistasRecolhidas++;
            aumentarPontuacao(100);
        }
    } 

    public boolean temTodasAsPistas()
    {
        return pistasRecolhidas >= totalPistas;
    }

    
    
    public boolean existeDistracao()
    {
        return nivelAtual == 1 && botaoGuardas.estaPressionado();
    }

    public boolean deveAbrandarDrone()
    {   
        return nivelAtual == 1 && botaoDrone.estaPressionado();
    }

    public boolean chamarPlataforma()
    {
        // Os dois botões inferiores ficam destinados à plataforma móvel.
        return nivelAtual == 1 && (botaoEsquerdo.estaPressionado()
                               || botaoDireito.estaPressionado());
    }

public void act()
    {
        atualizarHUD();
        atualizarSomPorta();

        if (nivelAtual == 2)
        {
            showText("Nível 2: recolham as duas pens e desçam à porta central.",
                     600, 65);
        }
        else if (nivelAtual == 1 && temTodasAsPistas())
        {
            // Mensagem que aparece no Nível 1 quando apanham as duas pistas
            showText("Pistas recolhidas! Foge pela porta superior esquerda!", 600, 65);
        }
        else if (existeDistracao())
        {
            showText("Distração ativa", 600, 65);
        }
        else
        {
            showText("", 600, 65);
        }

        verificarVitoria();
    }
       
    
    private boolean estaNaSaida(Agente agente)
    {
        if (nivelAtual == 1)
        {
            return Math.abs(agente.getX() - 110) <= 60
                && Math.abs(agente.getY() - 220) <= 5;
        }

        // Porta central no piso inferior do nível 2.
        return Math.abs(agente.getX() - 600) <= 60
            && Math.abs(agente.getY() - 673) <= 5;
    }

    private void verificarVitoria()
    {
        boolean objetivoCumprido;

        if (nivelAtual == 1)
        {
            objetivoCumprido = temTodasAsPistas();
        }
        else
        {
            objetivoCumprido = temTodasAsPens();
        }

        if (objetivoCumprido && estaNaSaida(zig) && estaNaSaida(zag))
        {
            pararSomPorta();
            Greenfoot.setWorld(new WinWorld(nivelAtual, pontuacao, pensRecolhidas));
        }
    }
    
    
    
    private void atualizarHUD()
    {
        if (zig != null && zag != null)
        {
            showText("Vidas ZIG: " + zig.getVidas(), 150, 30);
            showText("Vidas ZAG: " + zag.getVidas(), 1050, 30);
            showText("Pontuação: " + pontuacao, 600, 30);
        }

        if (nivelAtual == 1)
        {
            showText("Pistas: " + pistasRecolhidas + "/" + totalPistas, 600, 100);
        }
        else
        {
            showText("Pens: " + pensRecolhidas + "/" + totalPens, 600, 100);
        }
    }

    public void recolherPen()
    {
        if (nivelAtual == 2 && pensRecolhidas < totalPens)
        {
            pensRecolhidas++;
            aumentarPontuacao(100);
        }
    }

    public boolean temTodasAsPens()
    {
        return pensRecolhidas >= totalPens;
    }

    public int getPensRecolhidas()
    {
        return pensRecolhidas;
    }

    public int getNivelAtual()
    {
        return nivelAtual;
    }

    public int getPontuacaoInicial()
    {
        return pontuacaoInicial;
    }

    public void aumentarPontuacao(int pontos)
    {
        pontuacao += pontos;
    }

    public int getPontuacao()
    {
        return pontuacao;
    }
}