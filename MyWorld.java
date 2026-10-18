import greenfoot.*;

public class MyWorld extends World
{
    private int pontuacao = 0;
    private ZIG zig;
    private ZAG zag;
    private Botao botaoDireito;
    private Botao botaoEsquerdo;
    private boolean pistaRecolhida = false;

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

        // Escada da direita: topo alinhado com o telhado.
        addObject(new Escada(30, 270), 1070, 295);

        // Escada da esquerda
        addObject(new Escada(30, 250), 195, 395);

        botaoDireito = new Botao();
        botaoEsquerdo = new Botao();

        // Primeiro botão: na plataforma de ZIG.
        addObject(botaoDireito, 900, 400);

        // Segundo botão: na plataforma superior esquerda.
        addObject(botaoEsquerdo, 230, 265);

        zig = new ZIG();
        zag = new ZAG();

        addObject(zig, 965, 355);
        addObject(zag, 130, 220);

        // Primeiro segurança: metade esquerda.
        addObject(new Seguranca(35, 565), 300, 570);

        addObject(new Drone(830, 1020), 850, 100);

        // Segundo segurança: metade direita.
        addObject(new Seguranca(635, 1165), 900, 570);
    }

    public void recolherPista()
    {
        // Regista que a equipa já recolheu a pista.
        pistaRecolhida = true;
    }

    public boolean temPista()
    {
        return pistaRecolhida;
    }

    public boolean existeDistracao()
    {
        // Basta um dos botões estar pressionado.
        return botaoDireito.estaPressionado()
            || botaoEsquerdo.estaPressionado();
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

        // Mostra o estado da pista.
        if (pistaRecolhida)
        {
            showText("Pista recolhida!", 600, 100);
        }
        else
        {
            showText("Pista: por recolher", 600, 100);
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