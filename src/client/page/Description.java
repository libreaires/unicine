package client.page;

// ::::::::::::::: /* imports */
import java.util.*;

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
import servidor.content.*;

public class Description extends Page {

    // :::::: javafx :::::: /* on start */
    @Override
    public void start(Stage stage) {
        Scene scene = new Scene(create(), 1280, 720);
        scene.setFill(Servidor.getCorFundo());
        stage.setScene(scene);

        stage.setFullScreenExitHint("");
        stage.setFullScreen(true);
        stage.show();
    }
    public void start(Stage stage, String page) {
        Scene scene = new Scene(create(page), 1280, 720);
        scene.setFill(Servidor.getCorFundo());
        stage.setScene(scene);

        stage.setFullScreenExitHint("");
        stage.setFullScreen(true);
        stage.show();
    }

    // :::::: javafx :::::: /* on create */
    static Region create() {
        String defaultPage = "filmes";
        return create(defaultPage);
    }
    static Region create(String page) {
        VBox description;

        switch (page) {
            case "filmes" -> description = new VBox(header(), destaque(), filmes());
            case "series" -> description = new VBox(header(), destaque(), series());
            default -> throw new IllegalArgumentException("PÁGINA INVÁLIDA!");
        }

        // style
        description.setSpacing(32);
        description.setPadding(new Insets(32));
        description.setBackground(Background.fill(Servidor.getCorFundo()));

        return description;
    }

    // :::::::::::: /* child nodes */
    private static Region header() {
        Label labelName = new Label("Unicine");
        // style
        labelName.setFont(Font.font(24));
        labelName.setTextFill(Servidor.getCorTexto());
        labelName.setWrapText(true);

        Button linkFilmes = buttonTemplate("Filmes");
        Button linkSeries = buttonTemplate("Series");
        Button linkEditar = buttonTemplate("Editar");
        // action
        linkFilmes.setOnAction(e -> switchPage(linkFilmes, "filmes"));
        linkSeries.setOnAction(e -> switchPage(linkSeries, "series"));
        linkEditar.setOnAction(e -> switchPage(linkEditar, "editar"));

        HBox links = new HBox(linkFilmes, linkSeries, linkEditar);
        // style
        links.setSpacing(8);

        HBox header = new HBox(labelName, links);
        // style
        header.setSpacing(256);

        return header;
    }
    private static Region destaque() {
        Obra obra = Servidor.getDestaque();

        Label labelTitle = new Label(obra.getTitulo());
        /* style */
        labelTitle.setFont(Font.font(24));
        labelTitle.setTextFill(Servidor.getCorTexto());
        labelTitle.setWrapText(true);

        Button linkMore = buttonTemplate();

        VBox headerCard = new VBox(labelTitle, linkMore);
        // style
        headerCard.setSpacing(8);

        Label labelSinopse = new Label(obra.getSinopse());
        // style
        labelSinopse.setFont(Font.font(16));
        labelSinopse.setTextFill(Servidor.getCorTexto());
        labelSinopse.setWrapText(true);

        HBox destaque = new HBox(headerCard, labelSinopse);
        // style
        destaque.setSpacing(64);
        destaque.setAlignment(Pos.CENTER);

        return destaque;
    }
    static Region obraCard(Obra obra) {
        Label titulo = new Label(obra.getTitulo());
        // style
        titulo.setFont(Font.font(26));
        titulo.setTextFill(Servidor.getCorTexto());

        VBox card = new VBox(titulo, buttonTemplate());
        // style
        card.setAlignment(Pos.CENTER);
        card.setSpacing(16);
        card.setBackground(Background.fill(Servidor.getCorFundo()));
        card.setBorder(Border.stroke(Servidor.getCorTema()));
        card.setPadding(new Insets(8));
        card.setMinSize(90, 128);
        card.setPrefSize(180, 256);

        return card;
    }
    private static Region filmes() {
        Catalog catalog = Servidor.getConteudo();
        int length = 10;

        List<Region> listFilmes = new ArrayList<>();
        for (Obra obra : catalog.getFilmes()) {
            if (length > 0) {
                listFilmes.add(obraCard(obra));
                length = length - 1;
            }
        }

        HBox filmes = new HBox(8);
        filmes.getChildren().addAll(listFilmes);
        // style
        filmes.setPadding(new Insets(8));

        Label sectionName = new Label("Filmes");
        // style
        sectionName.setFont(Font.font(26));
        sectionName.setTextFill(Servidor.getCorTexto());

        VBox section = new VBox(sectionName, filmes);
        // style
        section.setSpacing(8);

        return section;
    }
    private static Region series() {
        Catalog catalog = Servidor.getConteudo();
        int length = 10;

        List<Region> listSeries = new ArrayList<>();
        for (Obra obra : Catalog.getSeries()) {
            if (length > 0) {
                listSeries.add(obraCard(obra));
                length = length - 1;
            }
        }

        HBox series = new HBox(8);
        series.getChildren().addAll(listSeries);
        // style
        series.setPadding(new Insets(8));

        Label sectionName = new Label("Series");
        // style
        sectionName.setFont(Font.font(26));
        sectionName.setTextFill(Servidor.getCorTexto());

        VBox section = new VBox(sectionName, series);
        // style
        section.setSpacing(8);

        return section;
    }

    // :::::::::::: /* METHODS */
    static void switchPage(Node node, String page) {
        Scene currentScene = node.getScene();
        currentScene.setFill(Servidor.getCorFundo());
        Parent currentRoot = currentScene.getRoot();

        FadeTransition fadeOut = new FadeTransition(Duration.millis(200), currentRoot);
        fadeOut.setFromValue(1.0);
        fadeOut.setToValue(0.0);

        fadeOut.setOnFinished(event -> {
            Parent nextRoot = page.equals("editar") ? Restrito.create() : create(page);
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

