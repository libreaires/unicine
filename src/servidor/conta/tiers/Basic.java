package servidor.conta.tiers;
import servidor.conta.*;

public class Basic extends Conta {
    public Basic(String nome, String email, String senha) {
        super(nome, email, senha, false);
    }
}
