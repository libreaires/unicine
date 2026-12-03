package servidor.lib.exceptions;

public class IllegalGetException extends RuntimeException {
    static private final String
            illegalGetMessage = "O $ATTRIBUTE INFORMADO NÃO É VÁLIDO!";

    public IllegalGetException() {
        super(illegalGetMessage.replace("$ATTRIBUTE", "ATTRIBUTE"));
    }
    public IllegalGetException(String message) {
        super(illegalGetMessage.replace("$ATTRIBUTE", message));
    }
}
