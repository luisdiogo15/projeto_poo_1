import greenfoot.*;

/**
 * Reúne a patrulha e a deslocação para um ponto de distração.
 * Revisão com apoio de Codex (IA); conversa a incluir no anexo do relatório.
 */
public class Inimigo extends Entidade
{
    private int limiteEsquerdo;
    private int limiteDireito;
    private int velocidade;
    private int direcao;

    public Inimigo(int limiteEsquerdo, int limiteDireito, int velocidade)
    {
        this.limiteEsquerdo = limiteEsquerdo;
        this.limiteDireito = limiteDireito;
        this.velocidade = velocidade;
        direcao = 1;
    }

    @Override
    public void act()
    {
        patrulhar();
    }

    // As subclasses podem indicar quando deixam de causar dano.
    public boolean podeCausarDano()
    {
        return true;
    }
    
    
    // Escolhe entre seguir a distração e regressar à patrulha.
    public void atualizarComportamento(int novaVelocidade,
                                      boolean distraido, int destinoX)
    {
        definirVelocidade(novaVelocidade);

        if (distraido)
        {
            irPara(destinoX);
        }
        else
        {
            regressarAPatrulha();
        }
    }

    private void definirVelocidade(int novaVelocidade)
    {
        velocidade = novaVelocidade;
    }

    private void irPara(int destinoX)
    {
        int proximoX = getX();

        // Aproxima-se do destino sem o ultrapassar.
        if (getX() < destinoX)
        {
            proximoX = Math.min(getX() + velocidade, destinoX);
        }
        else if (getX() > destinoX)
        {
            proximoX = Math.max(getX() - velocidade, destinoX);
        }

        deslocarPara(proximoX);
    }

    private void regressarAPatrulha()
    {
        // Regressa à sua zona antes de retomar a patrulha.
        if (getX() > limiteDireito)
        {
            irPara(limiteDireito);
        }
        else if (getX() < limiteEsquerdo)
        {
            irPara(limiteEsquerdo);
        }
        else
        {
            patrulhar();
        }
    }
    
    
    private void patrulhar()
    {
        int proximoX = getX() + velocidade * direcao;

        // Ao chegar a um limite, inverte o sentido da patrulha.
        if (proximoX >= limiteDireito)
        {
            proximoX = limiteDireito;
            direcao = -1;
        }
        else if (proximoX <= limiteEsquerdo)
        {
            proximoX = limiteEsquerdo;
            direcao = 1;
        }

        deslocarPara(proximoX);
    }

    private void deslocarPara(int novoX)
    {
        int deslocamento = novoX - getX();
        setLocation(novoX, getY());
        atualizarImagemMovimento(deslocamento);
    }
}
