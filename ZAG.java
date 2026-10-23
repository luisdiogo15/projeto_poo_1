import greenfoot.*;

/**
 * Define a imagem, as vidas iniciais e as teclas do jogador ZAG.
 * Revisão com apoio de Codex (IA); conversa a incluir no anexo do relatório.
 */
public class ZAG extends Agente
{
    public ZAG()
    {
        super(3); // Envia as vidas iniciais ao construtor de Agente.

        GreenfootImage imagem = getImage();
        imagem.scale(70, 100);
        setImage(imagem);
        prepararMovimento("zag_andar.png", 356, 72, 717, 962);
    }

    @Override
    public void act()
    {
        controlar("left", "right", "up", "down");
    }
}
