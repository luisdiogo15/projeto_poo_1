import greenfoot.*;


public class GameOverWorld extends World
{
    private int nivel; 
    private int pontuacaoInicial;
    private int pensIniciais;
    private GreenfootSound somDerrota;
    private boolean somReproduzido;

    // Prepara o ecrã de derrota do primeiro nível, sem pontos nem pens.
    public GameOverWorld()
    {
        this(1, 0, 0);
    }

    // Prepara a derrota com o nível e a pontuação, sem pens de entrada.
    public GameOverWorld(int nivel, int pontosIniciais)
    {
        this(nivel, pontosIniciais, 0);
    }

    // Guarda os dados necessários para reiniciar o nível e prepara o som.
    public GameOverWorld(int nivel, int pontosIniciais, int pensDeEntrada)
    {
        super(1200, 800, 1);
        pensIniciais = pensDeEntrada;
        this.nivel = nivel;
        pontuacaoInicial = pontosIniciais;
        somDerrota = new GreenfootSound("derrota_som.mp3");
        somReproduzido = false;
        MusicaFundo.getInstancia().parar(); 
        prepararEcra();
    }

    // Apresenta o fundo de derrota e a tecla para tentar novamente.
    private void prepararEcra()
    {
        GreenfootImage fundo = new GreenfootImage("fundoperder.png");
        fundo.scale(getWidth(), getHeight());
        setBackground(fundo);

        showText("GAME OVER", 600, 350);
        showText("Os espiões foram capturados.", 600, 420);
        showText("Pressiona [R] para reiniciar o Nível " + nivel, 600, 520);
    }

    // Toca a derrota uma vez e reinicia o nível quando se carrega em R.
    @Override
    public void act()
    {
        // Toca o som da derrota quando o ecrã de derrota aparece
        if (!somReproduzido)
        {
            somDerrota.play(); // reproduz o som
            somReproduzido = true;  // altera o estado para não tocar em loop
        }

        if (Greenfoot.isKeyDown("r"))
        {
            somDerrota.stop();
            // Recomeça o nível com os pontos que estavam antes.
            if (nivel == 1)
            {
                Greenfoot.setWorld(new Nivel1World(pontuacaoInicial)); // reinicia o nivel 1
            }
            else if (nivel == 2)
            {
                Greenfoot.setWorld(new Nivel2World(pontuacaoInicial)); // reinicia o nivel 2
            }
            else
            {
                Greenfoot.setWorld(new Nivel3World(pontuacaoInicial, pensIniciais)); // reinicia o nivel 3
            }
        }
    }

    // Interrompe o som de derrota quando o jogo é pausado.
    @Override
    public void stopped()
    {
        somDerrota.stop(); // Para parar o som da derrota se meter o jogo em pausa
    }
}
