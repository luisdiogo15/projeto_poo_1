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

    public MyWorld()
    {
        super(1200, 800, 1); // Largura, altura e tamanho de cada célula.
        // Valores iniciais e objetos usados pelo mundo.
        pontuacao = 0;
        pistasRecolhidas = 0;
        totalPistas = 2;
        somPorta = null; // O ficheiro de áudio será acrescentado depois.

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
         // Só o esquerdo distrai os seguranças.
        return botaoGuardas.estaPressionado();
    }

    public boolean deveAbrandarDrone()
    {   
        return botaoDrone.estaPressionado();
    }

    public boolean chamarPlataforma()
    {
        // Os dois botões inferiores ficam destinados à plataforma móvel.
        return botaoEsquerdo.estaPressionado()
        || botaoDireito.estaPressionado();
    }

    public void act()
    {
        atualizarHUD();
        atualizarSomPorta();

        if (existeDistracao())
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
        // Zona da porta superior esquerda.
        return Math.abs(agente.getX() - 110) <= 60
            && Math.abs(agente.getY() - 220) <= 5;
    }

    private void verificarVitoria()
    {
        if (temTodasAsPistas() && estaNaSaida(zig) && estaNaSaida(zag))
        {
            pararSomPorta();
            Greenfoot.setWorld(new WinWorld());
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

        showText("Pistas: " + pistasRecolhidas + "/" + totalPistas, 600, 100);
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