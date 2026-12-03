package servidor.interfaces;

/* Interface para classes que interagem com o conteúdo */
public interface Interactions {
    boolean admin = false;

    void favoritar();
    void comentar();
    void guardar();
}
