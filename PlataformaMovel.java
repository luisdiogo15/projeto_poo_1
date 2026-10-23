import greenfoot.*;

/**
 * Especializa Plataforma para transportar agentes na horizontal.
 * Revisão com apoio de Codex (IA); conversa a incluir no anexo do relatório.
 */
public class PlataformaMovel extends Plataforma
{
    private int limiteEsquerdo;
    private int limiteDireito;
    private int velocidade;

    // Define a imagem, os limites horizontais e a velocidade da plataforma.
    public PlataformaMovel()
    {
        super("plataformavoadora.png", 140, 70);

        limiteEsquerdo = 565;
        limiteDireito = 720;
        velocidade = 3;

        // Retira a margem vazia por cima da imagem.
        GreenfootImage imagem = new GreenfootImage(140, 45);
        imagem.drawImage(getImage(), 0, -24);
        setImage(imagem);
    }

    // Vai para a esquerda quando chamada; caso contrário, regressa à direita.
    @Override
    public void act()
    {
        MyWorld mundo = (MyWorld) getWorld();
        int novoX;

        if (mundo.chamarPlataforma())
        {
            novoX = Math.max(limiteEsquerdo, getX() - velocidade);
        }
        else
        {
            novoX = Math.min(limiteDireito, getX() + velocidade);
        }

        int deslocamento = novoX - getX();

        if (deslocamento == 0)
        {
            return;
        }

        // Transporta quem estiver em cima.
        for (Agente agente : getWorld().getObjects(Agente.class))
        {
            agente.acompanharPlataforma(this, deslocamento);
        }

        // Altera apenas X, mantendo a altura.
        setLocation(novoX, getY());
    }
}