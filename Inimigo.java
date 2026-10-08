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