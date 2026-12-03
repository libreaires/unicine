package client.page;

// ::::::::::::::: /* imports */

/* javafx */
import javafx.animation.FadeTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.stage.*;
import javafx.util.Duration;

/* server */
import servidor.*;
import servidor.conta.Conta;
import servidor.conta.tiers.Administrador;
import servidor.conta.tiers.Basic;
import servidor.conta.tiers.Premium;
import servidor.content.*;

public class Serverpage extends Page {

    // :::::: javafx :::::: /* on start */
    @Override
    public void start(Stage stage) {
        Scene scene = new Scene(create());
        scene.setFill(Servidor.getCorFundo());
        stage.setScene(scene);

        stage.setFullScreenExitHint("");
        stage.setFullScreen(true);
        stage.show();
    }

    // :::::: javafx :::::: /* on create */
    static Region create() {
        HBox fieldsGroups = new HBox(gerenciarFilmes(), gerenciarSeriados(), gerenciarContas());
        // style
        fieldsGroups.setSpacing(16);
        fieldsGroups.setBackground(Background.fill(Servidor.getCorFundo()));

        VBox page = new VBox(header(), fieldsGroups);
        // style
        page.setSpacing(16);
        page.setPadding(new Insets(32));
        page.setBackground(Background.fill(Servidor.getCorFundo()));

        return page;
    }

    // :::::::::::: /* child nodes */
    private static Region header() {
        Label labelName = new Label("Unicine");
        // style
        labelName.setFont(Font.font(24));
        labelName.setTextFill(Servidor.getCorTexto());
        labelName.setWrapText(true);

        Button linkVoltar = buttonTemplate("< Voltar");
        // action
        linkVoltar.setOnAction(e -> switchPage(linkVoltar));

        HBox header = new HBox(linkVoltar, labelName);
        // style
        header.setSpacing(16);

        return header;
    }

    // :::::::::::: /* CHILD NODES: GERENCIADORES DE FILMES */
    private static Region gerenciarFilmes() {
        Label sectionTitle = new Label("Adicionar Filme");
        sectionTitle.setFont(Font.font(24));
        sectionTitle.setTextFill(Servidor.getCorTexto());

        Label labelTitulo = new Label("Título:");
        labelTitulo.setAlignment(Pos.CENTER);
        labelTitulo.setTextFill(Servidor.getCorTexto());
        TextField fieldTitulo = fieldTemplate();

        Label labelSinopse = new Label("Sinopse:");
        labelSinopse.setAlignment(Pos.CENTER);
        labelSinopse.setTextFill(Servidor.getCorTexto());
        TextField fieldSinopse = fieldTemplate();

        Label labelGenero = new Label("Gênero:");
        labelGenero.setAlignment(Pos.CENTER);
        labelGenero.setTextFill(Servidor.getCorTexto());
        TextField fieldGenero = fieldTemplate();

        Label labelAno = new Label("Ano:");
        labelAno.setAlignment(Pos.CENTER);
        labelAno.setTextFill(Servidor.getCorTexto());
        TextField fieldAno = fieldTemplate();

        Label labelIdade = new Label("Classificação Indicativa:");
        labelIdade.setAlignment(Pos.CENTER);
        labelIdade.setTextFill(Servidor.getCorTexto());
        TextField fieldIdade = fieldTemplate();

        Label labelDuracao = new Label("Duração (min):");
        labelDuracao.setAlignment(Pos.CENTER);
        labelDuracao.setTextFill(Servidor.getCorTexto());
        TextField fieldDuracao = fieldTemplate();

        Button linkSalvar = buttonTemplate("Salvar Filme");
        linkSalvar.setOnAction(e -> {
            String titulo = fieldTitulo.getText();
            String sinopse = fieldSinopse.getText();
            String genero = fieldGenero.getText();
            int ano = Integer.parseInt(fieldAno.getText());
            String idade = fieldIdade.getText();
            int duracao = Integer.parseInt(fieldDuracao.getText());

            Filme novoFilme = new Filme(titulo, sinopse, genero, ano, idade, duracao);
            Servidor.getConteudo().add(novoFilme);

            fieldTitulo.clear();
            fieldSinopse.clear();
            fieldGenero.clear();
            fieldAno.clear();
            fieldIdade.clear();
            fieldDuracao.clear();
        });

        HBox detalhes = new HBox(16,
                new VBox(8, labelAno, fieldAno),
                new VBox(8, labelIdade, fieldIdade),
                new VBox(8, labelDuracao, fieldDuracao)
        );
        // style
        detalhes.setSpacing(8);

        VBox fields = new VBox(
                sectionTitle,
                new VBox(8, labelTitulo, fieldTitulo),
                new VBox(8, labelSinopse, fieldSinopse),
                new VBox(8, labelGenero, fieldGenero),
                detalhes,
                linkSalvar
        );
        // style
        fields.setSpacing(16);
        fields.setPadding(new Insets(16));
        fields.setAlignment(Pos.CENTER);
        fields.setBackground(Background.fill(Servidor.getCorFundo()));

        return fields;
    }

    private static Region gerenciarSeriados() {
        Label sectionTitle = new Label("Adicionar Seriado");
        sectionTitle.setFont(Font.font(24));
        sectionTitle.setTextFill(Servidor.getCorTexto());

        Label labelTitulo = new Label("Título:");
        labelTitulo.setTextFill(Servidor.getCorTexto());
        TextField fieldTitulo = fieldTemplate();

        Label labelSinopse = new Label("Sinopse:");
        labelSinopse.setTextFill(Servidor.getCorTexto());
        TextField fieldSinopse = fieldTemplate();

        Label labelGenero = new Label("Gênero:");
        labelGenero.setTextFill(Servidor.getCorTexto());
        TextField fieldGenero = fieldTemplate();

        Label labelAno = new Label("Ano:");
        labelAno.setTextFill(Servidor.getCorTexto());
        TextField fieldAno = fieldTemplate();

        Label labelIdade = new Label("Classificação Indicativa:");
        labelIdade.setTextFill(Servidor.getCorTexto());
        TextField fieldIdade = fieldTemplate();

        Label labelTemporadas = new Label("Temporadas:");
        labelTemporadas.setTextFill(Servidor.getCorTexto());
        TextField fieldTemporadas = fieldTemplate();

        Button linkSalvar = buttonTemplate("Salvar Seriado");
        linkSalvar.setOnAction(e -> {
            String titulo = fieldTitulo.getText();
            String sinopse = fieldSinopse.getText();
            String genero = fieldGenero.getText();
            int ano = Integer.parseInt(fieldAno.getText());
            String idade = fieldIdade.getText();
            int temporadas = Integer.parseInt(fieldTemporadas.getText());

            Seriado novoSeriado = new Seriado(titulo, sinopse, genero, ano, idade, temporadas);
            Servidor.getConteudo().add(novoSeriado);

            fieldTitulo.clear();
            fieldSinopse.clear();
            fieldGenero.clear();
            fieldAno.clear();
            fieldIdade.clear();
            fieldTemporadas.clear();
        });

        HBox detalhes = new HBox(16,
                new VBox(8, labelAno, fieldAno),
                new VBox(8, labelIdade, fieldIdade),
                new VBox(8, labelTemporadas, fieldTemporadas)
        );
        detalhes.setSpacing(8);

        VBox fields = new VBox(
                sectionTitle,
                new VBox(8, labelTitulo, fieldTitulo),
                new VBox(8, labelSinopse, fieldSinopse),
                new VBox(8, labelGenero, fieldGenero),
                detalhes,
                linkSalvar
        );
        fields.setSpacing(16);
        fields.setPadding(new Insets(16));
        fields.setAlignment(Pos.CENTER);
        fields.setBackground(Background.fill(Servidor.getCorFundo()));

        return fields;
    }

    private static Region gerenciarContas() {
        Label sectionTitle = new Label("Criar Conta");
        sectionTitle.setFont(Font.font(24));
        sectionTitle.setTextFill(Servidor.getCorTexto());

        Label labelNome = new Label("Nome:");
        labelNome.setTextFill(Servidor.getCorTexto());
        TextField fieldNome = fieldTemplate();

        Label labelEmail = new Label("E-mail:");
        labelEmail.setTextFill(Servidor.getCorTexto());
        TextField fieldEmail = fieldTemplate();

        Label labelSenha = new Label("Senha:");
        labelSenha.setTextFill(Servidor.getCorTexto());
        PasswordField fieldSenha = passwordTemplate();

        Label labelTier = new Label("Plano:");
        labelTier.setTextFill(Servidor.getCorTexto());
        TextField fieldTier = fieldTemplate();

        Button linkCriar = buttonTemplate("Criar Conta");
        linkCriar.setOnAction(e -> {
            String nome = fieldNome.getText();
            String email = fieldEmail.getText();
            String senha = fieldSenha.getText();
            String tier = fieldTier.getText();

            Conta conta = switch (tier) {
                case "Premium" -> new Premium(nome, email, senha);
                case "Admin" -> new Administrador(nome, email, senha);
                default -> new Basic(nome, email, senha);
            };

            fieldNome.clear();
            fieldEmail.clear();
            fieldSenha.clear();
        });

        VBox fields = new VBox(
                sectionTitle,
                new VBox(8, labelNome, fieldNome),
                new VBox(8, labelEmail, fieldEmail),
                new VBox(8, labelSenha, fieldSenha),
                new VBox(8, labelTier, fieldTier),
                linkCriar
        );
        fields.setSpacing(16);
        fields.setPadding(new Insets(16));
        fields.setAlignment(Pos.CENTER);
        fields.setBackground(Background.fill(Servidor.getCorFundo()));

        return fields;
    }

    // :::::::::::: /* METHODS */
    static void switchPage(Node node) {
        Scene currentScene = node.getScene();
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
