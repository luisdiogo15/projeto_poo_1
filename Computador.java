import greenfoot.*;


public class Computador extends Entidade
{
    private int pisoY; // guarda a altura vertical (coordenada Y do piso) onde o computador está localizado
    private boolean disponivel; // indica se o computador está atualmente disponível para interagir

    // Guarda a altura do chão e começa com o computador indisponível.
    public Computador(int alturaPiso)
    {
        pisoY = alturaPiso; // define a altura do piso recebida por parâmetro
        disponivel = false; // o computador começa por defeito bloqueado
        atualizarImagem(); // gera e define o visual inicial do computador com base no estado
    }

    // Desenha um contorno verde se estiver disponível, ou vermelho se não estiver.
    private void atualizarImagem()
    {
        // assinala a zona do computador que já está desenhado no fundo.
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

    // altera o estado do computador e atualiza o seu contorno
    public void definirDisponivel(boolean novoEstado)
    {
        if (disponivel != novoEstado)
        {
            disponivel = novoEstado;
            atualizarImagem();
        }
    }

    // verifica a posição do agente e a tecla de interação correspondente.
    public boolean estaEmUso()
    {
        if (!disponivel)
        {
            return false; // se não estiver disponível retorna logo falso 
        }

        for (Agente agente : getWorld().getObjects(Agente.class))
        {
            int pes = agente.getY() + agente.getImage().getHeight() / 2; // calcula a coordenada Y correspondente à base (pés) do agente
            boolean perto = Math.abs(agente.getX() - getX()) <= 45
                           && Math.abs(pes - pisoY) <= 5; // verifica se o agente está próximo horizontalmente e ao nível do piso correto

            boolean teclaPremida = (agente instanceof ZIG && Greenfoot.isKeyDown("e")) || (agente instanceof ZAG && Greenfoot.isKeyDown("l")); // Verifica a tecla de interação específica de cada personagem (E para ZIG, L para ZAG)

            if (perto && teclaPremida)
            {
                return true; // retorna verdadeiro se o agente estiver perto e carregar na tecla de interação correta
            }
        }

        return false; // retorna falso se nenhum agente estiver a interagir com o computador
    }
}
