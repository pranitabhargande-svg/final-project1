
package src.com.parkandshop.view.user;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Hyperlink;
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

public class UserLogin {

    private static final String TEAL = "#176B73";
    private static final String DARK = "#203A40";
    private static final String IVORY = "#F6F2E9";
    private static final String BORDER = "#CEDDDA";
    private static final String MUTED = "#697B78";
    private static final String WHITE = "#FFFEFA";

    public static void show(Stage stage) {

        StackPane root = new StackPane();

        ImageView background = new ImageView(
                new Image(
                        "file:/D:/Project/ParkAndShop/assets/images/user-login-bg.png",
                        true
                )
        );

        background.setPreserveRatio(false);
        background.setSmooth(true);
        background.fitWidthProperty().bind(root.widthProperty());
        background.fitHeightProperty().bind(root.heightProperty());

        Region overlay = new Region();
        overlay.setStyle(
                "-fx-background-color: rgba(23,55,60,0.12);"
        );
        overlay.setMouseTransparent(true);

        VBox card = new VBox(7);
        card.setAlignment(Pos.TOP_CENTER);
        card.setPadding(new Insets(14, 22, 12, 22));
        card.setPrefSize(420, 590);
        card.setMinSize(420, 590);
        card.setMaxSize(420, 590);

        card.setStyle(
                "-fx-background-color: " + IVORY + ";" +
                "-fx-background-radius: 20;" +
                "-fx-border-color: " + BORDER + ";" +
                "-fx-border-width: 1.5;" +
                "-fx-border-radius: 20;" +
                "-fx-effect: dropshadow(gaussian, rgba(25,65,65,0.25), 18, 0.15, 0, 4);"
        );

        Label portal = new Label("PARKPILOT | USER PORTAL");
        portal.setFont(Font.font("Arial", FontWeight.BOLD, 9));
        portal.setTextFill(Color.web(TEAL));

        ImageView logo = new ImageView(
                new Image(
                        "file:/D:/Project/ParkAndShop/assets/images/parking-logo.png",
                        true
                )
        );
        logo.setFitWidth(68);
        logo.setFitHeight(44);
        logo.setPreserveRatio(true);

        Label heading = new Label("Welcome Back!");
        heading.setFont(Font.font("Arial", FontWeight.BOLD, 22));
        heading.setTextFill(Color.web(DARK));

        Label subtitle = new Label(
                "Login to continue your parking journey"
        );
        subtitle.setFont(Font.font("Arial", 10));
        subtitle.setTextFill(Color.web(MUTED));

        Label emailLabel = new Label("Email Address");
        styleLabel(emailLabel);

        TextField email = new TextField();
        email.setPromptText("Enter your email address");
        styleInput(email);

        Label passwordLabel = new Label("Password");
        styleLabel(passwordLabel);

        PasswordField password = new PasswordField();
        password.setPromptText("Enter your password");
        styleInput(password);

        CheckBox remember = new CheckBox("Remember me");
        remember.setFont(Font.font("Arial", 9));
        remember.setTextFill(Color.web(DARK));
        remember.setStyle("-fx-accent: " + TEAL + ";");

        Hyperlink forgot = new Hyperlink("Forgot Password?");
        forgot.setFont(Font.font("Arial", FontWeight.BOLD, 9));
        forgot.setTextFill(Color.web(TEAL));

        HBox options = new HBox(5, remember, forgot);
        options.setAlignment(Pos.CENTER_LEFT);
        HBox.setHgrow(remember, Priority.ALWAYS);

        Label message = new Label();
        message.setFont(Font.font("Arial", 10));
        message.setWrapText(true);
        message.setMinHeight(18);
        message.setMaxWidth(Double.MAX_VALUE);

        forgot.setOnAction(e -> {
            message.setText("Password reset is not connected yet.");
            message.setTextFill(Color.web(TEAL));
        });

        Button login = new Button("LOGIN  →");
        login.setMaxWidth(Double.MAX_VALUE);
        login.setPrefHeight(37);
        login.setFont(Font.font("Arial", FontWeight.BOLD, 12));
        login.setTextFill(Color.WHITE);
        login.setCursor(Cursor.HAND);
        setLoginStyle(login, false);

        login.setOnMouseEntered(e -> setLoginStyle(login, true));
        login.setOnMouseExited(e -> setLoginStyle(login, false));

        login.setOnAction(e -> {

            String enteredEmail = email.getText().trim();
            String enteredPassword = password.getText();

            if (enteredEmail.isEmpty() || enteredPassword.isEmpty()) {
                message.setText("Please enter your email and password.");
                message.setTextFill(Color.FIREBRICK);
                return;
            }

            if (!enteredEmail.matches(
                    "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
                message.setText("Please enter a valid email address.");
                message.setTextFill(Color.FIREBRICK);
                return;
            }

            // DEMO LOGIN ONLY: Firebase authentication is not connected.
            UserDashboard.show(stage);
        });

        Region line1 = new Region();
        Region line2 = new Region();
        line1.setPrefHeight(1);
        line2.setPrefHeight(1);
        line1.setStyle("-fx-background-color: " + BORDER + ";");
        line2.setStyle("-fx-background-color: " + BORDER + ";");

        Label orLabel = new Label("OR CONTINUE WITH");
        orLabel.setFont(Font.font("Arial", FontWeight.BOLD, 8));
        orLabel.setTextFill(Color.web(MUTED));

        HBox divider = new HBox(8, line1, orLabel, line2);
        divider.setAlignment(Pos.CENTER);
        HBox.setHgrow(line1, Priority.ALWAYS);
        HBox.setHgrow(line2, Priority.ALWAYS);

        Button google = new Button("G   Continue with Google");
        styleSocialButton(google);
        google.setOnAction(e -> {
            message.setText("Google authentication is not connected yet.");
            message.setTextFill(Color.web(TEAL));
        });

        Button github = new Button("●   Continue with GitHub");
        styleSocialButton(github);
        github.setOnAction(e -> {
            message.setText("GitHub authentication is not connected yet.");
            message.setTextFill(Color.web(TEAL));
        });

        Label registerText = new Label("Don't have an account?");
        registerText.setFont(Font.font("Arial", 9));
        registerText.setTextFill(Color.web(MUTED));

        Button register = new Button("Register");
        register.setFont(Font.font("Arial", FontWeight.BOLD, 9));
        register.setTextFill(Color.web(TEAL));
        register.setStyle("-fx-background-color: transparent;");
        register.setCursor(Cursor.HAND);
        register.setOnAction(e -> UserRegister.show(stage));

        HBox registerRow = new HBox(4, registerText, register);
        registerRow.setAlignment(Pos.CENTER);

        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);

        Button back = new Button("← Back to Role Selection");
        back.setFont(Font.font("Arial", FontWeight.BOLD, 9));
        back.setTextFill(Color.web(TEAL));
        back.setStyle("-fx-background-color: transparent;");
        back.setCursor(Cursor.HAND);
        back.setOnAction(e ->
                src.com.parkandshop.view.RoleSelection.show(stage)
        );

        card.getChildren().addAll(
                portal, logo, heading, subtitle,
                emailLabel, email,
                passwordLabel, password,
                options, message, login,
                divider, google, github,
                registerRow, spacer, back
        );

        StackPane.setAlignment(card, Pos.CENTER_RIGHT);
        StackPane.setMargin(card, new Insets(12, 40, 12, 10));

        root.getChildren().addAll(background, overlay, card);

        Scene scene = new Scene(root, 1536, 864);

        stage.setTitle("ParkPilot - User Login");
        stage.setScene(scene);
        stage.setWidth(1536);
        stage.setHeight(864);
        stage.setMinWidth(950);
        stage.setMinHeight(720);
        stage.setResizable(true);
        stage.centerOnScreen();
        stage.show();
    }

    private static void styleLabel(Label label) {
        label.setFont(Font.font("Arial", FontWeight.BOLD, 10));
        label.setTextFill(Color.web("#344F50"));
    }

    private static void styleInput(TextField field) {
        field.setPrefHeight(34);
        field.setMinHeight(34);
        field.setMaxWidth(Double.MAX_VALUE);
        field.setFont(Font.font("Arial", 10));
        field.setStyle(
                "-fx-background-color: " + WHITE + ";" +
                "-fx-text-fill: " + DARK + ";" +
                "-fx-prompt-text-fill: #8A9A96;" +
                "-fx-background-radius: 8;" +
                "-fx-border-radius: 8;" +
                "-fx-border-color: " + BORDER + ";" +
                "-fx-padding: 0 10;"
        );
    }

    private static void styleSocialButton(Button button) {
        button.setMaxWidth(Double.MAX_VALUE);
        button.setPrefHeight(31);
        button.setMinHeight(31);
        button.setFont(Font.font("Arial", FontWeight.BOLD, 9));
        button.setTextFill(Color.web("#344F50"));
        button.setCursor(Cursor.HAND);
        button.setStyle(
                "-fx-background-color: " + WHITE + ";" +
                "-fx-background-radius: 8;" +
                "-fx-border-color: " + BORDER + ";" +
                "-fx-border-radius: 8;"
        );
    }

    private static void setLoginStyle(Button button, boolean hovered) {
        String color = hovered ? "#10545B" : TEAL;
        button.setStyle(
                "-fx-background-color: " + color + ";" +
                "-fx-background-radius: 9;" +
                "-fx-font-weight: bold;"
        );
    }
}
