
package src.com.parkandshop.view.owner;

import java.io.File;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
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
import javafx.stage.Stage;

public class OwnerLogin {

    public void show(Stage stage) {

        StackPane root = new StackPane();
        root.setStyle("-fx-background-color: #FFF0D9;");

        File bgFile = new File(
                "D:/Project/ParkAndShop/assets/images/owner-login-bg.png"
        );

        if (!bgFile.exists()) {
            bgFile = new File(
                    "D:/Project/ParkAndShop/assets/images/login-bg.png"
            );
        }

        if (bgFile.exists()) {
            ImageView background = new ImageView(
                    new Image(bgFile.toURI().toString())
            );
            background.setPreserveRatio(false);
            background.setMouseTransparent(true);
            background.fitWidthProperty().bind(root.widthProperty());
            background.fitHeightProperty().bind(root.heightProperty());
            root.getChildren().add(background);
        }

        VBox form = new VBox(7);
        form.setAlignment(Pos.TOP_CENTER);
        form.setPadding(new Insets(15, 24, 12, 24));
        form.setPrefSize(420, 590);
        form.setMinSize(420, 590);
        form.setMaxSize(420, 590);

        form.setStyle(
                "-fx-background-color: #FFF0D9;" +
                "-fx-background-radius: 22;" +
                "-fx-border-color: #B99AE8;" +
                "-fx-border-width: 1.5;" +
                "-fx-border-radius: 22;" +
                "-fx-effect: dropshadow(gaussian, rgba(60,30,90,0.20), 16, 0.15, 0, 3);"
        );

        StackPane logoBox = new StackPane();
        logoBox.setPrefSize(60, 40);
        logoBox.setMaxSize(70, 40);

        File logoFile = new File(
                "D:/Project/ParkAndShop/assets/images/parking-logo.png"
        );

        if (logoFile.exists()) {
            ImageView logo = new ImageView(
                    new Image(logoFile.toURI().toString())
            );
            logo.setFitWidth(60);
            logo.setFitHeight(38);
            logo.setPreserveRatio(true);
            logoBox.getChildren().add(logo);
        } else {
            Label logo = new Label("P");
            logo.setFont(Font.font("Arial", FontWeight.BOLD, 27));
            logo.setTextFill(Color.web("#7650A8"));
            logoBox.getChildren().add(logo);
        }

        Label brand = new Label("ParkPilot");
        brand.setFont(Font.font("Arial", FontWeight.BOLD, 22));
        brand.setTextFill(Color.web("#342344"));

        Label tagline = new Label("PARK SMART. SHOP EASY.");
        tagline.setFont(Font.font("Arial", FontWeight.BOLD, 9));
        tagline.setTextFill(Color.web("#7650A8"));

        Label heading = new Label("Owner Login");
        heading.setFont(Font.font("Arial", FontWeight.BOLD, 22));
        heading.setTextFill(Color.web("#342344"));

        Label subtitle = new Label(
                "Manage your parking space and bookings"
        );
        subtitle.setFont(Font.font("Arial", 10));
        subtitle.setTextFill(Color.web("#746B60"));

        Label emailLabel = new Label("Email Address");
        styleLabel(emailLabel);

        TextField email = new TextField();
        email.setPromptText("Enter owner email");
        styleInput(email);

        Label passwordLabel = new Label("Password");
        styleLabel(passwordLabel);

        PasswordField password = new PasswordField();
        password.setPromptText("Enter password");
        styleInput(password);

        TextField visiblePassword = new TextField();
        visiblePassword.setPromptText("Enter password");
        styleInput(visiblePassword);
        visiblePassword.setVisible(false);
        visiblePassword.setManaged(false);

        Button show = new Button("Show");
        show.setCursor(Cursor.HAND);
        show.setFocusTraversable(false);
        show.setStyle(
                "-fx-background-color: transparent;" +
                "-fx-text-fill: #7650A8;" +
                "-fx-font-weight: bold;"
        );

        show.setOnAction(e -> {
            if (password.isVisible()) {
                visiblePassword.setText(password.getText());
                password.setVisible(false);
                password.setManaged(false);
                visiblePassword.setVisible(true);
                visiblePassword.setManaged(true);
                show.setText("Hide");
            } else {
                password.setText(visiblePassword.getText());
                visiblePassword.setVisible(false);
                visiblePassword.setManaged(false);
                password.setVisible(true);
                password.setManaged(true);
                show.setText("Show");
            }
        });

        StackPane passwordStack = new StackPane(
                password, visiblePassword
        );
        passwordStack.setPrefHeight(36);

        StackPane passwordRow = new StackPane(passwordStack, show);
        passwordRow.setAlignment(Pos.CENTER_RIGHT);
        StackPane.setMargin(show, new Insets(0, 9, 0, 0));

        CheckBox remember = new CheckBox("Remember me");
        remember.setFont(Font.font("Arial", 10));
        remember.setTextFill(Color.web("#51465D"));
        remember.setStyle("-fx-accent: #7650A8;");

        Button forgot = new Button("Forgot Password?");
        forgot.setFont(Font.font("Arial", FontWeight.BOLD, 10));
        forgot.setTextFill(Color.web("#7650A8"));
        forgot.setCursor(Cursor.HAND);
        forgot.setStyle("-fx-background-color: transparent;");

        Label message = new Label();
        message.setFont(Font.font("Arial", 10));
        message.setWrapText(true);
        message.setTextFill(Color.web("#B54735"));
        message.setMaxWidth(Double.MAX_VALUE);

        forgot.setOnAction(e ->
                message.setText("Please contact the administrator to reset your password.")
        );

        HBox options = new HBox(5, remember, forgot);
        options.setAlignment(Pos.CENTER_LEFT);
        HBox.setHgrow(remember, Priority.ALWAYS);

        Button login = new Button("LOGIN   →");
        login.setMaxWidth(Double.MAX_VALUE);
        login.setPrefHeight(39);
        login.setFont(Font.font("Arial", FontWeight.BOLD, 12));
        login.setTextFill(Color.WHITE);
        login.setCursor(Cursor.HAND);
        login.setStyle(
                "-fx-background-color: #7650A8;" +
                "-fx-background-radius: 9;" +
                "-fx-font-weight: bold;"
        );

        login.setOnMouseEntered(e -> login.setStyle(
                "-fx-background-color: #603D91;" +
                "-fx-background-radius: 9;" +
                "-fx-font-weight: bold;"
        ));

        login.setOnMouseExited(e -> login.setStyle(
                "-fx-background-color: #7650A8;" +
                "-fx-background-radius: 9;" +
                "-fx-font-weight: bold;"
        ));

        login.setOnAction(e -> {
            if (email.getText().trim().isEmpty()
                    || (password.isVisible()
                    ? password.getText().isEmpty()
                    : visiblePassword.getText().isEmpty())) {
                message.setText("Please enter your email and password.");
            } else if (!email.getText().trim().matches(
                    "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
                message.setText("Please enter a valid email address.");
            } else {
                message.setText(
                        "Details validated. Authentication is not connected yet."
                );
            }
        });

        Label registerText = new Label("Don't have an account?");
        registerText.setFont(Font.font("Arial", 10));
        registerText.setTextFill(Color.web("#746B60"));

        Button register = new Button("Register as Owner");
        register.setFont(Font.font("Arial", FontWeight.BOLD, 10));
        register.setTextFill(Color.web("#7650A8"));
        register.setCursor(Cursor.HAND);
        register.setStyle("-fx-background-color: transparent;");

        register.setOnAction(e -> new OwnerRegister().show(stage));

        HBox registerRow = new HBox(4, registerText, register);
        registerRow.setAlignment(Pos.CENTER);

        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);

        Button backToRole = new Button("← Back to Role Selection");
        backToRole.setFont(Font.font("Arial", FontWeight.BOLD, 10));
        backToRole.setTextFill(Color.web("#7650A8"));
        backToRole.setCursor(Cursor.HAND);
        backToRole.setStyle("-fx-background-color: transparent;");

        backToRole.setOnAction(e ->
                src.com.parkandshop.view.RoleSelection.show(stage)
        );

        form.getChildren().addAll(
                logoBox, brand, tagline, heading, subtitle,
                emailLabel, email, passwordLabel, passwordRow,
                options, login, message, registerRow, spacer, backToRole
        );

        StackPane.setAlignment(form, Pos.CENTER_RIGHT);
        StackPane.setMargin(form, new Insets(12, 45, 12, 12));
        root.getChildren().add(form);

        Scene scene = new Scene(root, 1200, 750);
        stage.setTitle("ParkPilot - Owner Login");
        stage.setScene(scene);
        stage.setMinWidth(950);
        stage.setMinHeight(680);
        stage.setMaximized(true);
        stage.show();
    }

    private void styleLabel(Label label) {
        label.setFont(Font.font("Arial", FontWeight.BOLD, 11));
        label.setTextFill(Color.web("#342344"));
    }

    private void styleInput(TextField field) {
        field.setPrefHeight(36);
        field.setMinHeight(36);
        field.setMaxWidth(Double.MAX_VALUE);
        field.setFont(Font.font("Arial", 11));
        field.setStyle(
                "-fx-background-color: #FFFCF7;" +
                "-fx-background-radius: 8;" +
                "-fx-border-color: #D5C3EA;" +
                "-fx-border-radius: 8;" +
                "-fx-padding: 0 10;" +
                "-fx-text-fill: #342344;" +
                "-fx-prompt-text-fill: #A49A8D;"
        );
    }
}
