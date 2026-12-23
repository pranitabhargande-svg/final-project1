
package src.com.parkandshop.view;

import java.io.File;

import javafx.animation.FadeTransition;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import javafx.util.Duration;

public class Splash extends Application {

    private static final String IMAGE_PATH =
            "D:/Project/ParkAndShop/assets/images/splash-bg.png";

    @Override
    public void start(Stage stage) {
        showScreen(stage);
    }

    public static void showScreen(Stage stage) {

        ImageView background = new ImageView();
        File imageFile = new File(IMAGE_PATH);

        if (imageFile.exists()) {
            Image image = new Image(imageFile.toURI().toString());
            background.setImage(image);
        } else {
            System.out.println("Image not found: " + IMAGE_PATH);
        }

        background.setPreserveRatio(false);
        background.setSmooth(true);

        StackPane root = new StackPane();
        root.setStyle("-fx-background-color: MidnightBlue;");

        background.fitWidthProperty().bind(root.widthProperty());
        background.fitHeightProperty().bind(root.heightProperty());

        root.getChildren().add(background);

        StackPane overlay = new StackPane();
        overlay.setStyle("-fx-background-color: DarkSlateBlue;");
        overlay.setOpacity(0.35);
        overlay.setMouseTransparent(true);

        root.getChildren().add(overlay);

        /*Label title = new Label("PARKPILOT");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 30));
        title.setTextFill(Color.WHITE); */

        Label message = new Label(
                "Preparing your smart parking experience..."
        );
        message.setFont(Font.font("Arial", 14));
        message.setTextFill(Color.WHITE);

        ProgressBar progressBar = new ProgressBar(0);
        progressBar.setPrefWidth(320);
        progressBar.setMaxWidth(320);
        progressBar.setPrefHeight(10);
        progressBar.setStyle("-fx-accent: DeepSkyBlue;");

        Label percentage = new Label("0%");
        percentage.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        percentage.setTextFill(Color.WHITE);

        VBox loadingBox = new VBox(
                12, message, progressBar, percentage
        );

        loadingBox.setAlignment(Pos.CENTER);
        loadingBox.setMaxWidth(430);
        loadingBox.setMaxHeight(150);

        StackPane.setAlignment(loadingBox, Pos.BOTTOM_CENTER);
        StackPane.setMargin(
                loadingBox,
                new Insets(0, 0, 35, 0)
        );

        root.getChildren().add(loadingBox);

        Scene scene = new Scene(root, 1000, 650);

        stage.setTitle("ParkPilot - Smart Parking Finder");
        stage.setResizable(true);
        stage.setFullScreen(false);
        stage.setScene(scene);
        stage.setMaximized(true);
        stage.show();

        root.setOpacity(0);

        FadeTransition fade = new FadeTransition(
                Duration.millis(800), root
        );
        fade.setFromValue(0);
        fade.setToValue(1);
        fade.play();

        Timeline timeline = new Timeline(
                new KeyFrame(Duration.millis(50), event -> {

                    double value = Math.min(
                            1.0,
                            progressBar.getProgress() + 0.01
                    );

                    progressBar.setProgress(value);

                    percentage.setText(
                            (int) Math.round(value * 100) + "%"
                    );
                })
        );

        timeline.setCycleCount(100);

        timeline.setOnFinished(event -> {
            System.out.println("Splash loading completed!");
            RoleSelection.show(stage);
        });

        timeline.play();
    }

}
