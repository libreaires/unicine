package servidor.content;
import servidor.interfaces.Interactions;
import servidor.lib.Modifier;

public class Episode implements Interactions {
    private String titulo;
    private int numero;
    private int duracao;
    private int temporada;

    // :::::::::::::::: /* construtor */
    public Episode(String titulo, int numero, int duracao, int temporada) {
        this.titulo = titulo;
        this.numero = numero;
        this.duracao = duracao;
        this.temporada = temporada;
    }

    // :::::::::::::::: /* manipulação */
    @Override     //a versão do episódio para o contrato
    public Description sobre() {
        Description sobre = new Description();
        sobre.add("Episódio", numero);
        sobre.add("Título", titulo);
        sobre.add("Duração", duracao);
        sobre.add("Temporada", temporada);

        return sobre;
    }

    // :::::::::::::::: /* getters */
    public String getTitulo() {
        return titulo;
    }
    public int getNumero() {
        return numero;
    }
    public int getDuracao() {
        return duracao;
    }
    public int getTemporada() {
        return temporada;
    }

    // :::::::::::::::: /* setters */
    public void setTitulo(String titulo) {
        Modifier.validate(titulo, "Título");
        this.titulo = titulo;
    }
    public void setNumero(int numero) {
        Modifier.validate(numero, "Número");
        this.numero = numero;
    }
    public void setDuracao(int duracao) {
        Modifier.validate(duracao, "Duração");
        this.duracao = duracao;
    }
    public void setTemporada(int temporada) {
        Modifier.validate(temporada, "Temporada");
        this.temporada = temporada;
    }
}
