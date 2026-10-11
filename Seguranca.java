import greenfoot.*;

public class Seguranca extends Inimigo
{
    public Seguranca(int limiteEsquerdo, int limiteDireito)
    {
        // Configura a patrulha através do construtor de Inimigo.
        super(limiteEsquerdo, limiteDireito, 2);

        GreenfootImage imagem = new GreenfootImage("seguranca.png");
        imagem.scale(70, 100);
        setImage(imagem);
    }
}