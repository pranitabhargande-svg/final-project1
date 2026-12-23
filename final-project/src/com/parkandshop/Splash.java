
package src.com.parkandshop;

import javafx.animation.FadeTransition;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Platform;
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
import src.com.parkandshop.view.RoleSelection;

import java.io.File;

public class Splash {

    private static final String BACKGROUND_IMAGE =
            "D:/Project/ParkAndShop/assets/images/splash-bg.png";

    public static void showScreen(Stage stage) {

       
        ImageView backgroundView = new ImageView();
        File imageFile = new File(BACKGROUND_IMAGE);

        if (imageFile.exists()) {
            Image image = new Image(imageFile.toURI().toString());
            backgroundView.setImage(image);
        } else {
            System.out.println(
                    "Splash image not found: " + BACKGROUND_IMAGE
            );
        }

        backgroundView.setPreserveRatio(false);
        backgroundView.setSmooth(true);

        
        StackPane root = new StackPane();
        root.setStyle("-fx-background-color: #071525;");

        backgroundView.fitWidthProperty().bind(root.widthProperty());
        backgroundView.fitHeightProperty().bind(root.heightProperty());

        root.getChildren().add(backgroundView);

        
        StackPane overlay = new StackPane();
        overlay.setStyle(
                "-fx-background-color: rgba(3, 12, 25, 0.30);"
        );

        root.getChildren().add(overlay);

        
        VBox loadingBox = new VBox(14);
        loadingBox.setAlignment(Pos.CENTER);
        loadingBox.setMaxWidth(430);

        Label title = new Label("PARKPILOT");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 30));
        title.setTextFill(Color.WHITE);

        Label message = new Label(
                "Preparing your smart parking experience..."
        );
        message.setFont(Font.font("Arial", 14));
        message.setTextFill(Color.WHITE);

        ProgressBar progressBar = new ProgressBar(0);
        progressBar.setPrefWidth(320);
        progressBar.setMaxWidth(320);
        progressBar.setPrefHeight(10);
        progressBar.setStyle("-fx-accent: #00D9FF;");

        Label percentage = new Label("0%");
        percentage.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        percentage.setTextFill(Color.WHITE);

        loadingBox.getChildren().addAll(
                title,
                message,
                progressBar,
                percentage
        );

        
        StackPane.setAlignment(loadingBox, Pos.CENTER);
        loadingBox.setTranslateY(220);

        overlay.getChildren().add(loadingBox);

        
        root.setOpacity(0);

        FadeTransition fadeIn =
                new FadeTransition(Duration.millis(800), root);

        fadeIn.setFromValue(0);
        fadeIn.setToValue(1);
        fadeIn.play();

        
        Scene scene = new Scene(root);

        stage.setTitle("ParkPilot - Smart Parking Finder");
        stage.setResizable(true);
        stage.setFullScreen(false);
        stage.setScene(scene);

        
        stage.show();

        Platform.runLater(() -> {
            stage.setMaximized(true);
        });

        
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
            RoleSelection.show(stage);
        });

        timeline.play();
    }
}