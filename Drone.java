import greenfoot.*;


public class Drone extends Inimigo
{
    // Define a zona de patrulha, a velocidade e a imagem do drone.
    public Drone(int limiteEsquerdo, int limiteDireito)
    {
        super(limiteEsquerdo, limiteDireito, 6); // envia os limites de patrulha e a velocidade inicial (6) para o construtor da classe mãe Inimigo

        GreenfootImage imagem = new GreenfootImage("drone.png");
        imagem.scale(90, 45);
        setImage(imagem);
    }

    // Patrulha e reduz a velocidade enquanto o botão próprio está pressionado.
    @Override
    public void act()
    {
        MyWorld mundo = (MyWorld) getWorld(); // obtém a referência ao mundo atual do jogo
        int velocidadeAtual = 6; // define a velocidade padrão do drone como 6

        if (mundo.deveAbrandarDrone())
        {
            velocidadeAtual = 3; // reduz a velocidade do drone para metade caso uma condição do mundo assim o exija (usado no botão do nivel 1 q metemos)
        }

        // o drone patrulha sem usar um destino de distração
        atualizarComportamento(velocidadeAtual, false, 0); // atualiza o movimento de patrulha horizontal aplicando a velocidade atual, sem distrações ativas
    }
}
