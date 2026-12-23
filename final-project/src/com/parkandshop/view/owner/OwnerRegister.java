
package src.com.parkandshop.view.owner;

import java.io.File;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Control;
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

public class OwnerRegister {

    public void show(Stage stage) {

        StackPane root = new StackPane();
        root.setStyle("-fx-background-color: #FFF0D9;");

        File bgFile = new File(
                "D:/Project/ParkAndShop/assets/images/owner-register-bg.png"
        );

        if (bgFile.exists()) {
            ImageView background = new ImageView(
                    new Image(bgFile.toURI().toString())
            );
            background.setPreserveRatio(false);
            background.setSmooth(true);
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
                "-fx-background-radius: 22;" +
                "-fx-border-color: #B99AE8;" +
                "-fx-border-width: 1.5;" +
                "-fx-border-radius: 22;" +
                "-fx-effect: dropshadow(gaussian, rgba(60,30,90,0.20), 16, 0.15, 0, 3);"
        );

        Button back = new Button("← Back to Login");
        back.setFont(Font.font("Arial", FontWeight.BOLD, 10));
        back.setTextFill(Color.web("#7650A8"));
        back.setCursor(Cursor.HAND);
        back.setStyle("-fx-background-color: transparent;");
        back.setOnAction(e -> new OwnerLogin().show(stage));

        HBox backRow = new HBox(back);
        backRow.setAlignment(Pos.CENTER_LEFT);
        backRow.setMaxWidth(Double.MAX_VALUE);

        StackPane logoBox = new StackPane();
        logoBox.setPrefSize(55, 34);
        logoBox.setMaxSize(65, 34);

        File logoFile = new File(
                "D:/Project/ParkAndShop/assets/images/parking-logo.png"
        );

        if (logoFile.exists()) {
            ImageView logo = new ImageView(
                    new Image(logoFile.toURI().toString())
            );
            logo.setFitWidth(55);
            logo.setFitHeight(34);
            logo.setPreserveRatio(true);
            logoBox.getChildren().add(logo);
        } else {
            Label fallback = new Label("P");
            fallback.setFont(Font.font("Arial", FontWeight.BOLD, 24));
            fallback.setTextFill(Color.web("#7650A8"));
            logoBox.getChildren().add(fallback);
        }

        Label brand = new Label("ParkPilot");
        brand.setFont(Font.font("Arial", FontWeight.BOLD, 19));
        brand.setTextFill(Color.web("#342344"));

        Label heading = new Label("Owner Registration");
        heading.setFont(Font.font("Arial", FontWeight.BOLD, 19));
        heading.setTextFill(Color.web("#342344"));

        Label subtitle = new Label(
                "Create your account to manage your parking space"
        );
        subtitle.setFont(Font.font("Arial", 9));
        subtitle.setTextFill(Color.web("#746B60"));
        subtitle.setWrapText(true);

        TextField name = createTextField(new Label("Enter your full name"));
        TextField business = createTextField(new Label("Enter business name"));
        TextField email = createTextField(new Label("Enter email address"));
        TextField phone = createTextField(new Label("Enter mobile number"));

        PasswordField password =
                createPasswordField(new Label("Create password"));
        PasswordField confirm =
                createPasswordField(new Label("Confirm password"));

        ComboBox<String> parkingType = new ComboBox<>();
        parkingType.getItems().addAll(
                "Open Parking",
                "Covered Parking",
                "Multi-Level Parking",
                "Basement Parking",
                "Private Parking"
        );
        parkingType.setPromptText("Select parking type");
        styleCombo(parkingType);

        TextField slots = createTextField(new Label("Enter total slots"));
        TextField address = createTextField(new Label("Enter parking address"));

        GridPane grid = new GridPane();
        grid.setHgap(7);
        grid.setVgap(5);

        ColumnConstraints firstColumn = new ColumnConstraints();
        firstColumn.setPercentWidth(50);
        firstColumn.setHgrow(Priority.ALWAYS);

        ColumnConstraints secondColumn = new ColumnConstraints();
        secondColumn.setPercentWidth(50);
        secondColumn.setHgrow(Priority.ALWAYS);

        grid.getColumnConstraints().addAll(firstColumn, secondColumn);

        addField(grid, new Label("Full Name *"), name, 0, 0);
        addField(grid, new Label("Business Name *"), business, 1, 0);
        addField(grid, new Label("Email Address *"), email, 0, 1);
        addField(grid, new Label("Phone Number *"), phone, 1, 1);
        addField(grid, new Label("Password *"), password, 0, 2);
        addField(grid, new Label("Confirm Password *"), confirm, 1, 2);
        addField(grid, new Label("Parking Type *"), parkingType, 0, 3);
        addField(grid, new Label("Total Slots *"), slots, 1, 3);
        addField(grid, new Label("Business Address *"), address, 0, 4);

        VBox addressBox = (VBox) grid.getChildren().get(
                grid.getChildren().size() - 1
        );
        GridPane.setColumnSpan(addressBox, 2);

        CheckBox terms = new CheckBox(
                "I agree to the Terms & Conditions and Privacy Policy"
        );
        terms.setTextFill(Color.web("#625A50"));
        terms.setFont(Font.font("Arial", 9));
        terms.setWrapText(true);
        terms.setStyle("-fx-accent: #7650A8;");

        Label message = new Label();
        message.setFont(Font.font("Arial", 9));
        message.setWrapText(true);
        message.setMaxWidth(Double.MAX_VALUE);
        message.setMinHeight(22);

        Button create = new Button("CREATE OWNER ACCOUNT  →");
        create.setMaxWidth(Double.MAX_VALUE);
        create.setPrefHeight(36);
        create.setFont(Font.font("Arial", FontWeight.BOLD, 11));
        create.setTextFill(Color.WHITE);
        create.setCursor(Cursor.HAND);
        create.setStyle(
                "-fx-background-color: #7650A8;" +
                "-fx-background-radius: 9;" +
                "-fx-font-weight: bold;"
        );

        create.setOnMouseEntered(e -> create.setStyle(
                "-fx-background-color: #603D91;" +
                "-fx-background-radius: 9;" +
                "-fx-font-weight: bold;"
        ));

        create.setOnMouseExited(e -> create.setStyle(
                "-fx-background-color: #7650A8;" +
                "-fx-background-radius: 9;" +
                "-fx-font-weight: bold;"
        ));

        create.setOnAction(e -> {
            if (name.getText().trim().isEmpty()
                    || business.getText().trim().isEmpty()
                    || email.getText().trim().isEmpty()
                    || phone.getText().trim().isEmpty()
                    || password.getText().isEmpty()
                    || confirm.getText().isEmpty()
                    || slots.getText().trim().isEmpty()
                    || address.getText().trim().isEmpty()
                    || parkingType.getValue() == null) {

                showMessage(message, "Please fill in all required fields.", false);

            } else if (!email.getText().trim().matches(
                    "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {

                showMessage(message, "Please enter a valid email address.", false);

            } else if (!phone.getText().trim().matches("[0-9]{10}")) {

                showMessage(message, "Enter a valid 10-digit mobile number.", false);

            } else if (password.getText().length() < 6) {

                showMessage(message, "Password must contain at least 6 characters.", false);

            } else if (!password.getText().equals(confirm.getText())) {

                showMessage(message, "Both passwords must match.", false);

            } else if (!terms.isSelected()) {

                showMessage(message, "Please accept the Terms & Conditions.", false);

            } else {
                try {
                    int totalSlots = Integer.parseInt(
                            slots.getText().trim()
                    );

                    if (totalSlots <= 0) {
                        showMessage(message, "Total slots must be greater than zero.", false);
                    } else {
                        showMessage(
                                message,
                                "Details validated. Firebase registration is not connected yet.",
                                true
                        );
                    }
                } catch (NumberFormatException ex) {
                    showMessage(message, "Enter a positive whole number for slots.", false);
                }
            }
        });

        Label loginText = new Label("Already have an account?");
        loginText.setFont(Font.font("Arial", 9));
        loginText.setTextFill(Color.web("#746B60"));

        Button login = new Button("Login as Owner");
        login.setFont(Font.font("Arial", FontWeight.BOLD, 9));
        login.setTextFill(Color.web("#7650A8"));
        login.setCursor(Cursor.HAND);
        login.setStyle("-fx-background-color: transparent;");
        login.setOnAction(e -> new OwnerLogin().show(stage));

        HBox loginRow = new HBox(4, loginText, login);
        loginRow.setAlignment(Pos.CENTER);

        card.getChildren().addAll(
                backRow, brand, logoBox, heading, subtitle,
                grid, terms, message, create, loginRow
        );

        StackPane.setAlignment(card, Pos.CENTER_RIGHT);
        StackPane.setMargin(card, new Insets(12, 45, 12, 12));
        root.getChildren().add(card);

        Scene scene = new Scene(root, 1200, 750);
        stage.setTitle("ParkPilot - Owner Registration");
        stage.setScene(scene);
        stage.setMinWidth(950);
        stage.setMinHeight(680);
        stage.setMaximized(true);
        stage.show();
    }

    private TextField createTextField(Label prompt) {
        TextField field = new TextField();
        field.setPromptText(prompt.getText());
        field.setPrefHeight(31);
        field.setMinHeight(31);
        field.setMaxWidth(Double.MAX_VALUE);
        styleInput(field);
        return field;
    }

    private PasswordField createPasswordField(Label prompt) {
        PasswordField field = new PasswordField();
        field.setPromptText(prompt.getText());
        field.setPrefHeight(31);
        field.setMinHeight(31);
        field.setMaxWidth(Double.MAX_VALUE);
        styleInput(field);
        return field;
    }

    private void styleInput(Control field) {
        field.setStyle(
                "-fx-background-color: #FFFCF7;" +
                "-fx-background-radius: 7;" +
                "-fx-border-color: #D5C3EA;" +
                "-fx-border-radius: 7;" +
                "-fx-padding: 5 8;" +
                "-fx-font-size: 10px;"
        );
    }

    private void styleCombo(ComboBox<?> combo) {
        combo.setPrefHeight(31);
        combo.setMinHeight(31);
        combo.setMaxWidth(Double.MAX_VALUE);
        combo.setStyle(
                "-fx-background-color: #FFFCF7;" +
                "-fx-background-radius: 7;" +
                "-fx-border-color: #D5C3EA;" +
                "-fx-border-radius: 7;" +
                "-fx-font-size: 10px;"
        );
    }

    private void addField(
            GridPane grid,
            Label label,
            Control field,
            int column,
            int row) {

        label.setFont(Font.font("Arial", FontWeight.BOLD, 9));
        label.setTextFill(Color.web("#342344"));

        VBox box = new VBox(3, label, field);
        grid.add(box, column, row);
        GridPane.setHgrow(box, Priority.ALWAYS);
        GridPane.setFillWidth(box, true);
    }

    private void showMessage(
            Label message, String text, boolean success) {

        message.setText(text);

        if (success) {
            message.setTextFill(Color.web("#7650A8"));
        } else {
            message.setTextFill(Color.RED);
        }
    }
}
