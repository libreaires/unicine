package servidor.content;
import servidor.lib.Accessor;

import java.util.*;

/* Por conta do Conteúdo (classe) ser muito extenso, criei uma */
/* classe separada que já manuseie o conteúdo do servidor, ao */
/* invés de colocar Conteúdo como uma ArrayList<>() crua */
public class Catalog {
    private static List<Seriado> series;
    private static List<Filme> filmes;
    private static Obra destaque;

    // ::::::::::::::: /* construtores */
    public Catalog() {
        filmes = new ArrayList<>();
        series = new ArrayList<>();
    }

    // ::::::::::::::: /* manipulação */
    /* Mantém-se o padrão de nomeação de outras bibliotecas natívas */
    /* de coleções, como o ArrayList<>(), por consistência */
    public void add(Filme filme) {
        filmes.add(filme);
        destaque = filme;
        System.out.println("Filme: " + filme.getTitulo() + " adicionado com sucesso!");
    }
    // Overload... não tem anotação de overload :( deveria ter.
    public void add(Seriado seriado) {
        series.add(seriado);
        destaque = seriado;
        System.out.println("Serie: " + seriado.getTitulo() + " adicionada com sucesso!");
    }

    // :::::::::::: /*
    public List<Filme> getFilmes() {
        return filmes;
    }
    public static List<Seriado> getSeries() {
        return series;
    }
    public static Obra getDestaque() {
        Accessor.validate(destaque);
        return destaque;
    }
}
