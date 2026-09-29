import greenfoot.*;

public class ZAG extends Agente
{
    public ZAG()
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
        if (Greenfoot.isKeyDown("left"))
        {
            andarEsquerda();
        }

        if (Greenfoot.isKeyDown("right"))
        {
            andarDireita();
        }

        if (Greenfoot.isKeyDown("up"))
        {
            saltar();
        }
    }
}