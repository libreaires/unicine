package servidor.content;
import java.util.*;
import servidor.Request;
import servidor.conta.*;
import servidor.lib.*;

public class Seriado extends Obra {
    private int temporadas;
    private ArrayList<Episode> episodes;

    // :::::::::::::::: /* construtor */
    public Seriado(String titulo, String sinopse, String genero, int ano, String idade, int temporadas, String logo, String fundo) {
        /* Obra */ super (titulo, sinopse, genero, ano, idade, logo, fundo);
        this.temporadas = temporadas;
        this.episodes = new ArrayList<>();
    }
    public Seriado(String titulo, String sinopse, String genero, int ano, String idade, int temporadas) {
        /* Obra */ super (titulo, sinopse, genero, ano, idade);
        this.temporadas = temporadas;
        this.episodes = new ArrayList<>();
    }

    // :::::::::::::::: /* manipulação */
    @Override 
    public Description sobre() {
        Description sobre = super.sobre();
        sobre.add("Temporadas", temporadas);
        sobre.add("Quantidade de episódios", episodes.size());

        return sobre;
    }
    public void add(Episode episode, Conta solicitante) {
        Request.validate(solicitante);
        episodes.add(episode);
    }
    public void remove(Episode episode){
        episodes.remove(episode);
    }

    // :::::::::::::::: /* getters */
    public int getTemporadas() {
        return temporadas;
    }
    public ArrayList<Episode> getEpisodios() {
        return episodes;
    }

    // :::::::::::::::: /* setters */
    public void setTemporadas(int temporadas) {
        Modifier.validate(temporadas, "Temporadas");
        this.temporadas = temporadas;
    }
    public void setEpisodios(ArrayList<Episode> episodes) {
        Modifier.validate(episodes, "Episódios");
        this.episodes = episodes;
    }
}
