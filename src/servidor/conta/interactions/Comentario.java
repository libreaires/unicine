package servidor.conta.interactions;
import servidor.conta.*;
import servidor.lib.*;
import java.time.LocalDateTime;

public final class Comentario {
    private Conta conta;
    private int estrelas;
    private String comentario;
    private LocalDateTime data;

    // :::::::::::: /* construtores */
    public Comentario(Conta conta, int estrelas, String comentario) {
        this.conta = conta;
        this.estrelas = estrelas;
        this.comentario = comentario;
        this.data = LocalDateTime.now();
    }
    public Comentario(Conta conta, String comentario) {
        this.conta = conta;
        this.comentario = comentario;
        this.data = LocalDateTime.now();
    }
    public Comentario(Conta conta, int estrelas) {
        this.conta = conta;
        this.estrelas = estrelas;
        this.data = LocalDateTime.now();
    }

    // :::::::::::: /* getters */
    public int getEstrelas() {
        return estrelas;
    }
    public String getComentario() {
        return comentario;
    }
    public LocalDateTime getData() {
        return data;
    }
    public Conta getConta(){
        return conta;
    }

    // :::::::::::: /* setters */
    public void setComentario(String comentario) {
        Modifier.validate(comentario);
        this.comentario = comentario;
    }
    public void setEstrelas(int estrelas) {
        Modifier.validate(estrelas);
        this.estrelas = estrelas;
    }
    public void setData(LocalDateTime data) {
        Modifier.validate(data);
        this.data = data;
    }
}
