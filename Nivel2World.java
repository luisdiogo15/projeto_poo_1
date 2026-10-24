import greenfoot.*;


public class Nivel2World extends MyWorld
{
<<<<<<< HEAD
    // Permite iniciar o nível 2 isoladamente, com zero pontos.
    public Nivel2World()
=======
    public Nivel2World() // construtor padrao do nivel 2
>>>>>>> 91e474279f3a60ed9d0e41a78e24ae72f5b4ebc4
    {
        this(0); // encaminha para o construtor com parametros assumindo 0 pontos iniciais 
    }

<<<<<<< HEAD
    // Recebe os pontos anteriores e exige uma pista e duas pens neste nível.
    public Nivel2World(int pontosIniciais)
=======
    public Nivel2World(int pontosIniciais) // construtor principal do nível 2 que recebe os pontos (200 do nivel anterior no caso)
    
>>>>>>> 91e474279f3a60ed9d0e41a78e24ae72f5b4ebc4
    {
        super(2, pontosIniciais, 0, 1); // Chama a classe mãe: Nível 2, pontos iniciais, 0 pens iniciais, e exige apenas 1 pista
        setActOrder(Agente.class, Elevador.class); // Define a ordem de desenho visual (agentes e elevador à frente)
        prepararMundo(); // Chama o método para construir o mapa do nível
    }

    // Cria os pisos, o apoio fixo, o elevador, os guardas e as recolhas do nível 2.
    private void prepararMundo()
    {
        GreenfootImage fundo = new GreenfootImage("fundo_nivel2.png");
        fundo.scale(getWidth(), getHeight());
        setBackground(fundo);

        adicionarPlataforma(310, 600, 149); // Adiciona a plataforma de partida central
        adicionarPlataforma(222, 111, 177); // Adiciona plataforma lateral superior esquerda
        adicionarPlataforma(222, 1089, 177); // Adiciona plataforma lateral superior direita
        adicionarPlataforma(198, 337, 281); // Adiciona plataforma intermédia esquerda
        adicionarPlataforma(198, 863, 281); // Adiciona plataforma intermédia direita
        adicionarPlataforma(384, 192, 455); // Adiciona o piso da pen esquerda
        adicionarPlataforma(137, 479, 455); // Adiciona plataforma de apoio central esquerda
        adicionarPlataforma(137, 722, 455); // Adiciona plataforma de apoio central direita
        adicionarPlataforma(384, 1008, 455); // Adiciona o piso da pen direita
        adicionarPlataforma(1200, 600, 723); // Adiciona o piso inferior principal (chão da saída)

        // Apoio fixo para saltar da partida para o canto superior esquerdo.
        Plataforma apoio = new Plataforma("plataformavoadora.png", 110, 55); // Cria uma plataforma voadora de apoio
        GreenfootImage imagemApoio = new GreenfootImage(110, 35); // Cria uma imagem redimensionada para o apoio
        imagemApoio.drawImage(apoio.getImage(), 0, -19); // Desenha a imagem original deslocada
        apoio.setImage(imagemApoio); // Aplica a nova imagem à plataforma de apoio
        addObject(apoio, 337, 177 + imagemApoio.getHeight() / 2); // Adiciona o apoio posicionado no mundo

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

<<<<<<< HEAD
        showText("Nível 2: recolham a pista e as duas pens; depois vão à porta central.",
                 600, 65);
        // Mostra as recolhas nos cantos inferiores.
        showText("Pens: " + getPensRecolhidas() + "/" + getTotalPens(),
                 150, 775);
        showText("Pista: " + getPistasRecolhidas() + "/" + getTotalPistas(),
                 1050, 775);
=======
        showText("Nível 2: recolham a pista e as duas pens; depois vão à porta central.",600, 65);
        // Contadores nos cantos inferiores, como indicado no cenário.
        showText("Pens: " + getPensRecolhidas() + "/" + getTotalPens(),150, 775); // Mostra o contador de pens no canto inferior esquerdo
        
        showText("Pista: " + getPistasRecolhidas() + "/" + getTotalPistas(),1050, 775); // Mostra o contador de pistas no canto inferior direito
>>>>>>> 91e474279f3a60ed9d0e41a78e24ae72f5b4ebc4

        if (temTodasAsPistas() && temTodasAsPens() && agentesNaSaida(600, 673))
        {
            concluirNivel(); // se cumprir todos os requisitos avança para a tela de vitoria
        }
    }
}
