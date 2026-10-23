import greenfoot.*;

/**
 * Define a imagem, as vidas iniciais e as teclas do jogador ZIG.
 * Revisão com apoio de Codex (IA); conversa a incluir no anexo do relatório.
 */
public class ZIG extends Agente
{
    // Define três vidas e prepara as imagens do agente ZIG.
    public ZIG()
    {
        super(3); // Envia as vidas iniciais ao construtor de Agente.

        GreenfootImage imagem = getImage();
        imagem.scale(70, 100);
        setImage(imagem);
        prepararMovimento("zig_andar.png", 326, 74, 753, 1004);
    }

    // Usa A, D, W e S para controlar o movimento, os saltos e as escadas de ZIG.
    @Override
    public void act()
    {
        controlar("a", "d", "w", "s");
    }
}
