package servidor.conta.tiers;
import servidor.Request;
import servidor.conta.Conta;

public class Administrador extends Conta {
    private Administrador(String nome, String email, String senha) {     //ninguem cria Admin direto, só pelo criar
        super(nome, email, senha, true);
    }

    // valida pela chave
    public static Administrador criar (String nome, String email, String senha, String key) {
        Request.validate(key);
        return new Administrador(nome, email, senha);
    }
    // valida se quem pede ja é administrador
    public static Administrador criar (Conta solicitante, String nome, String email, String senha) {
        Request.validate(solicitante);
        return new Administrador(nome, email, senha);
    }
}
