import greenfoot.*;

/**
 * Deteta um agente em cima do botão e apresenta o seu estado.
 * Revisão com apoio de Codex (IA); conversa a incluir no anexo do relatório.
 */
public class Botao extends Entidade
{
    private boolean pressionado;
    private GreenfootImage imagemAtiva;
    private GreenfootImage imagemInativa;

    // Prepara as imagens do botão e começa no estado não pressionado.
    public Botao()
    {
        pressionado = false;
        // Carrega as duas imagens apenas uma vez por botão.
        imagemAtiva = new GreenfootImage("botaoverde.png");
        imagemInativa = new GreenfootImage("botaovermelho.png");
        imagemAtiva.scale(60, 20);
        imagemInativa.scale(60, 20);
        atualizarImagem();
    }

    // Verifica se há um agente em cima e atualiza o estado do botão.
    @Override
    public void act()
    {
        boolean novoEstado = temAgenteEmCima();

        // Só altera a imagem quando o botão muda de estado.
        if (novoEstado != pressionado)
        {
            pressionado = novoEstado;
            atualizarImagem();
        }
    }

    // Confirma se os pés de algum agente estão sobre o botão.
    private boolean temAgenteEmCima()
    {
        int metadeLargura = getImage().getWidth() / 2;
        int metadeAltura = getImage().getHeight() / 2;

        for (Agente agente : getWorld().getObjects(Agente.class))
        {
            int pes = agente.getY() + agente.getImage().getHeight() / 2;

            // Verifica a posição horizontal e a altura dos pés.
            boolean alinhado = agente.getX() >= getX() - metadeLargura
                            && agente.getX() <= getX() + metadeLargura;

            boolean pesNoBotao = pes >= getY() - metadeAltura
                             && pes <= getY() + metadeAltura + 2;

            if (alinhado && pesNoBotao)
            {
                return true;
            }
        }

        return false;
    }

    // Mostra a imagem verde ou vermelha conforme o estado do botão.
    private void atualizarImagem()
    {
        if (pressionado)
        {
            setImage(imagemAtiva);
        }
        else
        {
            setImage(imagemInativa);
        }
    }

    public boolean estaPressionado()
    {
        return pressionado;
    }
}
