import greenfoot.*;

public class Seguranca extends Inimigo
{
    private int pontoDistracao;

    public Seguranca(int limiteEsquerdo, int limiteDireito, int pontoDistracao)
    {
        super(limiteEsquerdo, limiteDireito, 2);
        this.pontoDistracao = pontoDistracao;

        GreenfootImage imagem = new GreenfootImage("seguranca.png");
        imagem.scale(70, 100);
        setImage(imagem);
    }

    public void act()
    {
        MyWorld mundo = (MyWorld) getWorld();

        if (mundo.existeDistracao())
        {
            irPara(pontoDistracao);
        }
        else
        {
            regressarAPatrulha();
        }
    }
}