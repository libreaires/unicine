package client.page;

// ::::::::::::::: /* imports */
import java.io.*;

/* javafx */
import javafx.event.ActionEvent;
import javafx.geometry.*;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.*;
import javafx.stage.*;

/* server */
import servidor.*;
import servidor.conta.*;
import servidor.conta.tiers.*;

public class Login extends Page {
    private final Label labelUsername = new Label("Insira seu nome: ");
    private final Label labelEmail = new Label("Insira seu e-mail: ");
    private final Label labelPassword = new Label("Insira sua senha: ");
    private final TextField fieldUsername = new TextField();
    private final TextField fieldEmail = new TextField();
    private final PasswordField fieldPassword = new PasswordField();
    private final Button button = buttonTemplate("Login");

    // :::::: javafx :::::: /* on start */
    public void start(Stage page) throws IOException {
        if (Servidor.getConta() != null) {
            Conta conta = Servidor.getConta();
            System.out.printf("Signed in as %s...\n", conta.getNome());
            page.setScene(new Scene(Homepage.create(), 1280, 720));
        } else {
            System.out.println("Enter your credentials and sign in!");
            page.setScene(new Scene(create(), 1280, 720));
        }

        page.setMaximized(true);
        page.show();
    }

    // :::::: javafx :::::: /* on create */
    private Region create() {
        labelUsername.setTextFill(Servidor.getCorTexto());
        labelPassword.setTextFill(Servidor.getCorTexto());
        labelEmail.setTextFill(Servidor.getCorTexto());
        button.setOnAction(this::entrar);

        VBox username = new VBox(labelUsername, fieldUsername);
        VBox email = new VBox(labelEmail, fieldEmail);
        VBox password = new VBox(labelPassword, fieldPassword);

        VBox login = new VBox(introducao(), username, email, password, button);
        /* style */
        login.setAlignment(Pos.CENTER);

        HBox loginPage = new HBox(login);
        /* style */
        loginPage.setBackground(Background.fill(Servidor.getCorFundo()));
        loginPage.setAlignment(Pos.CENTER);

        return loginPage;
    }

    // :::::::::::: /* CHILD NODES */
    private VBox introducao() {
        Label labelGreet = new Label("Hello, Unicine!");
        // style
        labelGreet.setFont(Font.font(32));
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
    private void entrar(ActionEvent e) {
        Scene currentScene = button.getScene();
        Stage currentStage = (Stage) currentScene.getWindow();

        String inputUsername = fieldUsername.getText();
        String inputEmail = fieldEmail.getText();
        String inputPassword = fieldPassword.getText();

        Basic conta = new Basic(inputUsername, inputEmail, inputPassword);
        Servidor.setConta(conta);
        System.out.printf("Olá %s!\n", conta.getNome());

        continuar(currentStage);
    }
    void continuar(Stage page) {
        try {
            start(page);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}