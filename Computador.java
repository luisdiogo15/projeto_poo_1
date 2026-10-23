import greenfoot.*;

/**
 * Permite usar um computador quando os requisitos do nível estão cumpridos.
 * Revisão com apoio de Codex (IA); conversa a incluir no anexo do relatório.
 */
public class Computador extends Entidade
{
    private int pisoY;
    private boolean disponivel;

    // Guarda a altura do chão e começa com o computador indisponível.
    public Computador(int alturaPiso)
    {
        pisoY = alturaPiso;
        disponivel = false;
        atualizarImagem();
    }

    // Desenha um contorno verde se estiver disponível, ou vermelho se não estiver.
    private void atualizarImagem()
    {
        // Assinala a zona do computador que já está desenhado no fundo.
        GreenfootImage imagem = new GreenfootImage(80, 60);

        if (disponivel)
        {
            imagem.setColor(new Color(0, 230, 100, 210));
        }
        else
        {
            imagem.setColor(new Color(255, 70, 50, 210));
        }

        imagem.drawRect(0, 0, 79, 59);
        imagem.drawRect(1, 1, 77, 57);
        setImage(imagem);
    }

    // Altera o estado do computador e atualiza o seu contorno.
    public void definirDisponivel(boolean novoEstado)
    {
        if (disponivel != novoEstado)
        {
            disponivel = novoEstado;
            atualizarImagem();
        }
    }

    // Verifica a posição do agente e a tecla de interação correspondente.
    public boolean estaEmUso()
    {
        if (!disponivel)
        {
            return false;
        }

        for (Agente agente : getWorld().getObjects(Agente.class))
        {
            int pes = agente.getY() + agente.getImage().getHeight() / 2;
            boolean perto = Math.abs(agente.getX() - getX()) <= 45
                         && Math.abs(pes - pisoY) <= 5;

            boolean teclaPremida = (agente instanceof ZIG
                                     && Greenfoot.isKeyDown("e"))
                                || (agente instanceof ZAG
                                     && Greenfoot.isKeyDown("l"));

            if (perto && teclaPremida)
            {
                return true;
            }
        }

        return false;
    }
}
