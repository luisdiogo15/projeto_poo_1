import greenfoot.*;

/**
 * Apresenta as instruções e permite iniciar o primeiro nível.
 * Revisão com apoio de Codex (IA); conversa a incluir no anexo do relatório.
 */
public class MenuWorld extends World
{
    // Cria o mundo do menu e prepara as instruções.
    public MenuWorld()
    {    
        super(1200, 800, 1);
        prepararMenu();
    }

    // Coloca o fundo, o título e as instruções no ecrã inicial.
    private void prepararMenu()
    {
        // Imagem de fundo do menu.
        GreenfootImage fundo = new GreenfootImage("menuimage.png");
        fundo.scale(1200, 800);
        setBackground(fundo);

        // Título do jogo.
        showText("ZIG & ZAG: OPERAÇÃO ESPIÃO", 680, 120);

        // Teclas e objetivo inicial.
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
        MusicaFundo.getInstancia().tocar();
        if (Greenfoot.isKeyDown("enter"))
        {
            Greenfoot.setWorld(new Nivel1World());
        }
    }

    // Pausa a música quando o jogo é pausado.
    @Override
    public void stopped()
    {
        MusicaFundo.getInstancia().pausar();
    }
}
