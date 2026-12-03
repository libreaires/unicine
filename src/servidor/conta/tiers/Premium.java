package servidor.conta.tiers;
import servidor.conta.*;

public class Premium extends Conta {
    public Premium(String nome, String email, String senha) {
        super(nome, email, senha, false);
    }
}
