
/* 
package src.com.parkandshop.view.user;

import java.io.File;

import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.geometry.Rectangle2D;
import javafx.scene.Cursor;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Screen;
import javafx.stage.Stage;

import src.com.parkandshop.view.admin.AdminLogin;

public class RoleSelection {

    private static final String IMAGE_FOLDER =
            "D:/Project/ParkAndShop/assets/images/";

    public static void show(Stage stage) {

        StackPane root = new StackPane();
        root.setStyle("-fx-background-color: #06172b;");

        ImageView background = new ImageView();
        File bgFile = new File(IMAGE_FOLDER + "role-bg.png");

        if (bgFile.exists()) {
            background.setImage(
                    new Image(bgFile.toURI().toString())
            );
        } else {
            System.out.println(
                    "Background image not found: "
                    + bgFile.getAbsolutePath()
            );
        }

        background.setPreserveRatio(false);
        background.setSmooth(true);
        background.setMouseTransparent(true);

        background.fitWidthProperty().bind(root.widthProperty());
        background.fitHeightProperty().bind(root.heightProperty());

        StackPane overlay = new StackPane();
        overlay.setStyle(
                "-fx-background-color: rgba(3, 12, 25, 0.18);"
        );
        overlay.setMouseTransparent(true);

        VBox roleCards = new VBox(16);
        roleCards.setAlignment(Pos.CENTER);
        roleCards.setMaxWidth(590);
        roleCards.setPrefWidth(590);

        HBox userCard = createRoleCard(
                "User",
                "Find Parking, Shop &\nManage Bookings",
                "user-icon.jpg",
                "#E3F5FF",
                "#4DD8FF",
                "#9BEAFF",
                () -> openUserLogin(stage)
        );

        HBox adminCard = createRoleCard(
                "Admin",
                "Manage Users, Parking Locations\n& Platform Activity",
                "admin-icon.jpg",
                "#FFF0DB",
                "#FFAE32",
                "#FFD18A",
                () -> openAdminLogin(stage)
        );

        HBox ownerCard = createRoleCard(
                "Owner",
                "List Your Parking, Update Slots\n& Manage Bookings",
                "owner-icon.jpg",
                "#DFFFF1",
                "#35DDAA",
                "#91F5D0",
                () -> showMessage(
                        stage,
                        "Owner",
                        "Parking owner login will be connected here."
                )
        );

        roleCards.getChildren().addAll(
                userCard,
                adminCard,
                ownerCard
        );

        HBox content = new HBox();
        content.setAlignment(Pos.CENTER_RIGHT);
        content.setPadding(new Insets(20, 35, 20, 20));

        Region leftSpace = new Region();
        HBox.setHgrow(leftSpace, Priority.ALWAYS);

        content.getChildren().addAll(leftSpace, roleCards);

        root.getChildren().addAll(
                background,
                overlay,
                content
        );

        StackPane.setAlignment(content, Pos.CENTER);

        Scene scene = new Scene(root);

        stage.setTitle("ParkPilot - Select Your Role");
        stage.setScene(scene);
        stage.setResizable(true);
        stage.setFullScreen(false);

        Rectangle2D bounds =
                Screen.getPrimary().getVisualBounds();

        stage.setX(bounds.getMinX());
        stage.setY(bounds.getMinY());
        stage.setWidth(bounds.getWidth());
        stage.setHeight(bounds.getHeight());

        stage.show();

        Platform.runLater(() -> {
            stage.setMaximized(true);
            stage.toFront();
        });
    }

    private static HBox createRoleCard(
            String title,
            String description,
            String imageName,
            String cardColor,
            String accentColor,
            String glowColor,
            Runnable action) {

        HBox card = new HBox(18);
        card.setAlignment(Pos.CENTER_LEFT);
        card.setPadding(new Insets(14));

        card.setPrefWidth(590);
        card.setMinWidth(520);
        card.setMaxWidth(590);

        card.setPrefHeight(155);
        card.setMinHeight(145);
        card.setMaxHeight(155);

        card.setCursor(Cursor.HAND);
        card.setPickOnBounds(true);

        StackPane imageBox = new StackPane();
        imageBox.setAlignment(Pos.CENTER);
        imageBox.setPrefSize(102, 102);
        imageBox.setMinSize(102, 102);
        imageBox.setMaxSize(102, 102);

        imageBox.setStyle(
                "-fx-background-color: rgba(255,255,255,0.96);" +
                "-fx-background-radius: 20;"
        );
        imageBox.setMouseTransparent(true);

        ImageView roleImage = new ImageView();
        File iconFile = new File(IMAGE_FOLDER + imageName);

        if (iconFile.exists()) {
            roleImage.setImage(
                    new Image(iconFile.toURI().toString())
            );
        } else {
            System.out.println(
                    "Role icon not found: "
                    + iconFile.getAbsolutePath()
            );
        }

        roleImage.setFitWidth(92);
        roleImage.setFitHeight(92);
        roleImage.setPreserveRatio(true);
        roleImage.setSmooth(true);
        roleImage.setMouseTransparent(true);

        imageBox.getChildren().add(roleImage);

        Label titleLabel = new Label(title);
        titleLabel.setFont(
                Font.font("Arial", FontWeight.BOLD, 22)
        );
        titleLabel.setTextFill(Color.web("#071B34"));
        titleLabel.setMouseTransparent(true);

        Label descriptionLabel = new Label(description);
        descriptionLabel.setFont(Font.font("Arial", 12));
        descriptionLabel.setTextFill(Color.web("#183B5B"));
        descriptionLabel.setWrapText(true);
        descriptionLabel.setMaxWidth(Double.MAX_VALUE);
        descriptionLabel.setMouseTransparent(true);

        VBox textBox = new VBox(7);
        textBox.setAlignment(Pos.CENTER_LEFT);
        textBox.getChildren().addAll(
                titleLabel,
                descriptionLabel
        );
        textBox.setMouseTransparent(true);

        HBox.setHgrow(textBox, Priority.ALWAYS);
        textBox.setMinWidth(0);

        Label arrow = new Label("›");
        arrow.setFont(
                Font.font("Arial", FontWeight.BOLD, 36)
        );
        arrow.setTextFill(Color.web("#06223B"));
        arrow.setAlignment(Pos.CENTER);
        arrow.setMinSize(44, 44);
        arrow.setPrefSize(44, 44);
        arrow.setMaxSize(44, 44);

        arrow.setStyle(
                "-fx-background-color: " + accentColor + ";" +
                "-fx-background-radius: 50%;"
        );
        arrow.setMouseTransparent(true);

        String normalStyle =
                "-fx-background-color: " + cardColor + ";" +
                "-fx-background-radius: 28;" +
                "-fx-border-color: " + accentColor + ";" +
                "-fx-border-width: 2;" +
                "-fx-border-radius: 28;" +
                "-fx-effect: dropshadow(gaussian, " +
                glowColor + ", 15, 0.28, 0, 0);";

        String hoverStyle =
                "-fx-background-color: " + cardColor + ";" +
                "-fx-background-radius: 28;" +
                "-fx-border-color: " + accentColor + ";" +
                "-fx-border-width: 2.5;" +
                "-fx-border-radius: 28;" +
                "-fx-effect: dropshadow(gaussian, " +
                glowColor + ", 25, 0.42, 0, 0);";

        card.setStyle(normalStyle);

        card.getChildren().addAll(
                imageBox,
                textBox,
                arrow
        );

        card.setOnMouseEntered(event -> {
            card.setStyle(hoverStyle);
            card.setTranslateX(-3);
        });

        card.setOnMouseExited(event -> {
            card.setStyle(normalStyle);
            card.setTranslateX(0);
        });

        card.setOnMouseClicked(event -> {
            System.out.println(title + " card clicked!");

            try {
                action.run();
            } catch (Exception e) {
                e.printStackTrace();
                showMessage(
                        null,
                        "Navigation Error",
                        e.toString()
                );
            }
        });

        return card;
    }

    private static void openUserLogin(Stage stage) {
        try {
            System.out.println("Opening User Login...");
            UserLogin.show(stage);
        } catch (Exception e) {
            e.printStackTrace();

            showMessage(
                    stage,
                    "Login Error",
                    "Unable to open User Login.\n" + e
            );
        }
    }

    private static void openAdminLogin(Stage stage) {
        try {
            System.out.println("Opening Admin Login...");

            AdminLogin admin = new AdminLogin();
            admin.show(stage);

            System.out.println("Admin Login opened!");
        } catch (Exception e) {
            e.printStackTrace();

            showMessage(
                    stage,
                    "Admin Login Error",
                    "Unable to open Admin Login.\n" + e
            );
        }
    }

    private static void showMessage(
            Stage stage,
            String title,
            String message) {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);

        if (stage != null) {
            alert.initOwner(stage);
        }

        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
*/