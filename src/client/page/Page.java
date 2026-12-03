package client.page;

// ::::::::::::::: /* imports */
import javafx.application.Application;
import javafx.scene.control.Button;
import javafx.scene.layout.Background;
import javafx.scene.layout.Border;
import servidor.Servidor;

public abstract class Page extends Application {
    // :::::::::::: /* BUTTON TEMPLATE */
    static Button buttonTemplate() {
        Button button = new Button("Abrir");
        // style
        button.setBackground(Background.fill(Servidor.getCorFundo()));
        button.setTextFill(Servidor.getCorTema());
        button.setBorder(Border.stroke(Servidor.getCorTema()));
        // events
        button.setOnMouseEntered(e -> button.setBorder(Border.stroke(Servidor.getCorTexto())));
        button.setOnMouseExited(e -> button.setBorder(Border.stroke(Servidor.getCorTema())));

        return button;
    }
    static Button buttonTemplate(String text) {
        Button button = new Button(text);
        // style
        button.setBackground(Background.fill(Servidor.getCorFundo()));
        button.setTextFill(Servidor.getCorTema());
        button.setBorder(Border.stroke(Servidor.getCorTema()));
        // events
        button.setOnMouseEntered(e -> button.setBorder(Border.stroke(Servidor.getCorTexto())));
        button.setOnMouseExited(e -> button.setBorder(Border.stroke(Servidor.getCorTema())));

        return button;
    }
}
