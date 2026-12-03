package servidor.lib;
import servidor.lib.exceptions.*;

public abstract class Accessor {
    static public void validate(Object value) {
        if (value == null) {
            throw new IllegalGetException();
        }
    }
    static public void validate(Object value, String name) {
        if (value == null) {
            throw new IllegalGetException(name);
        }
    }
}
