import greenfoot.*;

/**
 * Define o percurso e a recolha das duas pens do segundo nível.
 * Revisão com apoio de Codex (IA); conversa a incluir no anexo do relatório.
 */
public class Nivel2World extends MyWorld
{
    public Nivel2World()
    {
        this(0);
    }

    public Nivel2World(int pontosIniciais)
    {
        super(2, pontosIniciais, 0);
        prepararMundo();
    }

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

        // Permitem recuperar uma pen se o jogador descer antes de a apanhar.
        addObject(new Escada(20, 154), 40, 532);
        addObject(new Escada(20, 154), 1160, 532);

        colocarAgentes(560, 99, 640, 99);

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

    @Override
    public void act()
    {
        super.act();

        showText("Nível 2: recolham as duas pens e desçam à porta central.",
                 600, 65);
        showText("Pens: " + getPensRecolhidas() + "/" + getTotalPens(),
                 600, 100);

        if (temTodasAsPens() && agentesNaSaida(600, 673))
        {
            concluirNivel();
        }
    }
}
