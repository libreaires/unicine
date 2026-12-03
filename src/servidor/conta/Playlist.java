package servidor.conta;
import servidor.content.Obra;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Playlist {
    private final String nome;
    private final List<Obra> conteudo;
    private LocalDateTime data;

    Playlist(String nome) {
        this.nome = nome;
        this.conteudo = new ArrayList<>();
        this.data = LocalDateTime.now();
    }
    Playlist(String nome, Obra obra) {
        this.nome = nome;
        this.conteudo = new ArrayList<>();
        this.conteudo.add(obra);
        this.data = LocalDateTime.now();
    }

    public void add(Obra obra) {
        this.conteudo.add(obra);
        this.data = LocalDateTime.now();
    }
    public void add(Obra[] obras) {
        this.conteudo.addAll(Arrays.asList(obras));
        this.data = LocalDateTime.now();
    }
    public void add(List<Obra> obras) {
        this.conteudo.addAll(obras);
        this.data = LocalDateTime.now();
    }
}
