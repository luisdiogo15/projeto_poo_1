import greenfoot.*;

/**
 * Define a zona que os agentes podem utilizar para subir ou descer.
 * Revisão com apoio de Codex (IA); conversa a incluir no anexo do relatório.
 */
public class Escada extends Actor
{
    // Cria a zona de subida e descida com as dimensões recebidas.
    public Escada(int largura, int altura)
    {
        GreenfootImage imagem = new GreenfootImage(largura, altura);
        // O azul semitransparente permite ver a área em que é possível subir ou descer.
        imagem.setColor(new Color(0, 0, 255, 100)); // Azul semitransparente.
        imagem.fillRect(0, 0, largura, altura);
        setImage(imagem);
    }
}
