import greenfoot.*;

/**
 * Define o percurso, a pista obrigatória e as duas pens do segundo nível.
 * Revisão com apoio de Codex (IA); conversa a incluir no anexo do relatório.
 */
public class Nivel2World extends MyWorld
{
    // Permite iniciar o nível 2 isoladamente, com zero pontos.
    public Nivel2World()
    {
        this(0);
    }

    // Recebe os pontos anteriores e exige uma pista e duas pens neste nível.
    public Nivel2World(int pontosIniciais)
    {
        super(2, pontosIniciais, 0, 1);
        setActOrder(Agente.class, Elevador.class);
        prepararMundo();
    }

    // Cria os pisos, o apoio fixo, o elevador, os guardas e as recolhas do nível 2.
    private void prepararMundo()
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

        // Apoio fixo para saltar da partida para o canto superior esquerdo.
        Plataforma apoio = new Plataforma("plataformavoadora.png", 110, 55);
        GreenfootImage imagemApoio = new GreenfootImage(110, 35);
        imagemApoio.drawImage(apoio.getImage(), 0, -19);
        apoio.setImage(imagemApoio);
        addObject(apoio, 337, 177 + imagemApoio.getHeight() / 2);

        // O topo do elevador percorre Y=455 até ao chão da porta, em Y=723.
        Elevador elevador = new Elevador(100, 455, 723);
        addObject(elevador, 600, 455 + elevador.getImage().getHeight() / 2);

        colocarAgentes(560, 99, 640, 99);

        // Os guardas mantêm-se nos respetivos pisos e zonas de patrulha.
        addObject(new Seguranca(45, 350, 200), 240, 405);
        addObject(new Seguranca(850, 1155, 1000), 960, 405);

        addObject(new Pen(), 280, 438);
        addObject(new Pen(), 960, 438);
        addObject(new Pista(), 75, 140);
    }

    // Cria uma plataforma com o topo na altura indicada.
    private void adicionarPlataforma(int largura, int centroX, int topo)
    {
        // A plataforma tem 16 píxeis de altura; o seu centro fica 8 abaixo do topo.
        addObject(new Plataforma(largura, 16), centroX, topo + 8);
    }

    // Mostra as recolhas e exige a pista, as duas pens e ambos os agentes na saída.
    @Override
    public void act()
    {
        super.act();

        showText("Nível 2: recolham a pista e as duas pens; depois vão à porta central.",
                 600, 65);
        // Mostra as recolhas nos cantos inferiores.
        showText("Pens: " + getPensRecolhidas() + "/" + getTotalPens(),
                 150, 775);
        showText("Pista: " + getPistasRecolhidas() + "/" + getTotalPistas(),
                 1050, 775);

        if (temTodasAsPistas() && temTodasAsPens() && agentesNaSaida(600, 673))
        {
            concluirNivel();
        }
    }
}
