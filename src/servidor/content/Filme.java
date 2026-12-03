package servidor.content;
import servidor.lib.Modifier;

public class Filme extends Obra {
    private int duracao;

    // :::::::::::::::: /* construtor */
    public Filme(String titulo, String sinopse, String genero, int ano, String idade, int duracao, String logo, String fundo) {
        /* Obra */ super(titulo, sinopse, genero, ano, idade, logo, fundo);
        this.duracao = duracao;
    }
    public Filme(String titulo, String sinopse, String genero, int ano, String idade, int duracao) {
        /* Obra */ super(titulo, sinopse, genero, ano, idade);
        this.duracao = duracao;
    }

    // :::::::::::::::: /* métodos */
    @Override     //sobrescreve o sobre() da Obra e reaproveita com super.sobre()
    public Description sobre() {
        Description sobre = super.sobre();
        String duracaoTexto = String.format("%s" + "min.", String.valueOf(this.duracao));     
        sobre.add("Duração do filme", duracaoTexto);

        return sobre;
    }

    // :::::::::::::::: /* getters */
    public int getDuracao() {
        return this.duracao;
    }

    // :::::::::::::::: /* setters */
    public void setDuracao(int duracao) {
        Modifier.validate(duracao, "Duração");
        this.duracao = duracao;
    }
}

