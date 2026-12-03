package client.page;

// ::::::::::::::: /* imports */
import javafx.animation.FadeTransition;
import javafx.event.ActionEvent;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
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
import javafx.util.Duration;
import servidor.Servidor;
import servidor.exceptions.PermissionException;

public class Restrito extends Page {
    private static final Label labelPassword = new Label("Insira sua senha: ");
    private static final TextField fieldPassword = fieldTemplate();
    private static final Button linkEntrar = buttonTemplate("Entrar →");
    private static final Button linkVoltar = buttonTemplate("← Voltar");

    // :::::: javafx :::::: /* on start */
    public void start(Stage stage) {
        System.out.println("Restricted area!");
        stage.setScene(new Scene(create()));

        stage.setFullScreenExitHint("");
        stage.setFullScreen(true);
        stage.show();
    }

    // :::::: javafx :::::: /* on create */
    static Region create() {
        // style
        labelPassword.setTextFill(Servidor.getCorTexto());
        // event
        linkEntrar.setOnAction(Restrito::entrar);
        linkVoltar.setOnAction(e -> switchPage());

        VBox password = new VBox(labelPassword, fieldPassword);
        // style
        password.setSpacing(8);

        HBox links = new HBox(linkVoltar, linkEntrar);
        // style
        links.setSpacing(16);

        VBox login = new VBox(header(), password, links);
        // style
        login.setSpacing(32);
        login.setAlignment(Pos.CENTER);

        HBox page = new HBox(login);
        // style
        page.setBackground(Background.fill(Servidor.getCorFundo()));
        page.setPadding(new Insets(32));
        page.setAlignment(Pos.CENTER);

        return page;
    }

    // :::::::::::: /* CHILD NODES */
    private static VBox header() {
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

    // :::::::::::: /* MÉTODOS */
    private static void entrar(ActionEvent e) {
        if (!Servidor.validarSegredo(fieldPassword.getText())) {
            throw new PermissionException();
        }

        Scene currentScene = linkEntrar.getScene();
        Stage currentStage = (Stage) currentScene.getWindow();

        String inputPassword = fieldPassword.getText();

        System.out.println("Acesso garantido!");

        continuar(currentStage);
    }

    static void continuar(Stage page) {
        Scene scene = page.getScene();
        scene.setFill(Servidor.getCorFundo());
        Parent currentRoot = scene.getRoot();

        // Transição
        FadeTransition fadeOut = new FadeTransition(Duration.millis(250), currentRoot);
        fadeOut.setFromValue(1.0);
        fadeOut.setToValue(0.0);

        fadeOut.setOnFinished(event -> {
            System.out.printf("Signed in as %s...\n", Servidor.getConta().getNome());
            Parent nextRoot = Serverpage.create();
            nextRoot.setOpacity(0.0);

            // trocando root
            scene.setRoot(nextRoot);

            // fade in na página inicial
            FadeTransition fadeIn = new FadeTransition(Duration.millis(250), nextRoot);
            fadeIn.setFromValue(0.0);
            fadeIn.setToValue(1.0);
            fadeIn.play();
        });

        fadeOut.play();
    }

    // :::::::::::: /* METHODS */
    static void switchPage() {
        Scene currentScene = Restrito.linkVoltar.getScene();
        currentScene.setFill(Servidor.getCorFundo());
        Parent currentRoot = currentScene.getRoot();

        FadeTransition fadeOut = new FadeTransition(Duration.millis(200), currentRoot);
        fadeOut.setFromValue(1.0);
        fadeOut.setToValue(0.0);

        fadeOut.setOnFinished(event -> {
            Parent nextRoot = Homepage.create();
            nextRoot.setOpacity(0.0);
            currentScene.setRoot(nextRoot);

            FadeTransition fadeIn = new FadeTransition(Duration.millis(200), nextRoot);
            fadeIn.setFromValue(0.0);
            fadeIn.setToValue(1.0);
            fadeIn.play();
        });

        fadeOut.play();
    }
}