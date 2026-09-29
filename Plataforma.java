import greenfoot.*;

public class Plataforma extends Actor {

    // Construtor padrão
    public Plataforma() {
    }

    // Construtor personalizado para definir largura e altura invisível
    public Plataforma(int largura, int altura) {
        GreenfootImage img = new GreenfootImage(largura, altura);
        img.setTransparency(0); // Torna a plataforma 100% invisível
        setImage(img);
    }
}