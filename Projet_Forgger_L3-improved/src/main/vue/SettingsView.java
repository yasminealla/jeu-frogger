package vue;

import javafx.animation.FadeTransition;
import javafx.animation.ScaleTransition;
import javafx.animation.TranslateTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.effect.DropShadow;
import javafx.scene.effect.GaussianBlur;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;
import javafx.scene.paint.CycleMethod;
import javafx.scene.shape.Rectangle;
import javafx.stage.Screen;
import javafx.stage.Stage;
import javafx.util.Duration;

public class SettingsView {

    private final Stage stage;
    private final BorderPane root;
    private final Scene scene;

    public SettingsView(Stage stage) {
        this.stage = stage;
        this.root = new BorderPane();

        double screenWidth = Screen.getPrimary().getBounds().getWidth();
        double screenHeight = Screen.getPrimary().getBounds().getHeight();
        this.scene = new Scene(root, screenWidth, screenHeight);

        root.setStyle(
            "-fx-background-color: linear-gradient(to bottom, #0a1a0a, #1a3a1a, #0d2a0d);"
        );
        root.setEffect(AudioManager.getGlobalColorAdjust());

        setupContent();
        applyStyle();
    }

    private void setupContent() {

        // Image de fond floutee
        Image backgroundImage = new Image(
                getClass().getResource("/ressources/Images/2.png").toExternalForm()
        );
        ImageView backgroundView = new ImageView(backgroundImage);
        backgroundView.setFitWidth(900);
        backgroundView.setPreserveRatio(true);
        backgroundView.setOpacity(0.12);
        backgroundView.setEffect(new GaussianBlur(10));

        // TITRE
        Label titleLabel = new Label("\u2699 PARAMETRES");
        titleLabel.setStyle(
            "-fx-font-size: 62px;" +
            "-fx-font-family: 'Arial Black';" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #FFD700;"
        );
        DropShadow titleGlow = new DropShadow();
        titleGlow.setColor(Color.web("#FFD700", 0.8));
        titleGlow.setRadius(30);
        titleGlow.setSpread(0.15);
        titleLabel.setEffect(titleGlow);

        // Ligne decorative sous titre
        Rectangle titleLine = new Rectangle(340, 3);
        titleLine.setFill(new LinearGradient(0, 0, 1, 0, true, CycleMethod.NO_CYCLE,
            new Stop(0, Color.TRANSPARENT),
            new Stop(0.5, Color.web("#FFD700")),
            new Stop(1, Color.TRANSPARENT)
        ));
        VBox titleBox = new VBox(10, titleLabel, titleLine);
        titleBox.setAlignment(Pos.CENTER);

        // CARTE PRINCIPALE
        VBox settingsContainer = new VBox(28);
        settingsContainer.setMaxWidth(600);
        settingsContainer.setAlignment(Pos.TOP_CENTER);
        settingsContainer.setPadding(new Insets(40, 45, 40, 45));
        settingsContainer.setStyle(
            "-fx-background-color: rgba(255,255,255,0.05);" +
            "-fx-background-radius: 32;" +
            "-fx-border-radius: 32;" +
            "-fx-border-color: rgba(255,215,0,0.50);" +
            "-fx-border-width: 2;" +
            "-fx-effect: dropshadow(gaussian, rgba(255,215,0,0.30), 40, 0.05, 0, 0);"
        );

        // SECTION VOLUME
        VBox volumeSection = buildSection("VOLUME", "\uD83D\uDD0A", 0, 100, 50, "50%",
            (slider, valueLabel) ->
                slider.valueProperty().addListener((obs, o, n) -> {
                    valueLabel.setText(String.format("%.0f%%", n.doubleValue()));
                    AudioManager.setVolume(n.doubleValue() / 100.0);
                })
        );

        // SECTION LUMINOSITE
        double curBright = AudioManager.getBrightness();
        int initPct = (int)(curBright * 50 + 50);
        VBox brightnessSection = buildSection("LUMINOSITE", "\u2600", -1, 1, curBright, initPct + "%",
            (slider, valueLabel) ->
                slider.valueProperty().addListener((obs, o, n) -> {
                    int pct = (int)(n.doubleValue() * 50 + 50);
                    valueLabel.setText(pct + "%");
                    AudioManager.setBrightness(n.doubleValue());
                })
        );

        settingsContainer.getChildren().addAll(volumeSection, brightnessSection);

        // BOUTON RETOUR
        String btnBaseStyle =
            "-fx-font-size: 20px;" +
            "-fx-font-family: 'Arial Black';" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #1a1a1a;" +
            "-fx-background-color: linear-gradient(to bottom right, #FFD700, #FFC107, #FF8F00);" +
            "-fx-background-radius: 30;" +
            "-fx-padding: 14 55;" +
            "-fx-cursor: hand;" +
            "-fx-effect: dropshadow(gaussian, rgba(255,193,7,0.65), 18, 0.2, 0, 3);";
        String btnHoverStyle =
            "-fx-font-size: 20px;" +
            "-fx-font-family: 'Arial Black';" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #000;" +
            "-fx-background-color: linear-gradient(to bottom right, #FFF176, #FFD700, #FFA000);" +
            "-fx-background-radius: 30;" +
            "-fx-padding: 14 55;" +
            "-fx-cursor: hand;" +
            "-fx-effect: dropshadow(gaussian, rgba(255,215,0,0.9), 26, 0.3, 0, 5);";

        Button backBtn = new Button("\u2190  RETOUR AU MENU");
        backBtn.setStyle(btnBaseStyle);
        backBtn.setOnMouseEntered(e -> backBtn.setStyle(btnHoverStyle));
        backBtn.setOnMouseExited(e -> backBtn.setStyle(btnBaseStyle));
        backBtn.setOnAction(e -> {
            ScaleTransition st = new ScaleTransition(Duration.millis(110), backBtn);
            st.setToX(0.92); st.setToY(0.92);
            st.setAutoReverse(true); st.setCycleCount(2);
            st.setOnFinished(ev -> ViewManager.showMenuView(stage));
            st.play();
        });

        // Animation d'entree
        FadeTransition fadeIn = new FadeTransition(Duration.millis(500), settingsContainer);
        fadeIn.setFromValue(0); fadeIn.setToValue(1); fadeIn.play();
        TranslateTransition slideIn = new TranslateTransition(Duration.millis(400), settingsContainer);
        slideIn.setFromY(28); slideIn.setToY(0); slideIn.play();

        VBox mainContent = new VBox(48, titleBox, settingsContainer, backBtn);
        mainContent.setPadding(new Insets(55, 30, 40, 30));
        mainContent.setAlignment(Pos.TOP_CENTER);

        StackPane stack = new StackPane(backgroundView, mainContent);
        root.setCenter(stack);
    }

    private VBox buildSection(String name, String icon, double min, double max, double init,
                               String initDisplay, SliderListener listener) {
        Label sectionLabel = new Label(icon + "  " + name);
        sectionLabel.setStyle(
            "-fx-font-size: 24px;" +
            "-fx-font-family: 'Arial Black';" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #FFD700;" +
            "-fx-effect: dropshadow(gaussian, rgba(255,215,0,0.45), 8, 0, 0, 2);"
        );

        Slider slider = new Slider(min, max, init);
        slider.setPrefWidth(360);
        slider.setStyle("-fx-accent: #FFD700; -fx-background-color: transparent; -fx-padding: 6;");

        Label valueLabel = new Label(initDisplay);
        valueLabel.setStyle(
            "-fx-font-size: 22px;" +
            "-fx-font-family: 'Arial Black';" +
            "-fx-text-fill: #FFD700;" +
            "-fx-min-width: 72;" +
            "-fx-alignment: center;" +
            "-fx-effect: dropshadow(gaussian, rgba(255,215,0,0.4), 6, 0, 0, 1);"
        );

        listener.attach(slider, valueLabel);

        HBox sliderRow = new HBox(18, slider, valueLabel);
        sliderRow.setAlignment(Pos.CENTER_LEFT);
        sliderRow.setStyle(
            "-fx-background-color: rgba(0,0,0,0.32);" +
            "-fx-background-radius: 14;" +
            "-fx-padding: 12 18;"
        );

        VBox section = new VBox(12, sectionLabel, sliderRow);
        section.setAlignment(Pos.TOP_LEFT);
        section.setStyle(
            "-fx-background-color: rgba(0,0,0,0.22);" +
            "-fx-background-radius: 20;" +
            "-fx-border-radius: 20;" +
            "-fx-border-color: rgba(255,215,0,0.32);" +
            "-fx-border-width: 1.5;" +
            "-fx-padding: 20 22;" +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.45), 12, 0.1, 0, 3);"
        );
        return section;
    }

    @FunctionalInterface
    interface SliderListener {
        void attach(Slider slider, Label valueLabel);
    }

    private void applyStyle() {
        scene.getStylesheets().add(
                getClass().getResource("/ressources/style.css").toExternalForm()
        );
    }

    public Scene getScene() { return scene; }
}
