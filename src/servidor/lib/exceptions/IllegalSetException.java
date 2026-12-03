package servidor.lib.exceptions;

public class IllegalSetException extends RuntimeException {
    static private final String
            illegalSetMessage = "O $ATTRIBUTE INFORMADO NÃO É VÁLIDO!";

    public IllegalSetException() {
        super(illegalSetMessage.replace("$ATTRIBUTE", "ATTRIBUTE"));
    }
    public IllegalSetException(String message) {
        super(illegalSetMessage.replace("$ATTRIBUTE", message));
    }
}
