import greenfoot.*;

/**
 * Disponibiliza operações comuns aos agentes, inimigos e objetos interativos.
 * Revisão com apoio de Codex (IA); conversa a incluir no anexo do relatório.
 */
public class Entidade extends Actor
{
    // Dois atores só são iguais se forem o mesmo objeto, mesmo que estejam juntos.
    @Override
    public boolean equals(Object objeto)
    {
        return this == objeto;
    }

    // Mantém o código de identificação coerente com a igualdade por identidade.
    @Override
    public int hashCode()
    {
        return super.hashCode();
    }

    @Override
    public String toString()
    {
        return getClass().getSimpleName();
    }

    // Verifica se o ponto do mundo coincide com uma parte visível da imagem.
    public boolean tocaNoPonto(int x, int y)
    {
        int pontoX = x - getX() + getImage().getWidth() / 2;
        int pontoY = y - getY() + getImage().getHeight() / 2;

        if (pontoX < 0 || pontoX >= getImage().getWidth()
            || pontoY < 0 || pontoY >= getImage().getHeight())
        {
            return false;
        }

        // Ignora margens transparentes e mantém a recolha durante o piscar.
        GreenfootImage contacto = new GreenfootImage(getImage());
        contacto.setTransparency(255);
        return contacto.getColorAt(pontoX, pontoY).getAlpha() >= 80;
    }
}
