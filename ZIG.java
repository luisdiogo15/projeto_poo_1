import greenfoot.*;

public class ZIG extends Agente
{
    public ZIG()
    {
        GreenfootImage imagem = getImage();
        imagem.scale(70, 100);
        setImage(imagem);
    }

    public void act()
    {
        checkKeyPress();
        boolean naEscada = verificarEscada("w", "s");

        if (!naEscada)
        {
            if (Greenfoot.isKeyDown("w"))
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
        if (Greenfoot.isKeyDown("a"))
        {
            andarEsquerda();
        }

        if (Greenfoot.isKeyDown("d"))
        {
            andarDireita();
        }
    }
}