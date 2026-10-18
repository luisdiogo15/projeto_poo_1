import greenfoot.*;

public class Inimigo extends Entidade
{
    private int limiteEsquerdo;
    private int limiteDireito;
    private int velocidade;
    private int direcao = 1;

    public Inimigo(int limiteEsquerdo, int limiteDireito, int velocidade)
    {
        this.limiteEsquerdo = limiteEsquerdo;
        this.limiteDireito = limiteDireito;
        this.velocidade = velocidade;
    }

    public void act()
    {
        patrulhar();
    }
    
    
    protected void definirVelocidade(int novaVelocidade)
    {
        velocidade = novaVelocidade;
    }

    protected void irPara(int destinoX)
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

    protected void regressarAPatrulha()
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
    
    
    protected void patrulhar()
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