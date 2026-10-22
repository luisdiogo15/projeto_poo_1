import greenfoot.*;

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

    public void act()
    {
        patrulhar();
    }
    
    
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

        setLocation(proximoX, getY());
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

        setLocation(proximoX, getY());
    }
}