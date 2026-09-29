import greenfoot.*;

public class ZIG extends Agente
{
    public ZIG()
    {
        GreenfootImage imagem = getImage();
        imagem.scale(120, 180);
        setImage(imagem);
    }

    public void act()
    {
        checkKeyPress();
        aplicarGravidade();
    }

    public void checkKeyPress()
    {
        if (Greenfoot.isKeyDown("a"))
        {
            andarEsquerda();
        }

        if (Greenfoot.isKeyDown("d"))
        {
            andarDireita();
        }

        if (Greenfoot.isKeyDown("w"))
        {
            saltar();
        }
    }
}