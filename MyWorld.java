import greenfoot.*;

public class MyWorld extends World
{
    private int pontuacao = 0;
    private ZIG zig;
    private ZAG zag;
    private Botao botaoDireito;
    private Botao botaoEsquerdo;

    public MyWorld()
    {    
        super(1200, 800, 1); // Largura, altura e tamanho de cada célula.
        prepararMundo();
    }

    private void prepararMundo()
    {
        // Fundo do Mundo
        GreenfootImage fundo = new GreenfootImage("fundo.png");
        fundo.scale(1200, 800);
        setBackground(fundo);

        // --- PLATAFORMAS AJUSTADAS AO CENÁRIO VISUAL ---
        
        // 1. Chão Principal (base de pedra)
        addObject(new Plataforma(1200, 20), 600, 630);

        // 2. Varanda Superior Esquerda (spawn da porta)
        addObject(new Plataforma(340, 20), 110, 280);

        // 3. Estrutura Central Esquerda (em cima da caixa de madeira e cobertura)
        addObject(new Plataforma(250, 20), 370, 365);
        
        // 5. Varanda Intermédia da Direita (onde o ZAG está e em cima do muro)
        addObject(new Plataforma(350, 20), 965, 415);

        // 6. Telhado Superior da Direita (encurtado para a largura do prédio)
        addObject(new Plataforma(200, 20), 1000, 170);
        
        // 7. Muro Pequeno do Meio (entre o portão e a estrutura da direita)
        addObject(new Plataforma(120, 20), 770, 490);
        
        // Escada de ferro do prédio da direita
        // O topo da escada fica alinhado com o topo do telhado, em Y = 160.
        addObject(new Escada(30, 270), 1070, 295);
        // Liga o chão à plataforma superior esquerda.
        addObject(new Escada(30, 250), 195, 395);

        botaoDireito = new Botao();
        botaoEsquerdo = new Botao();

        // Primeiro botão: na plataforma de ZIG.
        addObject(botaoDireito, 900, 400);

        // Segundo botão: na plataforma superior esquerda.
        addObject(botaoEsquerdo, 230, 265);

        // --- SPAWNPOINTS (Junto à porta da esquerda) ---
        zig = new ZIG();
        zag = new ZAG();

        addObject(zig, 965, 360);
        addObject(zag, 130, 220);
        // Primeiro segurança(esquerda): patrulha a zona esquerda do chão.; o drone voa sobre a varanda direita.
        addObject(new Seguranca(35, 565), 300, 570);
        addObject(new Drone(830, 1020), 850, 100);
        // Segundo segurança(direita): patrulha do meio até à zona direita.
        addObject(new Seguranca(635, 1165), 900, 570);
    }

    public boolean existeDistracao()
    {
        // Basta um dos botões estar pressionado.
        return botaoDireito.estaPressionado() || botaoEsquerdo.estaPressionado();
    }
    
    
    
    
    public void act()
    {
        atualizarHUD();

        if (existeDistracao())
        {
            showText("Distração ativa", 600, 65);
        }
        else
        {
            // Apaga a mensagem quando os dois botões estão livres.
            showText("", 600, 65);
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