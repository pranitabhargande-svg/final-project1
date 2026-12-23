package src.com.parkandshop.view.admin;

import java.io.File;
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

public class AdminRegister {

    public static void show(Stage stage) {

        StackPane root = new StackPane();
        root.setStyle("-fx-background-color: #FFF0D9;");

        File bgFile = new File(
            "D:/Project/ParkAndShop/assets/images/admin-register-bg.png"
        );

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

        VBox card = new VBox(5);
        card.setAlignment(Pos.TOP_CENTER);
        card.setPadding(new Insets(12, 20, 12, 20));
        card.setPrefSize(420, 590);
        card.setMinSize(420, 590);
        card.setMaxSize(420, 590);

        card.setStyle(
            "-fx-background-color: #FFF0D9;" +
            "-fx-border-color: #F4A64A;" +
            "-fx-border-width: 1.5;" +
            "-fx-background-radius: 20;" +
            "-fx-border-radius: 20;" +
            "-fx-effect: dropshadow(gaussian, rgba(100,55,15,0.20), 14, 0.15, 0, 3);"
        );

        Button back = new Button("\u2190 Back to Login");
        back.setStyle(
            "-fx-background-color: transparent;" +
            "-fx-text-fill: #C66A16;" +
            "-fx-font-size: 10px;" +
            "-fx-font-weight: bold;" +
            "-fx-cursor: hand;"
        );

        back.setOnAction(e -> new Admin().show(stage));

        HBox backRow = new HBox(back);
        backRow.setAlignment(Pos.CENTER_LEFT);
        backRow.setMaxWidth(Double.MAX_VALUE);

        Label topText = new Label("PARKPILOT  |  ADMIN REGISTRATION");
        topText.setFont(Font.font("Arial", FontWeight.BOLD, 9));
        topText.setTextFill(Color.web("#C66A16"));

        StackPane logoBox = new StackPane();
        logoBox.setPrefHeight(35);
        logoBox.setMaxWidth(Double.MAX_VALUE);

        File logoFile = new File(
            "D:/Project/ParkAndShop/assets/images/parking-logo.png"
        );

        if (logoFile.exists()) {
            ImageView logo = new ImageView(
                new Image(logoFile.toURI().toString())
            );

            logo.setFitWidth(55);
            logo.setFitHeight(35);
            logo.setPreserveRatio(true);
            logoBox.getChildren().add(logo);
        } else {
            Label logoText = new Label("P");
            logoText.setFont(Font.font("Arial", FontWeight.BOLD, 24));
            logoText.setTextFill(Color.web("#D97719"));
            logoBox.getChildren().add(logoText);
        }

        Label heading = new Label("Create Admin Account");
        heading.setFont(Font.font("Arial", FontWeight.BOLD, 19));
        heading.setTextFill(Color.web("#573516"));

        Label subtitle = new Label(
            "Register to manage parking slots, users and bookings"
        );
        subtitle.setFont(Font.font("Arial", 9));
        subtitle.setTextFill(Color.web("#806B57"));
        subtitle.setWrapText(true);

        TextField name = createTextField("Enter your full name");
        TextField email = createTextField("Enter admin email");
        TextField mobile = createTextField("10-digit mobile number");
        TextField city = createTextField("Enter city or location");

        DatePicker dob = new DatePicker();
        dob.setPromptText("Select date of birth");
        dob.setMaxWidth(Double.MAX_VALUE);
        dob.setPrefHeight(30);
        dob.setStyle(
            "-fx-background-color: #FFFCF7;" +
            "-fx-border-color: #F0D1AF;" +
            "-fx-border-radius: 7;" +
            "-fx-background-radius: 7;" +
            "-fx-font-size: 9px;"
        );

        PasswordField password =
            createPasswordField("Create password");

        PasswordField confirmPassword =
            createPasswordField("Confirm password");

        GridPane form = new GridPane();
        form.setHgap(8);
        form.setVgap(5);
        form.setAlignment(Pos.CENTER_LEFT);

        ColumnConstraints firstColumn = new ColumnConstraints();
        firstColumn.setPercentWidth(50);
        firstColumn.setHgrow(Priority.ALWAYS);

        ColumnConstraints secondColumn = new ColumnConstraints();
        secondColumn.setPercentWidth(50);
        secondColumn.setHgrow(Priority.ALWAYS);

        form.getColumnConstraints().addAll(
            firstColumn, secondColumn
        );

        form.add(makeField("Full Name *", name), 0, 0);
        form.add(makeField("Email Address *", email), 1, 0);
        form.add(makeField("Mobile Number *", mobile), 0, 1);
        form.add(makeField("Date of Birth *", dob), 1, 1);
        form.add(makeField("City / Location *", city), 0, 2, 2, 1);
        form.add(makeField("Password *", password), 0, 3);
        form.add(makeField("Confirm Password *", confirmPassword), 1, 3);

        CheckBox terms = new CheckBox(
            "I agree to the Terms & Conditions and Privacy Policy"
        );
        terms.setFont(Font.font("Arial", 8));
        terms.setTextFill(Color.web("#806B57"));
        terms.setWrapText(true);
        terms.setStyle("-fx-accent: #D97719;");

        Label message = new Label();
        message.setFont(Font.font("Arial", 9));
        message.setWrapText(true);
        message.setMinHeight(20);
        message.setMaxWidth(Double.MAX_VALUE);

        Button createAccount =
            new Button("CREATE ADMIN ACCOUNT  \u2192");

        createAccount.setPrefHeight(36);
        createAccount.setMaxWidth(Double.MAX_VALUE);
        createAccount.setFont(Font.font("Arial", FontWeight.BOLD, 10));
        createAccount.setTextFill(Color.WHITE);
        createAccount.setCursor(Cursor.HAND);
        createAccount.setStyle(
            "-fx-background-color: #D97719;" +
            "-fx-background-radius: 8;" +
            "-fx-font-weight: bold;"
        );

        createAccount.setOnMouseEntered(e ->
            createAccount.setStyle(
                "-fx-background-color: #B95D0C;" +
                "-fx-background-radius: 8;" +
                "-fx-font-weight: bold;"
            )
        );

        createAccount.setOnMouseExited(e ->
            createAccount.setStyle(
                "-fx-background-color: #D97719;" +
                "-fx-background-radius: 8;" +
                "-fx-font-weight: bold;"
            )
        );

        createAccount.setOnAction(e -> {

            String enteredName = name.getText().trim();
            String enteredEmail = email.getText().trim();
            String enteredMobile = mobile.getText().trim();
            String enteredCity = city.getText().trim();
            String enteredPassword = password.getText();
            String enteredConfirm = confirmPassword.getText();

            if (enteredName.isEmpty()
                    || enteredEmail.isEmpty()
                    || enteredMobile.isEmpty()
                    || dob.getValue() == null
                    || enteredCity.isEmpty()
                    || enteredPassword.isEmpty()
                    || enteredConfirm.isEmpty()) {

                showMessage(
                    message,
                    "Please fill in all fields.",
                    false
                );

            } else if (!enteredEmail.matches(
                    "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {

                showMessage(
                    message,
                    "Please enter a valid email address.",
                    false
                );

            } else if (!enteredMobile.matches("[0-9]{10}")) {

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

            } else if (enteredPassword.length() < 8) {

                showMessage(
                    message,
                    "Password must have at least 8 characters.",
                    false
                );

            } else if (!enteredPassword.equals(enteredConfirm)) {

                showMessage(
                    message,
                    "Passwords do not match.",
                    false
                );

            } else if (!terms.isSelected()) {

                showMessage(
                    message,
                    "Please accept the terms and conditions.",
                    false
                );

            } else {

                showMessage(
                    message,
                    "Details validated. Firebase registration is not connected yet.",
                    true
                );
            }
        });

        Label existingText =
            new Label("Already have an admin account?");

        existingText.setFont(Font.font("Arial", 9));
        existingText.setTextFill(Color.web("#806B57"));

        Button login = new Button("Login");
        login.setFont(Font.font("Arial", FontWeight.BOLD, 10));
        login.setTextFill(Color.web("#C66A16"));
        login.setCursor(Cursor.HAND);
        login.setStyle("-fx-background-color: transparent;");
        login.setOnAction(e -> new Admin().show(stage));

        HBox loginRow = new HBox(4, existingText, login);
        loginRow.setAlignment(Pos.CENTER);

        card.getChildren().addAll(
            backRow,
            topText,
            logoBox,
            heading,
            subtitle,
            form,
            terms,
            message,
            createAccount,
            loginRow
        );

        StackPane.setAlignment(card, Pos.CENTER_RIGHT);
        StackPane.setMargin(card, new Insets(12, 35, 12, 10));
        root.getChildren().add(card);

        Scene scene = new Scene(root, 1536, 864);

        stage.setTitle("ParkPilot - Admin Registration");
        stage.setScene(scene);
        stage.setWidth(1536);
        stage.setHeight(864);
        stage.setMinWidth(950);
        stage.setMinHeight(720);
        stage.setResizable(true);
        stage.centerOnScreen();
        stage.show();
    }

    private static TextField createTextField(String prompt) {
        TextField field = new TextField();
        field.setPromptText(prompt);
        field.setPrefHeight(30);
        field.setMinHeight(30);
        field.setMaxWidth(Double.MAX_VALUE);
        styleInput(field);
        return field;
    }

    private static PasswordField createPasswordField(String prompt) {
        PasswordField field = new PasswordField();
        field.setPromptText(prompt);
        field.setPrefHeight(30);
        field.setMinHeight(30);
        field.setMaxWidth(Double.MAX_VALUE);
        styleInput(field);
        return field;
    }

    private static VBox makeField(String titleText, Node field) {
        Label title = new Label(titleText);
        title.setFont(Font.font("Arial", FontWeight.BOLD, 9));
        title.setTextFill(Color.web("#573516"));

        VBox box = new VBox(3, title, field);
        GridPane.setHgrow(box, Priority.ALWAYS);
        return box;
    }

    private static void styleInput(TextField field) {
        field.setStyle(
            "-fx-background-color: #FFFCF7;" +
            "-fx-border-color: #F0D1AF;" +
            "-fx-border-radius: 7;" +
            "-fx-background-radius: 7;" +
            "-fx-font-size: 9px;" +
            "-fx-padding: 5 7;" +
            "-fx-text-fill: #573516;" +
            "-fx-prompt-text-fill: #A49A8D;"
        );
    }

    private static void showMessage(
            Label message, String text, boolean success) {

        message.setText(text);
        message.setTextFill(
            success ? Color.web("#B95D0C") : Color.RED
        );
    }
}