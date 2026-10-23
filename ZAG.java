import greenfoot.*;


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
