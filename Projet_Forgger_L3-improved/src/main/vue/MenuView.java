package vue;

import javafx.animation.FadeTransition;
import javafx.animation.ScaleTransition;
import javafx.animation.SequentialTransition;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Screen;
import javafx.stage.Stage;
import javafx.util.Duration;

public class MenuView {

    private final Stage stage;
    private final BorderPane root;
    private final Scene scene;

    private Button startBtn;
    private Button rulesBtn;
    private Button settingsBtn;
    private Button quitBtn;

    public MenuView(Stage stage) {
        this.stage = stage;
        this.root = new BorderPane();

        double screenWidth  = Screen.getPrimary().getBounds().getWidth();
        double screenHeight = Screen.getPrimary().getBounds().getHeight();
        this.scene = new Scene(root, screenWidth, screenHeight);

        root.setStyle("-fx-background-color: linear-gradient(to bottom, #90EE90, yellow, #006400);");
        root.setEffect(AudioManager.getGlobalColorAdjust());

        setupContent();
        applyStyle();
        AudioManager.playGameMusic();
    }

    private void setupContent() {

        // Image de fond
        Image backgroundImage = new Image(
                getClass().getResource("/Images/2.png").toExternalForm());
        ImageView backgroundView = new ImageView(backgroundImage);
        backgroundView.setFitWidth(800);
        backgroundView.setPreserveRatio(true);

        // Logo
        Image logoImage = new Image(
                getClass().getResource("/Images/1.png").toExternalForm());
        ImageView logo = new ImageView(logoImage);
        logo.setFitWidth(250);
        logo.setPreserveRatio(true);

        // Boutons — PAS de setOnAction ici, le Controller s'en charge
        startBtn    = new Button("Start Game");
        rulesBtn    = new Button("Rules");
        settingsBtn = new Button("Settings");
        quitBtn     = new Button("Quit");

        startBtn.getStyleClass().add("menu-button");
        rulesBtn.getStyleClass().add("menu-button");
        settingsBtn.getStyleClass().add("menu-button");
        quitBtn.getStyleClass().add("menu-button");

        // Animation visuelle au clic (sans bloquer la navigation)
        startBtn.setOnAction(e    -> playButtonAnimation(startBtn,    () -> {}));
        rulesBtn.setOnAction(e    -> playButtonAnimation(rulesBtn,    () -> {}));
        settingsBtn.setOnAction(e -> playButtonAnimation(settingsBtn, () -> {}));
        quitBtn.setOnAction(e     -> playButtonAnimation(quitBtn,     () -> {}));

        VBox box = new VBox(40, logo, startBtn, rulesBtn, settingsBtn, quitBtn);
        box.setAlignment(Pos.CENTER);

        StackPane stack = new StackPane(backgroundView, box);
        root.setCenter(stack);
    }

    private void applyStyle() {
        scene.getStylesheets().add(
                getClass().getResource("/style.css").toExternalForm());
    }

    // Getters pour le Controller
    public Button getStartButton()    { return startBtn; }
    public Button getRulesButton()    { return rulesBtn; }
    public Button getSettingsButton() { return settingsBtn; }
    public Button getQuitButton()     { return quitBtn; }
    public Scene getScene()           { return scene; }

    private void playButtonAnimation(Button button, Runnable action) {
        ScaleTransition scaleUp = new ScaleTransition(Duration.millis(100), button);
        scaleUp.setToX(1.15); scaleUp.setToY(1.15);

        ScaleTransition scaleDown = new ScaleTransition(Duration.millis(100), button);
        scaleDown.setToX(1.0); scaleDown.setToY(1.0);

        FadeTransition fade = new FadeTransition(Duration.millis(200), button);
        fade.setFromValue(1.0); fade.setToValue(0.8);
        fade.setAutoReverse(true); fade.setCycleCount(1);

        SequentialTransition transition = new SequentialTransition(scaleUp, scaleDown, fade);
        transition.setOnFinished(e -> action.run());
        transition.play();
    }
}
