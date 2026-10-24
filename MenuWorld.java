import greenfoot.*;

public class MenuWorld extends World
{
    // Cria o mundo do menu e prepara as instruções.
    public MenuWorld()
    {
        super(1200, 800, 1);
        prepararMenu(); // chamar o método para configurar
    }

    // Coloca o fundo, o título e as instruções no ecrã inicial.
    private void prepararMenu()
    {
        // Imagem de fundo do menu.
        GreenfootImage fundo = new GreenfootImage("menuimage.png");
        fundo.scale(1200, 800);
        // Fundo escuro atrás do texto, como nos ecrãs de conclusão.
        fundo.setColor(new Color(0, 0, 0, 200));
        fundo.fillRect(180, 85, 1000, 225);
        fundo.fillRect(400, 315, 560, 50);
        setBackground(fundo);

        // Título
        showText("ZIG & ZAG: OPERAÇÃO ESPIÃO", 680, 120);

        // Instruções
        showText("INSTRUÇÕES DE CONTROLO:", 680, 170);
        showText("ZIG: [A] Esquerda | [D] Direita | [W] Saltar", 680, 205);
        showText("ZAG: [Seta Esq] Esquerda | [Seta Dir] Direita | [Seta Cima] Saltar", 680, 235);
        // Mensagens de orientação para começar a jogar.
        showText("DICA: Coleta as pistas e foge pela porta sem seres apanhado pelos guardas!", 680, 280);
        showText("Pressiona [ENTER] para Iniciar o Nível 1", 680, 340);
    }

    // Mantém a música e inicia o nível 1 quando se carrega em ENTER.
    @Override
    public void act()
    {
        MusicaFundo.getInstancia().tocar(); // garante que a música de fundo está a tocar no menu
        if (Greenfoot.isKeyDown("enter"))  // verificar se o jogador carregou no enter
        {
            Greenfoot.setWorld(new Nivel1World());  // se sim mudamos o mundo para o iniciar o nivel 1
        }
    }

    // Pausa a música quando o jogo é pausado.
    @Override
    public void stopped()
    {
        MusicaFundo.getInstancia().pausar();  // pausar musica se carregar no pause
    }
}
