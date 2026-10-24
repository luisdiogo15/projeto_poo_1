import greenfoot.*;

public class Escada extends Actor
{
    public Escada(int largura, int altura) // construtor da classe Escada que recebe as dimensões pretendidas
    {
        GreenfootImage imagem = new GreenfootImage(largura, altura);

        imagem.setColor(new Color(0, 0, 255));
        imagem.fillRect(0, 0, largura, altura);
        // A zona da escada fica invisível e continua a permitir subir e descer.
        imagem.setTransparency(0);
        setImage(imagem);
    }
}
