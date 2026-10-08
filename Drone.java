import greenfoot.*;

public class Drone extends Inimigo
{
    public Drone(int limiteEsquerdo, int limiteDireito)
    {
        // Configura a patrulha através do construtor de Inimigo.
        super(limiteEsquerdo, limiteDireito, 3);

        GreenfootImage imagem = new GreenfootImage("drone.png");
        imagem.scale(90, 45);
        setImage(imagem);
    }
}
