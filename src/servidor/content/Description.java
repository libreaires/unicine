package servidor.content;
import java.util.ArrayList;
import java.util.List;

public class Description {
    private final List<String> description;
    private final String format;

    // :::::::::::::::: /* construtores */
    public Description() {
        this.description = new ArrayList<>();
        this.format = "%s: %s \n";
    }
    public Description(String format) {
        this.description = new ArrayList<>();
        this.format = format;
    }

    // :::::::::::::::: /* manipulação */
    public void add(String name, Object value) {
        description.add
                (String.format(format, name, String.valueOf(value)));
    }

    // :::::::::::::::: /* getters */
    public List<String> get() {
        return description;
    }
}
