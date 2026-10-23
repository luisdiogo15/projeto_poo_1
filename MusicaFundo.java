import greenfoot.*;

/**
 * Mantém uma única música de fundo partilhada pelos ecrãs do jogo.
 * Desenvolvido com apoio de Codex (IA); conversa a incluir no anexo do relatório.
 */
public class MusicaFundo
{
    private static MusicaFundo instancia;
    private GreenfootSound som;
    private int volume;

    // O construtor privado prepara o som usado pela única instância desta classe.
    private MusicaFundo()
    {
        volume = 10; // Ajusta aqui: 0 = silêncio; 100 = volume máximo.
        som = new GreenfootSound("background_sound.mp3");
        som.setVolume(volume);
    }

    // Todos os mundos usam o mesmo objeto, sem sobrepor várias músicas.
    public static MusicaFundo getInstancia()
    {
        if (instancia == null)
        {
            instancia = new MusicaFundo();
        }
        return instancia;
    }

    // Inicia ou retoma a música em repetição, sem a reiniciar em cada ciclo.
    public void tocar()
    {
        if (!som.isPlaying())
        {
            som.playLoop();
        }
    }

    // Interrompe a música, guardando a posição de reprodução.
    public void pausar()
    {
        som.pause(); // Conserva a posição para continuar depois da pausa.
    }

    // Para a música e faz com que a próxima reprodução comece do início.
    public void parar()
    {
        som.stop();
    }

    // Ajusta apenas a música de fundo e limita o volume ao intervalo de 0 a 100.
    public void definirVolume(int novoVolume)
    {
        volume = Math.max(0, Math.min(100, novoVolume));
        som.setVolume(volume);
    }
}
