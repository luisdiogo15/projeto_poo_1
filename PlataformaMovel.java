import greenfoot.*;


public class PlataformaMovel extends Plataforma
{
    private int limiteEsquerdo; // limite esquerdo do movimento da plataforma
    private int limiteDireito; // limite direito do movimento da plataforma
    private int velocidade; // velocidade de deslocamento da plataforma

    // Define a imagem, os limites horizontais e a velocidade da plataforma.
    public PlataformaMovel()
    {
        super("plataformavoadora.png", 140, 70);

        limiteEsquerdo = 565; // coordenadas ate podem ir e velocidade
        limiteDireito = 720;
        velocidade = 3;

        GreenfootImage imagem = new GreenfootImage(140, 45);
        imagem.drawImage(getImage(), 0, -24);
        setImage(imagem);
    }

    // Vai para a esquerda quando chamada; caso contrário, regressa à direita.
    @Override
    public void act()
    {
        MyWorld mundo = (MyWorld) getWorld(); // obtém a referência ao mundo atual
        int novoX; // declara a variável para calcular a nova posição horizontal

        if (mundo.chamarPlataforma())
        {
            novoX = Math.max(limiteEsquerdo, getX() - velocidade); // move para a esquerda respeitando o limite mínimo
        }
        else
        {
            novoX = Math.min(limiteDireito, getX() + velocidade); // move para a direita respeitando o limite máximo
        }

        int deslocamento = novoX - getX(); // calcula o deslocamento exato efetuado neste ciclo

        if (deslocamento == 0) 
        {
            return; // sai do método se a plataforma não se moveu (atingiu os limites)
        }

        // transporta o agente que estiver em cima.
        for (Agente agente : getWorld().getObjects(Agente.class))
        {
            agente.acompanharPlataforma(this, deslocamento);
        }

        // altera apenas o X, mantendo a altura
        setLocation(novoX, getY()); // atualiza a posição horizontal da plataforma no mundo
    }
}