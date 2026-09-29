import greenfoot.*;

/**
 * Classe base para os dois jogadores (Zig e Zag), gerindo física e movimento.
 */
public class Agente extends Entidade
{
    private int velocidade = 5;
    private int velocidadeVertical = 0;
    private int gravidade = 1;
    private int forcaSalto = -15;

    private int vidas = 3;

    protected void andarEsquerda()
    {
        setLocation(getX() - velocidade, getY());
    }

    protected void andarDireita()
    {
        setLocation(getX() + velocidade, getY());
    }

    protected void saltar()
    {
        if (estaNoChao())
        {
            velocidadeVertical = forcaSalto;
            setLocation(getX(), getY() + velocidadeVertical);
        }
    }

    protected void aplicarGravidade()
    {
        int metadeAltura = getImage().getHeight() / 2;
        int chao = getWorld().getHeight() - metadeAltura;

        // Se estiver no ar ou a subir
        if (getY() < chao || velocidadeVertical < 0)
        {
            velocidadeVertical = velocidadeVertical + gravidade;
            setLocation(getX(), getY() + velocidadeVertical);
        }

        // Se tocar no chão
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

        return getY() >= chao && velocidadeVertical >= 0;
    }
}