package servidor.lib;
import servidor.lib.exceptions.*;

public abstract class Modifier {
    static public void validate(Object value) {
        if (value == null) {
            throw new IllegalSetException();
        }
    }
    static public void validate(Object value, String name) {
        if (value == null) {
            throw new IllegalSetException(name);
        }
    }
}
