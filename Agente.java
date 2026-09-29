import greenfoot.*;

public class Agente extends Entidade
{
    private int velocidade = 4;
    private int velocidadeVertical = 0;
    private int gravidade = 1;
    private int forcaSalto = -15;

    private int vidas = 3;

    protected void andarEsquerda()
    {
        int x = getX();
        int y = getY();

        setLocation(x - velocidade, y);
    }

    protected void andarDireita()
    {
        int x = getX();
        int y = getY();

        setLocation(x + velocidade, y);
    }

    protected void saltar()
    {
        if (estaNoChao())
        {
            velocidadeVertical = forcaSalto;
        }
    }

    protected void aplicarGravidade()
    {
        velocidadeVertical = velocidadeVertical + gravidade;

        int x = getX();
        int y = getY();

        setLocation(x, y + velocidadeVertical);

        int metadeAltura = getImage().getHeight() / 2;
        int chao = getWorld().getHeight() - metadeAltura;

        if (getY() >= chao)
        {
            setLocation(getX(), chao);
            velocidadeVertical = 0;
        }
    }

    public int getVidas()
    {
        return vidas;
    }

    public void perderVida()
    {
        vidas--;
    }

    private boolean estaNoChao()
    {
        int metadeAltura = getImage().getHeight() / 2;
        int chao = getWorld().getHeight() - metadeAltura;

        return getY() >= chao - 1;
    }
}