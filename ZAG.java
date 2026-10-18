import greenfoot.*;

public class ZAG extends Agente
{
    public ZAG()
    {
        GreenfootImage imagem = getImage();
        imagem.scale(70, 100);
        setImage(imagem);
    }

    public void act()
    {
        checkKeyPress();
        boolean naEscada = verificarEscada("up", "down");

        if (!naEscada)
        {
            if (Greenfoot.isKeyDown("up"))
            {
                saltar();
            }

            aplicarGravidade();
        }

        verificarDano();
    }

    public void checkKeyPress()
    {
        // O movimento horizontal também permite sair da escada.
        if (Greenfoot.isKeyDown("left"))
        {
            andarEsquerda();
        }

        if (Greenfoot.isKeyDown("right"))
        {
            andarDireita();
        }
    }
}