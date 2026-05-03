package vue;

import javafx.animation.*;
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

public class GameOverView {

    private Scene scene;
    private Button retryButton;
    private Button menuButton;

    public GameOverView(Stage stage, int score, boolean isWin) {

        double screenWidth  = Screen.getPrimary().getBounds().getWidth();
        double screenHeight = Screen.getPrimary().getBounds().getHeight();

        // =========================================================
        //  FOND : image de fond + overlay de couleur
        // =========================================================
        StackPane root = new StackPane();
        root.setPrefSize(screenWidth, screenHeight);

        // Gradient de fond selon win/loose
        String bgGradient = isWin
            ? "linear-gradient(to bottom, #0a1f0a, #0d3d10, #1a5c1a, #0a2a0a)"
            : "linear-gradient(to bottom, #1a0a0a, #3d0d0d, #5c1a1a, #2a0a0a)";
        root.setStyle("-fx-background-color: " + bgGradient + ";");

        // Image de fond floue
        String imageName = isWin ? "youwin.jpg" : "youlose.jpg";
        try {
            java.net.URL imgUrl = getClass().getResource("/Images/" + imageName);
            if (imgUrl != null) {
                ImageView bg = new ImageView(new Image(imgUrl.toExternalForm()));
                bg.setFitWidth(screenWidth);
                bg.setFitHeight(screenHeight);
                bg.setPreserveRatio(false);
                bg.setOpacity(0.18);
                bg.setEffect(new GaussianBlur(6));
                root.getChildren().add(bg);
            }
        } catch (Exception e) {
            System.out.println("Image non trouvee : " + e.getMessage());
        }

        // =========================================================
        //  CARTE CENTRALE GLASSMORPHISM
        // =========================================================
        VBox card = new VBox(32);
        card.setAlignment(Pos.CENTER);
        card.setPadding(new Insets(55, 65, 55, 65));
        card.setMaxWidth(560);

        // Couleurs selon win/loose
        String accentColor  = isWin ? "#FFD700" : "#FF4444";
        String accentColor2 = isWin ? "#FFA000" : "#CC0000";
        String glowColor    = isWin ? "rgba(255,215,0,0.35)" : "rgba(255,50,50,0.35)";
        String borderColor  = isWin ? "rgba(255,215,0,0.55)" : "rgba(255,60,60,0.55)";

        card.setStyle(
            "-fx-background-color: rgba(255,255,255,0.06);" +
            "-fx-background-radius: 36;" +
            "-fx-border-radius: 36;" +
            "-fx-border-color: " + borderColor + ";" +
            "-fx-border-width: 2;" +
            "-fx-effect: dropshadow(gaussian, " + glowColor + ", 50, 0.08, 0, 0);"
        );

        // =========================================================
        //  EMOJI GÉANT animé
        // =========================================================
        String emoji = isWin ? "\uD83C\uDFC6" : "\uD83D\uDC80";
        Label emojiLabel = new Label(emoji);
        emojiLabel.setStyle("-fx-font-size: 96px;");
        ScaleTransition pulse = new ScaleTransition(Duration.millis(900), emojiLabel);
        pulse.setFromX(1.0); pulse.setToX(1.12);
        pulse.setFromY(1.0); pulse.setToY(1.12);
        pulse.setAutoReverse(true);
        pulse.setCycleCount(Animation.INDEFINITE);
        pulse.play();

        // =========================================================
        //  TITRE WIN / LOOSE
        // =========================================================
        String titleText = isWin ? "VICTOIRE !" : "GAME OVER";
        Label titleLabel = new Label(titleText);
        titleLabel.setStyle(
            "-fx-font-size: 72px;" +
            "-fx-font-family: 'Arial Black';" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: " + accentColor + ";"
        );
        DropShadow titleGlow = new DropShadow();
        titleGlow.setColor(Color.web(accentColor, 0.85));
        titleGlow.setRadius(35);
        titleGlow.setSpread(0.2);
        titleLabel.setEffect(titleGlow);

        // Ligne décorative
        Rectangle line = new Rectangle(300, 3);
        line.setFill(new LinearGradient(0, 0, 1, 0, true, CycleMethod.NO_CYCLE,
            new Stop(0, Color.TRANSPARENT),
            new Stop(0.5, Color.web(accentColor)),
            new Stop(1, Color.TRANSPARENT)
        ));

        // Sous-titre
        String subtitle = isWin
            ? "Bravo, tu as atteint l'arrivée !"
            : "La route a eu raison de toi...";
        Label subtitleLabel = new Label(subtitle);
        subtitleLabel.setStyle(
            "-fx-font-size: 18px;" +
            "-fx-font-family: 'Arial';" +
            "-fx-text-fill: rgba(255,255,255,0.75);" +
            "-fx-font-style: italic;"
        );

        // =========================================================
        //  SCORE AFFICHÉ
        // =========================================================
        VBox scoreBox = new VBox(6);
        scoreBox.setAlignment(Pos.CENTER);
        scoreBox.setStyle(
            "-fx-background-color: rgba(0,0,0,0.35);" +
            "-fx-background-radius: 18;" +
            "-fx-border-radius: 18;" +
            "-fx-border-color: " + borderColor + ";" +
            "-fx-border-width: 1.5;" +
            "-fx-padding: 16 36;"
        );

        Label scoreTitleLabel = new Label("VOTRE SCORE");
        scoreTitleLabel.setStyle(
            "-fx-font-size: 13px;" +
            "-fx-font-family: 'Arial';" +
            "-fx-text-fill: rgba(255,255,255,0.55);" +
            "-fx-letter-spacing: 3;"
        );

        Label scoreValueLabel = new Label(String.valueOf(score));
        scoreValueLabel.setStyle(
            "-fx-font-size: 52px;" +
            "-fx-font-family: 'Arial Black';" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: " + accentColor + ";" +
            "-fx-effect: dropshadow(gaussian, " + glowColor + ", 14, 0.2, 0, 2);"
        );

        // Animation compteur score
        animateScore(scoreValueLabel, score);

        scoreBox.getChildren().addAll(scoreTitleLabel, scoreValueLabel);

        // =========================================================
        //  BOUTONS
        // =========================================================
        retryButton = buildActionButton(
            "\uD83D\uDD04  REJOUER",
            accentColor, accentColor2, glowColor
        );
        menuButton = buildActionButton(
            "\uD83C\uDFE0  MENU PRINCIPAL",
            "#AAAAAA", "#666666", "rgba(150,150,150,0.3)"
        );
        menuButton.setStyle(
            menuButton.getStyle() +
            "-fx-text-fill: #EEEEEE;"
        );

        retryButton.setOnAction(e -> {
            animateButtonClick(retryButton, () -> {
                AudioManager.stop();
                ViewManager.showGameView(stage);
            });
        });
        menuButton.setOnAction(e -> {
            animateButtonClick(menuButton, () -> {
                AudioManager.stop();
                ViewManager.showMenuView(stage);
            });
        });

        HBox buttonRow = new HBox(22, retryButton, menuButton);
        buttonRow.setAlignment(Pos.CENTER);

        // =========================================================
        //  ASSEMBLAGE CARTE
        // =========================================================
        card.getChildren().addAll(emojiLabel, titleLabel, line, subtitleLabel, scoreBox, buttonRow);

        // Animation entrée
        FadeTransition fadeCard = new FadeTransition(Duration.millis(600), card);
        fadeCard.setFromValue(0); fadeCard.setToValue(1); fadeCard.play();
        TranslateTransition slideCard = new TranslateTransition(Duration.millis(500), card);
        slideCard.setFromY(40); slideCard.setToY(0); slideCard.play();

        root.getChildren().add(card);

        scene = new Scene(root, screenWidth, screenHeight);
        applyStyle();
    }

    private Button buildActionButton(String text, String color1, String color2, String glow) {
        Button btn = new Button(text);
        String base =
            "-fx-font-size: 17px;" +
            "-fx-font-family: 'Arial Black';" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #1a1a1a;" +
            "-fx-background-color: linear-gradient(to bottom right, " + color1 + ", " + color2 + ");" +
            "-fx-background-radius: 26;" +
            "-fx-padding: 14 36;" +
            "-fx-cursor: hand;" +
            "-fx-effect: dropshadow(gaussian, " + glow + ", 16, 0.2, 0, 3);";
        btn.setStyle(base);
        btn.setOnMouseEntered(e -> btn.setStyle(base +
            "-fx-scale-x: 1.04; -fx-scale-y: 1.04;"));
        btn.setOnMouseExited(e -> btn.setStyle(base));
        return btn;
    }

    private void animateButtonClick(Button btn, Runnable action) {
        ScaleTransition st = new ScaleTransition(Duration.millis(100), btn);
        st.setToX(0.9); st.setToY(0.9);
        st.setAutoReverse(true); st.setCycleCount(2);
        st.setOnFinished(e -> action.run());
        st.play();
    }

    /** Anime le score de 0 vers la valeur finale */
    private void animateScore(Label label, int target) {
        int[] current = {0};
        int step = Math.max(1, target / 40);
        Timeline tl = new Timeline();
        tl.getKeyFrames().add(new KeyFrame(Duration.millis(30), e -> {
            current[0] = Math.min(current[0] + step, target);
            label.setText(String.valueOf(current[0]));
        }));
        tl.setCycleCount(target / step + 1);
        tl.play();
    }

    private void applyStyle() {
        try {
            java.net.URL cssUrl = getClass().getResource("/style.css");
            if (cssUrl != null) {
                scene.getStylesheets().add(cssUrl.toExternalForm());
            }
        } catch (Exception e) {
            System.out.println("Erreur CSS : " + e.getMessage());
        }
    }

    public Scene getScene()         { return scene; }
    public Button getRetryButton()  { return retryButton; }
    public Button getMenuButton()   { return menuButton; }
}
