import greenfoot.*;


public class ZIG extends Agente
{
    // Define três vidas e prepara as imagens do agente ZIG.
    public ZIG()
    {
        super(3); // enviar as vidas iniciais ao construtor de Agente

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
