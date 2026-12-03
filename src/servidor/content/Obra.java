package servidor.content;
import servidor.conta.Conta;
import servidor.conta.interactions.Comment;
import servidor.interfaces.Interactions;
import servidor.lib.Modifier;
import java.util.ArrayList;
import java.util.List;

abstract public class Obra implements Interactions {
    private  String titulo;
    private String sinopse;
    private String genero;
    private int ano;
    private String idade;
    private final List<Comment> comments;
    private String logo;
    private String fundo;

    // :::::::::::::::: /* construtor */
    public Obra (String titulo, String sinopse, String genero, int ano, String idade, String logo, String fundo) {
        this.titulo = titulo;
        this.sinopse = sinopse;
        this.genero = genero;
        this.ano = ano;
        this.idade = idade;
        this.comments = new ArrayList<>();
        this.logo = String.format("file:%s", logo);
        this.fundo = String.format("file:%s", fundo);
    }
    public Obra (String titulo, String sinopse, String genero, int ano, String idade) {
        this.titulo = titulo;
        this.sinopse = sinopse;
        this.genero = genero;
        this.ano = ano;
        this.idade = idade;
        this.comments = new ArrayList<>();
    }

    // :::::::::::::::: /* métodos */
    @Override
    public Description sobre() {
        Description sobre = new Description();
        sobre.add("Título", titulo);
        sobre.add("Sinópse", sinopse);
        sobre.add("Gênero", genero);
        sobre.add("Ano de lançamento", ano);
        sobre.add("Classificação indicativa", idade);
        return sobre;
    }
    public void show() {
        Description sobre = sobre();
        System.out.println(sobre.get());
    }

    // :::::::::::::::: /* getters */
    public String getTitulo() {
        return titulo;
    }
    public String getSinopse() {
        return sinopse;
    }
    public String getGenero() {
        return genero;
    }
    public int getAno() {
        return ano;
    }
    public String getIdade() {
        return idade;
    }
    public List<Comment> getComentarios() {
        return comments;
    }
    public String getFundo() {
        return fundo;
    }
    public String getLogo() {
        return logo;
    }

    // :::::::::::::::: /* setters */
    public void setTitulo(String titulo) {
        Modifier.validate(titulo, "Título");
        this.titulo = titulo;
    }
    public void setSinopse(String sinopse) {
        Modifier.validate(sinopse, "Sinópse");
        this.sinopse = sinopse;
    }
    public void setGenero(String genero) {
        Modifier.validate(genero, "Gênero");
        this.genero = genero;
    }
    public void setAno(int ano) {
        Modifier.validate(ano, "Ano de lançamento");
        this.ano = ano;
    }
    public void setIdade(String idade) {
        Modifier.validate(idade, "Classificação Indicativa");
        this.idade = idade;
    }
    public void setFundo(String fundo) {
        this.fundo = fundo;
    }
    public void setLogo(String logo) {
        this.logo = logo;
    }

    // :::::::::::: /* manipulação */
    public void addComentario(Conta conta, String string) {
        Comment comment = new Comment(conta, string);
        comments.add(comment);
    }
    public void addComentario(Conta conta, int estrelas, String string) {
        Comment comment = new Comment(conta, estrelas, string);
        comments.add(comment);
    }
    public void addComentario(Conta conta, int estrelas) {
        Comment comment = new Comment(conta, estrelas);
        comments.add(comment);
    }
}
