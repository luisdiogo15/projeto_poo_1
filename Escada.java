import greenfoot.*;


public class Escada extends Actor
{
    public Escada(int largura, int altura)
    {
        GreenfootImage imagem = new GreenfootImage(largura, altura);
        // Podes pintar a azul temporariamente para veres onde fica, depois deixas transparente
        imagem.setColor(new Color(0, 0, 255, 100)); // Azul transparente
        imagem.fillRect(0, 0, largura, altura);
        setImage(imagem);
    }
}
