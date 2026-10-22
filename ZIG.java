import greenfoot.*;

public class ZIG extends Agente
{
    public ZIG()
    {
        super(3); // Envia as vidas iniciais ao construtor de Agente.

        GreenfootImage imagem = getImage();
        imagem.scale(70, 100);
        setImage(imagem);
    }

    public void act()
    {
        controlar("a", "d", "w", "s");
    }
}
