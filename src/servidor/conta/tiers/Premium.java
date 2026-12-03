package servidor.conta.tiers;
import servidor.conta.*;

public class Premium extends Conta {
    Premium (String nome, String email, String senha) {
        super(nome, email, senha, false);
    }
}
