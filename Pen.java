import greenfoot.*;

public class Pen extends Entidade
{
    public Pen()
    {
        // Aspeto provisório da pen, sem precisar de um ficheiro de imagem.
        GreenfootImage imagem = new GreenfootImage(22, 34);
        imagem.setColor(new Color(190, 195, 205));
        imagem.fillRect(5, 0, 12, 12);
        imagem.setColor(new Color(20, 25, 35));
        imagem.fillRect(2, 10, 18, 24);
        imagem.setColor(new Color(0, 220, 255));
        imagem.fillRect(6, 17, 10, 5);
        setImage(imagem);
    }

    public void act()
    {
        for (Agente agente : getWorld().getObjects(Agente.class))
        {
            if (agente.tocaNoPonto(getX(), getY()))
            {
                MyWorld mundo = (MyWorld) getWorld();
                mundo.recolherPen();
                mundo.removeObject(this);
                return;
            }
        }
    }
}
