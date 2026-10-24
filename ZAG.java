import greenfoot.*;


public class ZAG extends Agente
{
    // Define três vidas e prepara as imagens do agente ZAG.
    public ZAG()
    {
        super(3); // envia as vidas iniciais ao construtor de Agente

        GreenfootImage imagem = getImage();
        imagem.scale(70, 100);
        setImage(imagem);
        prepararMovimento("zag_andar.png", 356, 72, 717, 962);
    }

    // Usa as setas para controlar o movimento, os saltos e as escadas de ZAG.
    @Override
    public void act()
    {
        controlar("left", "right", "up", "down");
    }
}
