package vue;

import javafx.animation.FadeTransition;
import javafx.animation.TranslateTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.effect.GaussianBlur;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;
import javafx.scene.shape.Rectangle;
import javafx.stage.Screen;
import javafx.stage.Stage;
import javafx.util.Duration;

public class RulesView {

    private final Scene scene;
    private Button retour;

    public Button getRetourButton() { return retour; }

    public RulesView(Stage stage) {

        double screenWidth  = Screen.getPrimary().getBounds().getWidth();
        double screenHeight = Screen.getPrimary().getBounds().getHeight();

        // Fond sombre
        StackPane root = new StackPane();
        root.setStyle("-fx-background-color: linear-gradient(to bottom, #0a1a0a, #1a3a1a, #0d2a0d);");
        root.setPrefSize(screenWidth, screenHeight);

        // Image de fond floue
        try {
            Image bg = new Image(getClass().getResource("/Images/2.png").toExternalForm());
            ImageView bgView = new ImageView(bg);
            bgView.setFitWidth(screenWidth);
            bgView.setPreserveRatio(false);
            bgView.setOpacity(0.10);
            bgView.setEffect(new GaussianBlur(10));
            root.getChildren().add(bgView);
        } catch (Exception ignored) {}

        // === TITRE ===
        Label titre = new Label("\uD83D\uDCD6  RÈGLES DU JEU");
        titre.setStyle(
            "-fx-font-size: 58px;" +
            "-fx-font-family: 'Arial Black';" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #FFD700;"
        );
        DropShadow glow = new DropShadow();
        glow.setColor(Color.web("#FFD700", 0.75));
        glow.setRadius(28); glow.setSpread(0.15);
        titre.setEffect(glow);

        Rectangle titleLine = new Rectangle(340, 3);
        titleLine.setFill(new LinearGradient(0, 0, 1, 0, true, CycleMethod.NO_CYCLE,
            new Stop(0, Color.TRANSPARENT),
            new Stop(0.5, Color.web("#FFD700")),
            new Stop(1, Color.TRANSPARENT)
        ));

        VBox titleBox = new VBox(10, titre, titleLine);
        titleBox.setAlignment(Pos.CENTER);

        // === RÈGLES ===
        String[][] rules = {
            {"\uD83C\uDFAE", "Déplacement",   "Utilise les flèches ou ZQSD pour bouger la grenouille."},
            {"\uD83D\uDE97", "Danger",         "Évite les voitures sur la route — un contact = défaite."},
            {"\uD83C\uDFC1", "Objectif",       "Traverse toutes les lignes et atteins la zone d'arrivée."},
            {"\uD83C\uDFC6", "Victoire",       "Atteins la ligne du haut pour gagner !"},
            {"\u23F8",       "Pause / Menu",   "Appuie sur ESC pour revenir au menu."}
        };

        VBox rulesCard = new VBox(16);
        rulesCard.setMaxWidth(640);
        rulesCard.setAlignment(Pos.TOP_LEFT);
        rulesCard.setPadding(new Insets(38, 48, 38, 48));
        rulesCard.setStyle(
            "-fx-background-color: rgba(255,255,255,0.05);" +
            "-fx-background-radius: 30;" +
            "-fx-border-radius: 30;" +
            "-fx-border-color: rgba(255,215,0,0.45);" +
            "-fx-border-width: 2;" +
            "-fx-effect: dropshadow(gaussian, rgba(255,215,0,0.25), 40, 0.05, 0, 0);"
        );

        for (String[] rule : rules) {
            HBox row = new HBox(18);
            row.setAlignment(Pos.CENTER_LEFT);
            row.setStyle(
                "-fx-background-color: rgba(0,0,0,0.22);" +
                "-fx-background-radius: 16;" +
                "-fx-padding: 14 20;"
            );

            Label icon = new Label(rule[0]);
            icon.setStyle("-fx-font-size: 28px;");
            icon.setMinWidth(42);

            VBox textBox = new VBox(3);
            Label name = new Label(rule[1]);
            name.setStyle(
                "-fx-font-size: 16px;" +
                "-fx-font-family: 'Arial Black';" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: #FFD700;"
            );
            Label desc = new Label(rule[2]);
            desc.setStyle(
                "-fx-font-size: 14px;" +
                "-fx-font-family: 'Arial';" +
                "-fx-text-fill: rgba(255,255,255,0.80);" +
                "-fx-wrap-text: true;"
            );
            desc.setMaxWidth(500);
            textBox.getChildren().addAll(name, desc);

            row.getChildren().addAll(icon, textBox);
            rulesCard.getChildren().add(row);
        }

        // === BOUTON RETOUR ===
        retour = new Button("\u2190  RETOUR AU MENU");
        retour.setStyle(
            "-fx-font-size: 20px;" +
            "-fx-font-family: 'Arial Black';" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #1a1a1a;" +
            "-fx-background-color: linear-gradient(to bottom right, #FFD700, #FFC107, #FF8F00);" +
            "-fx-background-radius: 30;" +
            "-fx-padding: 14 55;" +
            "-fx-cursor: hand;" +
            "-fx-effect: dropshadow(gaussian, rgba(255,193,7,0.65), 18, 0.2, 0, 3);"
        );
        retour.setOnMouseEntered(e -> retour.setStyle(
            "-fx-font-size: 20px;" +
            "-fx-font-family: 'Arial Black';" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #000;" +
            "-fx-background-color: linear-gradient(to bottom right, #FFF176, #FFD700, #FFA000);" +
            "-fx-background-radius: 30;" +
            "-fx-padding: 14 55;" +
            "-fx-cursor: hand;" +
            "-fx-effect: dropshadow(gaussian, rgba(255,215,0,0.9), 26, 0.3, 0, 5);"
        ));
        retour.setOnMouseExited(e -> retour.setStyle(
            "-fx-font-size: 20px;" +
            "-fx-font-family: 'Arial Black';" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #1a1a1a;" +
            "-fx-background-color: linear-gradient(to bottom right, #FFD700, #FFC107, #FF8F00);" +
            "-fx-background-radius: 30;" +
            "-fx-padding: 14 55;" +
            "-fx-cursor: hand;" +
            "-fx-effect: dropshadow(gaussian, rgba(255,193,7,0.65), 18, 0.2, 0, 3);"
        ));
        retour.setOnAction(e -> {
            AudioManager.playClick();
            ViewManager.showMenu(stage);
        });

        // === ASSEMBLAGE ===
        VBox mainContent = new VBox(40, titleBox, rulesCard, retour);
        mainContent.setAlignment(Pos.TOP_CENTER);
        mainContent.setPadding(new Insets(55, 30, 40, 30));

        // Animation entrée
        FadeTransition fadeIn = new FadeTransition(Duration.millis(500), mainContent);
        fadeIn.setFromValue(0); fadeIn.setToValue(1); fadeIn.play();
        TranslateTransition slideIn = new TranslateTransition(Duration.millis(400), mainContent);
        slideIn.setFromY(30); slideIn.setToY(0); slideIn.play();

        root.getChildren().add(mainContent);

        this.scene = new Scene(root, screenWidth, screenHeight);
        applyStyle();
    }

    private void applyStyle() {
        try {
            java.net.URL css = getClass().getResource("/ressources/style.css");
            if (css != null) scene.getStylesheets().add(css.toExternalForm());
        } catch (Exception ignored) {}
    }

    public Scene getScene() { return scene; }
}
