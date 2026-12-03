package client.page;

// ::::::::::::::: /* imports */
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.Background;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import servidor.Servidor;

public class Restrito extends Page {
    private static final Label labelPassword = new Label("Insira sua senha: ");
    private static final TextField fieldPassword = new TextField();
    private static final Button button = buttonTemplate("Entrar");

    // :::::: javafx :::::: /* on start */
    public void start(Stage app) {
        System.out.println("Restricted area!");
        app.setScene(new Scene(create(), 1280, 720));

        app.setMaximized(true);
        app.show();
    }

    // :::::: javafx :::::: /* on create */
    static Region create() {
        button.setOnAction(e -> entrar());

        VBox password = new VBox(labelPassword, fieldPassword);
        VBox login = new VBox(introducao(), password, button);
        // style
        login.setAlignment(Pos.CENTER);

        HBox loginPage = new HBox(login);
        // style
        loginPage.setBackground(Background.fill(Servidor.getCorFundo()));
        loginPage.setAlignment(Pos.CENTER);

        return loginPage;
    }

    // :::::::::::: /* CHILD NODES */
    private static VBox introducao() {
        Label labelGreet = new Label("Área restrita");
        // style
        labelGreet.setFont(Font.font(24));
        labelGreet.setAlignment(Pos.CENTER);
        labelGreet.setWrapText(true);
        labelGreet.setTextFill(Servidor.getCorTexto());

        VBox greet = new VBox(labelGreet);
        // style
        greet.setMinSize(100, 100);
        greet.setAlignment(Pos.CENTER);

        return greet;
    }

    // :::::::::::: /* METHODS */
    private static void entrar() {
        Scene currentScene = button.getScene();
        Stage currentStage = (Stage) currentScene.getWindow();

        // String inputPassword = fieldPassword.getText();

        continuar(currentStage);
    }
    static void continuar(Stage stage) {
        /* pass */
        System.out.println(stage);
    }
}