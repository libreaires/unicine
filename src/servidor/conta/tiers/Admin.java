package servidor.conta.tiers;
import servidor.Request;
import servidor.conta.Conta;

public class Admin extends Conta {
    private Admin(String nome, String email, String senha) {
        super(nome, email, senha, true);
    }
    public static Admin criar (String nome, String email, String senha, String key) {
        Request.validate(key);
        return new Admin(nome, email, senha);
    }
    public static Admin criar (Conta solicitante, String nome, String email, String senha) {
        Request.validate(solicitante);
        return new Admin(nome, email, senha);
    }
}
