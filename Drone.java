import greenfoot.*;

/**
 * Especializa a patrulha de Inimigo com a velocidade do drone.
 * Revisão com apoio de Codex (IA); conversa a incluir no anexo do relatório.
 */
public class Drone extends Inimigo
{
    // Define a zona de patrulha, a velocidade e a imagem do drone.
    public Drone(int limiteEsquerdo, int limiteDireito)
    {
        super(limiteEsquerdo, limiteDireito, 6);

        GreenfootImage imagem = new GreenfootImage("drone.png");
        imagem.scale(90, 45);
        setImage(imagem);
    }

    // Patrulha e reduz a velocidade enquanto o botão próprio está pressionado.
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
