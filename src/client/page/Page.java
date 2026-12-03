package client.page;

// ::::::::::::::: /* imports */
import javafx.application.Application;
import javafx.scene.control.*;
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

    // :::::::::::: /* FIELD TEMPLATE */
    static TextField fieldTemplate() {
        TextField field = new TextField();
        // style
        field.setBackground(Background.fill(Servidor.getCorTema()));
        field.setBorder(Border.stroke(Servidor.getCorTema()));
        // events
        field.setOnMouseEntered(e -> field.setBorder(Border.stroke(Servidor.getCorTexto())));
        field.setOnMouseExited(e -> field.setBorder(Border.stroke(Servidor.getCorTema())));

        return field;
    }
    static TextField fieldTemplate(String prompt) {
        TextField field = new TextField();
        field.setPromptText(prompt);
        // style
        field.setBackground(Background.fill(Servidor.getCorTema()));
        field.setBorder(Border.stroke(Servidor.getCorTema()));
        // events
        field.setOnMouseEntered(e -> field.setBorder(Border.stroke(Servidor.getCorTexto())));
        field.setOnMouseExited(e -> field.setBorder(Border.stroke(Servidor.getCorTema())));

        return field;
    }

    // :::::::::::: /* PASSWORD TEMPLATE */
    static PasswordField passwordTemplate() {
        PasswordField field = new PasswordField();
        // style
        field.setBackground(Background.fill(Servidor.getCorTema()));
        field.setBorder(Border.stroke(Servidor.getCorTema()));
        // events
        field.setOnMouseEntered(e -> field.setBorder(Border.stroke(Servidor.getCorTexto())));
        field.setOnMouseExited(e -> field.setBorder(Border.stroke(Servidor.getCorTema())));

        return field;
    }
}
