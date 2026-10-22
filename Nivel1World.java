import greenfoot.*;

/**
 * Define o mapa, as pistas e os mecanismos do primeiro nível.
 * Revisão com apoio de Codex (IA); conversa a incluir no anexo do relatório.
 */
public class Nivel1World extends MyWorld
{
    private Botao botaoDireito;
    private Botao botaoEsquerdo;
    private Botao botaoGuardas;
    private Botao botaoDrone;
    private GreenfootSound somPorta;

    public Nivel1World()
    {
        this(0);
    }

    public Nivel1World(int pontosIniciais)
    {
        super(1, pontosIniciais, 0);

        botaoDireito = new Botao();
        botaoEsquerdo = new Botao();
        botaoGuardas = new Botao();
        botaoDrone = new Botao();
        somPorta = new GreenfootSound("baterporta.mp3");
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

        // Botão da plataforma direita: chama a plataforma móvel.
        addObject(botaoDireito, 900, 400);

        // Botão da plataforma esquerda: chama a mesma plataforma móvel.
        addObject(botaoEsquerdo, 230, 265);
        
        // Muro pequeno da direita.
        addObject(botaoGuardas, 750, 475);
        
        // Plataforma central esquerda.
        addObject(botaoDrone, 460, 350);

        colocarAgentes(100, 220, 180, 220);

        // Ficam um de cada lado da mesma porta durante a distração.
        addObject(new Seguranca(35, 565, 1000), 300, 570);
        addObject(new Seguranca(635, 1165, 1080), 900, 570);

        addObject(new Drone(830, 1020), 850, 100);

    }

    @Override
    public void act()
    {
        super.act(); // Atualiza as vidas e a pontuação.
        atualizarSomPorta();

        if (temTodasAsPistas())
        {
            // A mensagem deste objetivo pertence apenas ao nível 1.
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

        showText("Pistas: " + getPistasRecolhidas() + "/" + getTotalPistas(),
                 600, 100);

        if (temTodasAsPistas() && agentesNaSaida(110, 220))
        {
            concluirNivel();
        }
    }

    @Override
    public boolean existeDistracao()
    {
        return botaoGuardas.estaPressionado();
    }

    @Override
    public boolean deveAbrandarDrone()
    {
        return botaoDrone.estaPressionado();
    }

    @Override
    public boolean chamarPlataforma()
    {
        return botaoEsquerdo.estaPressionado()
            || botaoDireito.estaPressionado();
    }

    private void atualizarSomPorta()
    {
        // Confirma que existe um objeto de som antes de o utilizar.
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

    @Override
    public void pararSomPorta()
    {
        if (somPorta != null)
        {
            somPorta.stop();
        }
    }
}
