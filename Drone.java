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

    @Override
    public void act()
    {
        MyWorld mundo = (MyWorld) getWorld();
        int velocidadeAtual = 6;

        if (mundo.deveAbrandarDrone())
        {
            velocidadeAtual = 3;
        }

        // O drone patrulha sem usar um destino de distração.
        atualizarComportamento(velocidadeAtual, false, 0);
    }
}
