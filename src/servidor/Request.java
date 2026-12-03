package servidor;
import servidor.conta.*;
import servidor.exceptions.*;

/* CLASSE ABSTRATA APENAS PARA MANUSEAR E VALIDAR SOLICITAÇÕES */
/* (Setters por exemplo, solicitações de modificação, também) */
public abstract class Request {
    public static void validate(Conta solicitante) {
        if (!solicitante.getAdmin()) {
            throw new PermissionException();
        }
    }
    public static void validate(String key) {     //usa validarSegredo no lugar do !=
        if (!Servidor.validarSegredo(key)) {
            throw new PermissionException();
        }
    }
}
