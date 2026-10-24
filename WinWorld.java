import greenfoot.*;


public class WinWorld extends World
{
    private int nivelConcluido; // Guarda o número do nível que acabou de ser concluído
    private int pontuacao; // Guarda a pontuação acumulada do jogador
    private int pensRecolhidas; // Guarda o número de pens recolhidas
    private GreenfootSound somVitoria; // Armazena o som de vitória final
    private boolean somReproduzido; // Controla se o som de vitória já foi reproduzido

<<<<<<< HEAD
    // Prepara a conclusão do nível 1, com zero pontos e zero pens.
    public WinWorld()
=======
    public WinWorld() // construtor padrão da classe WinWorld
>>>>>>> 91e474279f3a60ed9d0e41a78e24ae72f5b4ebc4
    {
        this(1, 0, 0); // encaminha para o construtor principal com valores predefinidos ,nível 1, 0 pontos, 0 pens
    }

<<<<<<< HEAD
    // Guarda o resultado e prepara o ecrã de conclusão do nível indicado.
    public WinWorld(int nivel, int pontos, int pens)
=======
    public WinWorld(int nivel, int pontos, int pens) // construtor principal com parâmetros do ecrã de vitória
>>>>>>> 91e474279f3a60ed9d0e41a78e24ae72f5b4ebc4
    {
        super(1200, 800, 1);
        nivelConcluido = nivel; // atribui o nível concluído recebido
        pontuacao = pontos; // atribui a pontuação recebida
        pensRecolhidas = pens; // atribui as pens recolhidas recebidas
        somVitoria = new GreenfootSound("vitoria_final.mp3"); 
        somReproduzido = false; // define que o som ainda nao tocou
        if (nivelConcluido == 3)
        {
            MusicaFundo.getInstancia().parar(); // parar musica de fundo para acionar a musica de vitoria
        }
        prepararEcra(); // chamar o método para configurar e desenhar o ecrã de vitória
    }

<<<<<<< HEAD
    // Escolhe o fundo e apresenta o resultado e a próxima ação.
    private void prepararEcra()
=======
    private void prepararEcra() // declarar a variavvel para a imagem de fundo 
>>>>>>> 91e474279f3a60ed9d0e41a78e24ae72f5b4ebc4
    {
        GreenfootImage fundo;

        if (nivelConcluido == 1)
        {
            fundo = new GreenfootImage("background1conc.png");
        }
        else if (nivelConcluido == 2)
        {
            fundo = new GreenfootImage("nivel2_concluido.png");
        }
        else
        {
            fundo = new GreenfootImage("background_nivel3_final.png");
        }

        fundo.scale(getWidth(), getHeight()); // ajustar a escala da imagem ao tamanho total do mundo
        fundo.setColor(new Color(0, 0, 0, 200)); // usamos para definir a cor preta com transparência 200 para ficar mais legivel as caixas de texto
        fundo.fillRect(140, 25, 920, 245); // retângulo de fundo para o cabeçalho/estatísticas superiores
        fundo.fillRect(140, 695, 920, 80); // um retângulo de fundo para as instruções inferiores
        setBackground(fundo); // define a imagem processada como fundo do mundo

        if (nivelConcluido < 3)
        {
            showText("NÍVEL " + nivelConcluido + " CONCLUÍDO!", 600, 65);
        }
        else
        {
            showText("MISSÃO CONCLUÍDA!", 600, 65);
        }
        showText("Pontuação: " + pontuacao, 600, 110);

        if (nivelConcluido == 1)
        {
            showText("Pista 1: O país está prestes a ser destruído.", 600, 175);
            showText("Pista 2: Coleta as pens!", 600, 215);
            showText("Pressiona ENTER para avançar para o Nível 2", 600, 735);
        }
        else if (nivelConcluido == 2)
        {
            showText("Pens recuperadas: " + pensRecolhidas + "/2", 600, 175);
            showText("Os códigos de acesso estão prontos para o nível 3.", 600, 215);
            showText("Pressiona ENTER para avançar para o Nível 3", 600, 735);
        }
        else
        {
            showText("O ataque foi desativado pelos dois agentes!", 600, 175);
            showText("Pressiona ENTER para voltar ao menu", 600, 735);
        }
    }

    // Controla os sons e permite avançar de nível ou voltar ao menu com ENTER.
    @Override
    public void act()
    {
        if (nivelConcluido < 3)
        {
            MusicaFundo.getInstancia().tocar(); // mantém a música de fundo a tocar mesmo estando nos ecrãs "intermédios" de vitória
        }

        
        if (nivelConcluido == 3 && !somReproduzido) // apenas só na conclusão do nível 3 toca o som de vitória final.
        {
            somVitoria.play();
            somReproduzido = true;
        }

        if (Greenfoot.isKeyDown("enter"))
        {
            somVitoria.stop(); // para o som de vitória ao pressionar ENTER
            if (nivelConcluido == 1)
            {
                Greenfoot.setWorld(new Nivel2World(pontuacao)); // avança para o nível 2 passando a pontuação
            }
            else if (nivelConcluido == 2)
            {
                Greenfoot.setWorld(new Nivel3World(pontuacao, pensRecolhidas)); // avança para o nível 3 passando pontos e pens
            }
            else
            {
                Greenfoot.setWorld(new MenuWorld()); // retornamos ao MenuWorld se terminou o jogo todo
            }
        }
    }

    // Pausa a música de fundo e interrompe o som de vitória.
    @Override
    public void stopped()
    {
        if (nivelConcluido < 3)
        {
            MusicaFundo.getInstancia().pausar();
        }
        somVitoria.stop(); // Para também se carrega em pause
    }
}
