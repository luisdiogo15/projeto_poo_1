import greenfoot.*;

/**
 * Controla o estado do laser e o contacto do feixe com os agentes.
 * Revisão com apoio de Codex (IA); conversa a incluir no anexo do relatório.
 */
public class Laser extends Entidade
{
    private boolean ativo;

    // Prepara um laser vertical ligado, com o comprimento e a espessura recebidos.
    public Laser(int comprimento, int espessura)
    {
        ativo = true;

        GreenfootImage original = new GreenfootImage("laser.png");
        original.scale(comprimento, espessura * 2);

        // Retira as margens vazias acima e abaixo do laser.
        GreenfootImage imagem = new GreenfootImage(comprimento, espessura);
        imagem.drawImage(original, 0, -espessura / 2);
        setImage(imagem);
        setRotation(90); // Roda o ator para o feixe ficar na vertical.
    }

    // Enquanto está ligado, afasta e causa dano aos agentes que tocam no feixe.
    @Override
    public void act()
    {
        if (!ativo)
        {
            return;
        }

        for (Agente agente : getWorld().getObjects(Agente.class))
        {
            if (tocouNoFeixe(agente))
            {
                afastarAgente(agente);
                agente.perderVida();

                if (agente.getVidas() <= 0)
                {
                    return;
                }
            }
        }
    }

    // Verifica se o corpo do agente cruza a parte central do laser.
    private boolean tocouNoFeixe(Agente agente)
    {
        int metadeCorpo = agente.getImage().getWidth() / 4;
        int topoAgente = agente.getY() - agente.getImage().getHeight() / 2 + 5;
        int fundoAgente = agente.getY() + agente.getImage().getHeight() / 2 - 5;
        // A rotação muda o desenho, mas getWidth() continua a ser o comprimento.
        int comprimento = getImage().getWidth();
        int margem = comprimento / 7;
        int topoFeixe = getY() - comprimento / 2 + margem;
        int fundoFeixe = getY() + comprimento / 2 - margem;

        // A colisão usa o feixe central, não a margem transparente da imagem.
        return agente.getX() + metadeCorpo >= getX() - 3
            && agente.getX() - metadeCorpo <= getX() + 3
            && fundoAgente >= topoFeixe
            && topoAgente <= fundoFeixe;
    }

    // Coloca o agente do lado de fora do feixe para bloquear a passagem.
    private void afastarAgente(Agente agente)
    {
        int metadeCorpo = agente.getImage().getWidth() / 4;

        if (agente.getX() < getX())
        {
            agente.setLocation(getX() - 3 - metadeCorpo - 1, agente.getY());
        }
        else
        {
            agente.setLocation(getX() + 3 + metadeCorpo + 1, agente.getY());
        }
    }

    // Desliga o laser e torna a sua imagem invisível.
    public void desativar()
    {
        ativo = false;
        getImage().setTransparency(0);
    }

    public boolean estaAtivo()
    {
        return ativo;
    }
}
