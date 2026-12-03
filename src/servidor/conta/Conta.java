package servidor.conta;
import servidor.Servidor;
import servidor.content.*;
import servidor.lib.*;
import java.util.*;

abstract public class Conta {
    private String nome;
    private String email;
    private String senha;
    private int id;
    private final Boolean admin;
    private final Playlist favoritos;
    private final List<Playlist> salvos;

    // :::::::::::::::::: /* construtor */
    protected Conta(String nome, String email, String senha) {
        this.id = Servidor.newID(this);
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.admin = false;
        this.salvos = new ArrayList<>();
        this.favoritos = new Playlist("Favorítos do " + this.nome);
    }
    protected Conta(String nome, String email, String senha, Boolean admin) {
        this.id = Servidor.newID(this);
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.admin = admin;
        this.salvos = new ArrayList<>();
        this.favoritos = new Playlist("Favorítos do " + this.nome);
    }

    // :::::::::::::::::: /* implementação */
    public void favoritar(Obra obra) {
        favoritos.add(obra);
    }
    public void comentar(Obra obra, int estrelas, String comentario) {
        obra.addComentario(this, estrelas, comentario);
    }
    public void comentar(Obra obra, int estrelas) {
        obra.addComentario(this, estrelas);
    }
    public void comentar(Obra obra, String comentario) {
        obra.addComentario(this, comentario);
    }
    public void criarPlaylist(String nome) {

    }
    public void guardar(int nome) {
        // para implementar
    }

    // :::::::::::::::::: /* getters */
    public String getNome() {
        return nome;
    }
    public int getId() {
        return id;
    }
    public String getSenha() {
        return senha;
    }
    public String getEmail() {
        return email;
    }
    public boolean getAdmin() {
        return admin;
    }

    // :::::::::::::::::: /* setters */
    public void setNome(String nome) {
        Modifier.validate(nome);
        this.nome = nome;
    }
    private void setId(int id) {
        Modifier.validate(id);
        this.id = id;
    }
    public void setSenha(String senha) {
        Modifier.validate(senha);
        this.senha = senha;
    }
    public void setEmail(String email) {
        Modifier.validate(email);
        this.email = email;
    }
}
