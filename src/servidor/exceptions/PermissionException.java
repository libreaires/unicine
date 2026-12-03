package servidor.exceptions;

/* EXCEÇÃO DE FALTA DE PERMISSÕES (Senha inválida, por exemplo) */
public class PermissionException extends RuntimeException {
    public PermissionException() {
        // mensagem padrão
        super("SUA CONTA NÃO CONTÉM PERMISSÕES NECESSÁRIAS PARA ESTÁ SOLICITAÇÃO!");
    }
    public PermissionException(String message) {
        // mensagem definida
        super(message);
    }
}
