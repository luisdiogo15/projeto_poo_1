import greenfoot.*;


public class Laser extends Entidade
{
    private boolean ativo; // indica se o laser está ligado

    // Prepara um laser vertical ligado, com o comprimento e a espessura recebidos.
    public Laser(int comprimento, int espessura)
    {
        ativo = true; // o laser começa sempre ativo por defeito

        GreenfootImage original = new GreenfootImage("laser.png");
        original.scale(comprimento, espessura * 2);

        
        GreenfootImage imagem = new GreenfootImage(comprimento, espessura);
        imagem.drawImage(original, 0, -espessura / 2);
        setImage(imagem);
        setRotation(90); // faz o feixe ficar na horizontal
    }

    // Enquanto está ligado, afasta e causa dano aos agentes que tocam no feixe.
    @Override
    public void act()
    {
        if (!ativo)
        {
            return; // se o laser estiver desativado interrompe a execução do ciclo atual
        }

        for (Agente agente : getWorld().getObjects(Agente.class))
        {
            if (tocouNoFeixe(agente))
            {
                afastarAgente(agente); // empurra o agente para trás para evitar múltiplas colisões seguidas
                agente.perderVida(); // tirar uma vida ao agente que tocou no laser

                if (agente.getVidas() <= 0)
                {
                    return; // sai do método caso o agente fique sem vidas
                }
            }
        }
    }

<<<<<<< HEAD
    // Verifica se o corpo do agente cruza a parte central do laser.
    private boolean tocouNoFeixe(Agente agente)
=======
    private boolean tocouNoFeixe(Agente agente) // Ajuda de IA para implementar esta parte 
>>>>>>> 91e474279f3a60ed9d0e41a78e24ae72f5b4ebc4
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
        return agente.getX() + metadeCorpo >= getX() - 3 && agente.getX() - metadeCorpo <= getX() + 3 && fundoAgente >= topoFeixe && topoAgente <= fundoFeixe;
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
        ativo = false; // altera o estado do laser para inativo
        getImage().setTransparency(0); // torna a imagem do laser totalmente transparente 
    }

    public boolean estaAtivo()
    {
        return ativo; // método para verificar se o laser está ativo 
    }
}
