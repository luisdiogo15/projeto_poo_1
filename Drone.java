import greenfoot.*;

public class Drone extends Inimigo
{
    public Drone(int limiteEsquerdo, int limiteDireito)
    {
        super(limiteEsquerdo, limiteDireito, 6);

        GreenfootImage imagem = new GreenfootImage("drone.png");
        imagem.scale(90, 45);
        setImage(imagem);
    }

    public void act()
    {
        MyWorld mundo = (MyWorld) getWorld();

        // Abranda enquanto o novo botão direito estiver pressionado.
        if (mundo.deveAbrandarDrone())
        {
            definirVelocidade(3);
        }
        else
        {
            definirVelocidade(6);
        }

        patrulhar();
    }
}
