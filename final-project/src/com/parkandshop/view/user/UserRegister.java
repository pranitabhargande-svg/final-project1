package src.com.parkandshop.view.user;
//import com.parkandshop.view.user.UserDashboard;
import java.time.LocalDate;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class UserRegister {

    public static void show(Stage stage) {

        StackPane root = new StackPane();

        ImageView background = new ImageView(
                new Image(
                        "file:/D:/Project/ParkAndShop/assets/images/register-bg.png",
                        true
                )
        );

        background.setPreserveRatio(false);
        background.setSmooth(true);
        background.fitWidthProperty().bind(root.widthProperty());
        background.fitHeightProperty().bind(root.heightProperty());

        VBox card = new VBox(5);
        card.setAlignment(Pos.TOP_CENTER);
        card.setPadding(new Insets(12, 20, 12, 20));

        // Same size as User Login
        card.setPrefSize(420, 590);
        card.setMinSize(420, 590);
        card.setMaxSize(420, 590);

        card.setStyle(
                "-fx-background-color: #F6F2E9;" +
                "-fx-background-radius: 20;" +
                "-fx-border-color: #CEDDDA;" +
                "-fx-border-width: 1.5;" +
                "-fx-border-radius: 20;" +
                "-fx-effect: dropshadow(gaussian, rgba(25,65,65,0.25), 18, 0.15, 0, 4);"
        );

        Button back = new Button("← Back to Login");
        back.setFont(Font.font("Arial", FontWeight.BOLD, 9));
        back.setTextFill(Color.web("#176B73"));
        back.setCursor(Cursor.HAND);
        back.setStyle("-fx-background-color: transparent;");
        back.setOnAction(e -> UserLogin.show(stage));

        HBox backRow = new HBox(back);
        backRow.setAlignment(Pos.CENTER_LEFT);

        Label topText = new Label("PARKPILOT  |  USER REGISTRATION");
        topText.setFont(Font.font("Arial", FontWeight.BOLD, 9));
        topText.setTextFill(Color.web("#176B73"));

        ImageView logo = new ImageView(
                new Image(
                        "file:/D:/Project/ParkAndShop/assets/images/parking-logo.png",
                        true
                )
        );

        logo.setFitWidth(55);
        logo.setFitHeight(34);
        logo.setPreserveRatio(true);

        Label heading = new Label("Create Your Account");
        heading.setFont(Font.font("Arial", FontWeight.BOLD, 19));
        heading.setTextFill(Color.web("#203A40"));

        Label subtitle = new Label(
                "Join ParkPilot for a smarter parking experience"
        );
        subtitle.setFont(Font.font("Arial", 9));
        subtitle.setTextFill(Color.web("#697B78"));

        TextField name = new TextField();
        name.setPromptText("Enter your full name");
        styleInput(name);

        TextField email = new TextField();
        email.setPromptText("Enter your email address");
        styleInput(email);

        TextField mobile = new TextField();
        mobile.setPromptText("10-digit mobile number");
        styleInput(mobile);

        DatePicker dob = new DatePicker();
        dob.setPromptText("Select date of birth");
        dob.setMaxWidth(Double.MAX_VALUE);
        dob.setPrefHeight(30);

        dob.setStyle(
                "-fx-background-color: #FFFEFA;" +
                "-fx-border-color: #CEDDDA;" +
                "-fx-border-radius: 7;" +
                "-fx-background-radius: 7;" +
                "-fx-font-size: 9px;"
        );

        TextField city = new TextField();
        city.setPromptText("Enter your city or location");
        styleInput(city);

        PasswordField password = new PasswordField();
        password.setPromptText("Create a password");
        styleInput(password);

        PasswordField confirmPassword = new PasswordField();
        confirmPassword.setPromptText("Confirm your password");
        styleInput(confirmPassword);

        GridPane form = new GridPane();
        form.setHgap(8);
        form.setVgap(5);
        form.setAlignment(Pos.CENTER_LEFT);

        ColumnConstraints first = new ColumnConstraints();
        first.setPercentWidth(50);
        first.setHgrow(Priority.ALWAYS);

        ColumnConstraints second = new ColumnConstraints();
        second.setPercentWidth(50);
        second.setHgrow(Priority.ALWAYS);

        form.getColumnConstraints().addAll(first, second);

        form.add(makeField(new Label("Full Name *"), name), 0, 0);
        form.add(makeField(new Label("Email Address *"), email), 1, 0);
        form.add(makeField(new Label("Mobile Number *"), mobile), 0, 1);
        form.add(makeField(new Label("Date of Birth *"), dob), 1, 1);
        form.add(makeField(new Label("City / Location *"), city), 0, 2, 2, 1);
        form.add(makeField(new Label("Password *"), password), 0, 3);
        form.add(makeField(new Label("Confirm Password *"), confirmPassword), 1, 3);

        CheckBox terms = new CheckBox(
                "I agree to the Terms & Conditions and Privacy Policy"
        );

        terms.setFont(Font.font("Arial", 8));
        terms.setTextFill(Color.web("#344F50"));
        terms.setWrapText(true);
        terms.setStyle("-fx-accent: #176B73;");

        Label message = new Label();
        message.setFont(Font.font("Arial", 9));
        message.setWrapText(true);
        message.setMinHeight(18);
        message.setMaxWidth(Double.MAX_VALUE);
        message.setTextFill(Color.FIREBRICK);

        Button createAccount = new Button("CREATE ACCOUNT  →");
        createAccount.setPrefHeight(35);
        createAccount.setMaxWidth(Double.MAX_VALUE);
        createAccount.setFont(Font.font("Arial", FontWeight.BOLD, 10));
        createAccount.setTextFill(Color.WHITE);
        createAccount.setCursor(Cursor.HAND);

        createAccount.setStyle(
                "-fx-background-color: #176B73;" +
                "-fx-background-radius: 8;" +
                "-fx-font-weight: bold;"
        );

        createAccount.setOnMouseEntered(e -> createAccount.setStyle(
                "-fx-background-color: #10545B;" +
                "-fx-background-radius: 8;" +
                "-fx-font-weight: bold;"
        ));

        createAccount.setOnMouseExited(e -> createAccount.setStyle(
                "-fx-background-color: #176B73;" +
                "-fx-background-radius: 8;" +
                "-fx-font-weight: bold;"
        ));

        createAccount.setOnAction(e -> {

            if (name.getText().trim().isEmpty()
                    || email.getText().trim().isEmpty()
                    || mobile.getText().trim().isEmpty()
                    || dob.getValue() == null
                    || city.getText().trim().isEmpty()
                    || password.getText().isEmpty()
                    || confirmPassword.getText().isEmpty()) {

                showMessage(message, "Please fill in all fields.", false);

            } else if (!email.getText().trim().matches(
                    "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {

                showMessage(message, "Please enter a valid email.", false);

            } else if (!mobile.getText().trim().matches("[0-9]{10}")) {

                showMessage(
                        message,
                        "Enter a valid 10-digit mobile number.",
                        false
                );

            } else if (dob.getValue().isAfter(LocalDate.now())) {

                showMessage(
                        message,
                        "Date of birth cannot be in the future.",
                        false
                );

            } else if (password.getText().length() < 8) {

                showMessage(
                        message,
                        "Password must have at least 8 characters.",
                        false
                );

            } else if (!password.getText().equals(
                    confirmPassword.getText())) {

                showMessage(message, "Passwords do not match.", false);

            } else if (!terms.isSelected()) {

                showMessage(message, "Please accept the terms.", false);

            } else {

                showMessage(
                        message,
                        "Details validated. Registration is not connected yet.",
                        true
                );
            }
        });

        Label accountText = new Label("Already have an account?");
        accountText.setFont(Font.font("Arial", 9));
        accountText.setTextFill(Color.web("#697B78"));

        Button login = new Button("Login");
        login.setFont(Font.font("Arial", FontWeight.BOLD, 9));
        login.setTextFill(Color.web("#176B73"));
        login.setCursor(Cursor.HAND);
        login.setStyle("-fx-background-color: transparent;");
        login.setOnAction(e -> UserLogin.show(stage));

        HBox loginRow = new HBox(4, accountText, login);
        loginRow.setAlignment(Pos.CENTER);

        card.getChildren().addAll(
                backRow, topText, logo, heading, subtitle,
                form, terms, message, createAccount, loginRow
        );

        StackPane.setAlignment(card, Pos.CENTER_RIGHT);
        StackPane.setMargin(card, new Insets(12, 40, 12, 10));

        root.getChildren().addAll(background, card);

        Scene scene = new Scene(root, 1536, 864);

        stage.setTitle("ParkPilot - User Registration");
        stage.setScene(scene);
        stage.setWidth(1536);
        stage.setHeight(864);
        stage.setMinWidth(950);
        stage.setMinHeight(720);
        stage.setResizable(true);
        stage.centerOnScreen();
        stage.show();
    }

    private static VBox makeField(Label label, Node field) {

        label.setFont(Font.font("Arial", FontWeight.BOLD, 9));
        label.setTextFill(Color.web("#344F50"));

        VBox box = new VBox(3, label, field);
        GridPane.setHgrow(box, Priority.ALWAYS);

        return box;
    }

    private static void styleInput(TextField field) {

        field.setPrefHeight(30);
        field.setMinHeight(30);
        field.setMaxWidth(Double.MAX_VALUE);
        field.setFont(Font.font("Arial", 9));

        field.setStyle(
                "-fx-background-color: #FFFEFA;" +
                "-fx-border-color: #CEDDDA;" +
                "-fx-border-radius: 7;" +
                "-fx-background-radius: 7;" +
                "-fx-font-size: 9px;" +
                "-fx-padding: 5 7;" +
                "-fx-text-fill: #203A40;" +
                "-fx-prompt-text-fill: #8A9A96;"
        );
    }

    private static void showMessage(
            Label message, String text, boolean success) {

        message.setText(text);

        if (success) {
            message.setTextFill(Color.web("#176B73"));
        } else {
            message.setTextFill(Color.FIREBRICK);
        }
    }
}