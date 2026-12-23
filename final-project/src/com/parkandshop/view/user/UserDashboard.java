package src.com.parkandshop.view.user;

import java.io.File;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.FileChooser;


import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;

import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Separator;

import javafx.scene.control.TextField;

import javafx.scene.layout.BorderPane;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class UserDashboard extends Application {

    // GREEN THEME
    private static final String IVORY = "#EAF4EC";
    private static final String PAGE_BG = "#F5FAF5";
    private static final String CARD_BG = "#FFFFFF";
    private static final String TEAL = "#21834A";
    private static final String DARK_TEAL = "#176638";
    private static final String TEXT = "#244332";
    private static final String MUTED = "#718477";
    private static final String BORDER = "#D5E6D8";
    private static final String ACTIVE = "#D8EFDE";

    private static Stage dashboardStage;
    private static BorderPane root;
    private static VBox sidebar;
    private static VBox pageContent;
    private static Label pageTitle;
    private static Label pageSubtitle;
    private static ScrollPane pageScroll;

    // SIDEBAR ITEMS
    private static final String[] MENU_ITEMS = {
        "Dashboard",
        "Find Parking",
        "Park & Shop",
        "My Bookings",
        "Favorites",
        "Payments",
        "Expense Tracker",
        "My Profile",
        "Notifications",
        "Help & Support"
    };

    // SIDEBAR ICONS
    private static final String[] MENU_ICONS = {
        "\u2302", "\u2315", "\u25A3", "\u2637", "\u2661",
        "\u20B9", "\u2197", "\u2659", "\u25CF", "?"
    };

    // START DASHBOARD

    @Override
    public void start(Stage stage) {
        show(stage);
    }

    public static void show(Stage stage) {

        dashboardStage = stage;

        root = new BorderPane();
        root.setStyle(
            "-fx-background-color: " + PAGE_BG + ";"
        );

        sidebar = createSidebar();

        VBox header = createHeader();

        pageContent = new VBox(18);
        pageContent.setPadding(new Insets(25));
        pageContent.setFillWidth(true);

        pageContent.setStyle(
            "-fx-background-color: " + PAGE_BG + ";"
        );

        pageScroll = new ScrollPane(pageContent);
        pageScroll.setFitToWidth(true);

        pageScroll.setHbarPolicy(
            ScrollPane.ScrollBarPolicy.NEVER
        );

        pageScroll.setStyle(
            "-fx-background: " + PAGE_BG + ";" +
            "-fx-background-color: " + PAGE_BG + ";" +
            "-fx-border-color: transparent;"
        );

        VBox mainArea = new VBox(header, pageScroll);

        VBox.setVgrow(pageScroll, Priority.ALWAYS);

        mainArea.setMinWidth(0);

        root.setLeft(sidebar);
        root.setCenter(mainArea);

        Scene scene = new Scene(root, 1250, 780);

        stage.setTitle("ParkPilot - User Dashboard");
        stage.setScene(scene);

        stage.setMinWidth(950);
        stage.setMinHeight(620);

        stage.setMaximized(true);
        stage.show();

        showPage("Dashboard");
    }

    // SIDEBAR

    private static VBox createSidebar() {

        VBox side = new VBox(0);

        side.setPrefWidth(245);
        side.setMinWidth(220);
        side.setMaxWidth(245);

        side.setFillWidth(true);

        side.setPadding(
            new Insets(24, 13, 16, 13)
        );

        side.setStyle(
            "-fx-background-color: " + IVORY + ";" +
            "-fx-border-color: transparent " + BORDER +
            " transparent transparent;" +
            "-fx-border-width: 0 1 0 0;"
        );

        // PARKPILOT LOGO

        Label logo = new Label("PARKPILOT");

        logo.setFont(
            Font.font(
                "Arial",
                FontWeight.EXTRA_BOLD,
                23
            )
        );

        logo.setTextFill(
            Color.web("#176638")
        );

        Label tagline = new Label("SMART PARKING");

        tagline.setFont(
            Font.font(
                "Arial",
                FontWeight.BOLD,
                10
            )
        );

        tagline.setTextFill(
            Color.web(TEAL)
        );

        VBox logoBox = new VBox(4, logo, tagline);

        logoBox.setPadding(
            new Insets(0, 8, 26, 8)
        );

        Separator separator = new Separator();

        separator.setStyle(
            "-fx-background-color: " + BORDER + ";"
        );

        // MENU

        VBox menu = new VBox(5);

        menu.setPadding(
            new Insets(17, 0, 10, 0)
        );

        menu.setFillWidth(true);

        for (int i = 0; i < MENU_ITEMS.length; i++) {

            Button menuButton = createMenuButton(
                MENU_ITEMS[i],
                MENU_ICONS[i]
            );

            menu.getChildren().add(menuButton);
        }

        Region spacer = new Region();

        VBox.setVgrow(
            spacer,
            Priority.ALWAYS
        );

        // ACCOUNT

        Label account = new Label(
            "\u25CF  User Account"
        );

        account.setFont(
            Font.font(
                "Arial",
                FontWeight.BOLD,
                12
            )
        );

        account.setTextFill(
            Color.web(TEAL)
        );

        account.setPadding(
            new Insets(12, 8, 12, 8)
        );

        // LOGOUT BUTTON

        Button logout = new Button(
            "\u2190  Logout"
        );

        logout.setMaxWidth(
            Double.MAX_VALUE
        );

        logout.setAlignment(
            Pos.CENTER
        );

        logout.setPadding(
            new Insets(12)
        );

        logout.setFont(
            Font.font(
                "Arial",
                FontWeight.BOLD,
                12
            )
        );

        logout.setTextFill(
            Color.web(TEAL)
        );

        logout.setCursor(
            Cursor.HAND
        );

        logout.setStyle(
            "-fx-background-color: #D8EFDE;" +
            "-fx-background-radius: 9;"
        );

        logout.setOnAction(event -> {
            UserLogin.show(dashboardStage);
        });

        side.getChildren().addAll(
            logoBox,
            separator,
            menu,
            spacer,
            account,
            logout
        );

        return side;
    }

    // CREATE SIDEBAR BUTTON

    private static Button createMenuButton(
            String name,
            String icon) {

        Label iconLabel = new Label(icon);

        iconLabel.setMinWidth(24);

        iconLabel.setFont(
            Font.font(
                "Arial",
                FontWeight.BOLD,
                17
            )
        );

        iconLabel.setTextFill(
            Color.web(TEAL)
        );

        Label textLabel = new Label(name);

        textLabel.setFont(
            Font.font("Arial", 13)
        );

        textLabel.setTextFill(
            Color.web(TEAL)
        );

        HBox row = new HBox(
            10,
            iconLabel,
            textLabel
        );

        row.setAlignment(
            Pos.CENTER_LEFT
        );

        Button button = new Button();

        button.setGraphic(row);

        button.setAlignment(
            Pos.CENTER_LEFT
        );

        button.setMaxWidth(
            Double.MAX_VALUE
        );

        button.setPadding(
            new Insets(12, 10, 12, 10)
        );

        button.setCursor(
            Cursor.HAND
        );

        button.setUserData(name);

        button.setOnAction(event -> {
            showPage(name);
        });

        button.setOnMouseEntered(event -> {

            if (!name.equals(getCurrentPage())) {

                button.setStyle(
                    "-fx-background-color: #E0F0E3;" +
                    "-fx-background-radius: 9;"
                );
            }
        });

        button.setOnMouseExited(event -> {

            if (!name.equals(getCurrentPage())) {

                button.setStyle(
                    "-fx-background-color: transparent;" +
                    "-fx-background-radius: 9;"
                );
            }
        });

        button.setStyle(
            "-fx-background-color: transparent;" +
            "-fx-background-radius: 9;"
        );

        return button;
    }

    // CURRENT PAGE

    private static String getCurrentPage() {

        return pageTitle == null
            ? "Dashboard"
            : pageTitle.getText();
    }

    // UPDATE SELECTED SIDEBAR BUTTON

    private static void updateSidebarSelection(
            String selected) {

        if (sidebar == null) {
            return;
        }

        for (Node node : sidebar.getChildren()) {

            if (node instanceof VBox) {

                VBox box = (VBox) node;

                for (Node menuNode : box.getChildren()) {

                    if (menuNode instanceof Button) {

                        Button button = (Button) menuNode;

                        String name =
                            (String) button.getUserData();

                        if (name == null) {
                            continue;
                        }

                        if (name.equals(selected)) {

                            button.setStyle(
                                "-fx-background-color: " +
                                ACTIVE + ";" +
                                "-fx-background-radius: 9;"
                            );

                        } else {

                            button.setStyle(
                                "-fx-background-color: transparent;" +
                                "-fx-background-radius: 9;"
                            );
                        }
                    }
                }
            }
        }
    }

    // HEADER

    private static VBox createHeader() {

        pageTitle = new Label("Dashboard");

        pageTitle.setFont(
            Font.font(
                "Arial",
                FontWeight.BOLD,
                25
            )
        );

        pageTitle.setTextFill(
            Color.web(TEXT)
        );

        pageSubtitle = new Label(
            "Welcome to your smart parking space"
        );

        pageSubtitle.setFont(
            Font.font("Arial", 12)
        );

        pageSubtitle.setTextFill(
            Color.web(MUTED)
        );

        VBox titleBox = new VBox(
            5,
            pageTitle,
            pageSubtitle
        );

        // NOTIFICATION BUTTON

        Button notificationButton =
            new Button("Notifications");

        notificationButton.setFont(
            Font.font(
                "Arial",
                FontWeight.BOLD,
                12
            )
        );

        notificationButton.setTextFill(
            Color.web(TEAL)
        );

        notificationButton.setPadding(
            new Insets(11, 15, 11, 15)
        );

        notificationButton.setCursor(
            Cursor.HAND
        );

        notificationButton.setStyle(
            "-fx-background-color: #D8EFDE;" +
            "-fx-background-radius: 9;"
        );

        notificationButton.setOnAction(event ->
            showPage("Notifications")
        );

        // ACCOUNT BUTTON

        Button accountButton =
            new Button("My Account");

        accountButton.setFont(
            Font.font(
                "Arial",
                FontWeight.BOLD,
                12
            )
        );

        accountButton.setTextFill(
            Color.WHITE
        );

        accountButton.setPadding(
            new Insets(11, 17, 11, 17)
        );

        accountButton.setCursor(
            Cursor.HAND
        );

        accountButton.setStyle(
            "-fx-background-color: " + TEAL + ";" +
            "-fx-background-radius: 9;"
        );

        accountButton.setOnAction(event ->
            showPage("My Profile")
        );

        Region spacer = new Region();

        HBox.setHgrow(
            spacer,
            Priority.ALWAYS
        );

        HBox actions = new HBox(
            10,
            notificationButton,
            accountButton
        );

        actions.setAlignment(
            Pos.CENTER_RIGHT
        );

        HBox header = new HBox(
            18,
            titleBox,
            spacer,
            actions
        );

        header.setAlignment(
            Pos.CENTER_LEFT
        );

        header.setPadding(
            new Insets(18, 25, 18, 25)
        );

        header.setStyle(
            "-fx-background-color: " + CARD_BG + ";" +
            "-fx-border-color: transparent transparent " +
            BORDER + " transparent;" +
            "-fx-border-width: 0 0 1 0;"
        );

        return new VBox(header);
    }

    // PAGE ROUTING

    private static void showPage(String page) {

        pageTitle.setText(page);

        pageSubtitle.setText(
            "ParkPilot  \u2022  " + page
        );

        pageContent.getChildren().clear();

        switch (page) {

            case "Dashboard":
                showDashboard();
                break;

            case "Find Parking":
                showFindParking();
                break;

            case "Park & Shop":
                showParkAndShop();
                break;

            case "My Bookings":
                showBookings();
                break;

            case "Favorites":
                showFavorites();
                break;

            case "Payments":
                showPayments();
                break;

            case "Expense Tracker":
                showExpenseTracker();
                break;

            case "My Profile":
                showProfile();
                break;

            case "Notifications":
                showNotifications();
                break;

            case "Help & Support":
                showHelp();
                break;

            default:
                showDashboard();
        }

        updateSidebarSelection(page);
    }

    // DASHBOARD PAGE

    private static void showDashboard() {

        addHeading(
            "Your Parking Overview",
            "Manage parking, bookings and expenses from one place."
        );

        GridPane stats = new GridPane();

        stats.setHgap(15);
        stats.setVgap(15);

        for (int i = 0; i < 3; i++) {

            ColumnConstraints column =
                new ColumnConstraints();

            column.setPercentWidth(
                100.0 / 3.0
            );

            column.setHgrow(
                Priority.ALWAYS
            );

            stats.getColumnConstraints().add(column);
        }

        stats.add(
            statCard(
                "Available Parking",
                "24",
                "Sample nearby slots"
            ),
            0,
            0
        );

        stats.add(
            statCard(
                "My Bookings",
                "03",
                "Your reservations"
            ),
            1,
            0
        );

        stats.add(
            statCard(
                "Parking Expenses",
                "\u20B9850",
                "Sample monthly total"
            ),
            2,
            0
        );

        pageContent.getChildren().add(stats);

        Label nearbyTitle =
            heading("Nearby Parking");

        pageContent.getChildren().add(
            nearbyTitle
        );

        pageContent.getChildren().add(
            parkingCard(
                "City Center Parking",
                "Central area  \u2022  Sample listing",
                "\u20B940 / hour"
            )
        );

        pageContent.getChildren().add(
            parkingCard(
                "Mall Premium Parking",
                "Covered parking  \u2022  Sample listing",
                "\u20B960 / hour"
            )
        );

        pageContent.getChildren().add(
            parkingCard(
                "Green Park Zone",
                "Open parking  \u2022  Sample listing",
                "\u20B930 / hour"
            )
        );
    }

    // STATISTICS CARD

    private static VBox statCard(
            String title,
            String value,
            String detail) {

        VBox box = createCard();

        box.setSpacing(10);

        Label heading = new Label(title);

        heading.setFont(
            Font.font("Arial", 13)
        );

        heading.setTextFill(
            Color.web(MUTED)
        );

        Label amount = new Label(value);

        amount.setFont(
            Font.font(
                "Arial",
                FontWeight.BOLD,
                25
            )
        );

        amount.setTextFill(
            Color.web(TEAL)
        );

        Label subtitle = new Label(detail);

        subtitle.setFont(
            Font.font("Arial", 11)
        );

        subtitle.setTextFill(
            Color.web(MUTED)
        );

        box.getChildren().addAll(
            heading,
            amount,
            subtitle
        );

        box.setMaxWidth(
            Double.MAX_VALUE
        );

        GridPane.setHgrow(
            box,
            Priority.ALWAYS
        );

        return box;
    }

    // FIND PARKING

    private static void showFindParking() {

        addHeading(
            "Find Nearby Parking",
            "Search parking by location or destination."
        );

        VBox searchCard = createCard();

        TextField location = createTextField(
            "Enter location or destination"
        );

        Button search = primaryButton("Search");

        Label message = new Label();

        message.setTextFill(
            Color.web(TEAL)
        );

        message.setWrapText(true);

        search.setOnAction(event -> {

            if (location.getText().trim().isEmpty()) {

                message.setText(
                    "Please enter a location first."
                );

            } else {

                message.setText(
                    "Sample results for: " +
                    location.getText().trim()
                );
            }
        });

        searchCard.getChildren().addAll(
            location,
            search,
            message
        );

        pageContent.getChildren().add(
            searchCard
        );

        pageContent.getChildren().add(
            parkingCard(
                "City Center Parking",
                "Central area  \u2022  Sample listing",
                "\u20B940 / hour"
            )
        );

        pageContent.getChildren().add(
            parkingCard(
                "Mall Premium Parking",
                "Covered parking  \u2022  Sample listing",
                "\u20B960 / hour"
            )
        );

        pageContent.getChildren().add(
            parkingCard(
                "Green Park Zone",
                "Open parking  \u2022  Sample listing",
                "\u20B930 / hour"
            )
        );
    }

    // PARK AND SHOP

    private static void showParkAndShop() {

        addHeading(
            "Park & Shop",
            "Find convenient parking near your destination."
        );

        VBox searchCard = createCard();

        TextField destination = createTextField(
            "Enter shop, mall or restaurant"
        );

        Button find = primaryButton(
            "Find Nearby Parking"
        );

        Label result = new Label();

        result.setTextFill(
            Color.web(TEAL)
        );

        result.setWrapText(true);

        find.setOnAction(event -> {

            if (destination.getText().trim().isEmpty()) {

                result.setText(
                    "Please enter your destination."
                );

            } else {

                result.setText(
                    "Sample parking options for: " +
                    destination.getText().trim()
                );
            }
        });

        searchCard.getChildren().addAll(
            destination,
            find,
            result
        );

        pageContent.getChildren().add(
            searchCard
        );

        pageContent.getChildren().add(
            parkingCard(
                "City Center Parking",
                "Sample nearby parking option",
                "\u20B940 / hour"
            )
        );

        pageContent.getChildren().add(
            parkingCard(
                "Mall Premium Parking",
                "Covered parking sample listing",
                "\u20B960 / hour"
            )
        );
    }

    // MY BOOKINGS

    private static void showBookings() {

        addHeading(
            "My Bookings",
            "View your upcoming and previous parking reservations."
        );

        pageContent.getChildren().add(
            bookingCard(
                "City Center Parking",
                "Car  \u2022  Sample reservation",
                "Upcoming"
            )
        );

        pageContent.getChildren().add(
            bookingCard(
                "Mall Premium Parking",
                "Car  \u2022  Sample reservation",
                "Completed"
            )
        );
    }

    private static VBox bookingCard(
            String name,
            String details,
            String status) {

        VBox box = createCard();

        Label title = heading(name);

        Label subtitle = mutedLabel(details);

        Label statusLabel = new Label(
            "Status: " + status
        );

        statusLabel.setTextFill(
            Color.web(TEAL)
        );

        box.getChildren().addAll(
            title,
            subtitle,
            statusLabel
        );

        return box;
    }

    // FAVORITES

    private static void showFavorites() {

        addHeading(
            "Favorite Parking",
            "Your saved parking locations."
        );

        pageContent.getChildren().add(
            parkingCard(
                "City Center Parking",
                "Favorite sample location",
                "\u20B940 / hour"
            )
        );

        pageContent.getChildren().add(
            parkingCard(
                "Green Park Zone",
                "Favorite sample location",
                "\u20B930 / hour"
            )
        );
    }

    // PAYMENTS

    private static void showPayments() {

        addHeading(
            "Payments",
            "View your parking payment information."
        );

        pageContent.getChildren().add(
            statCard(
                "Sample Total Paid",
                "\u20B9850",
                "Demo value"
            )
        );

        VBox box = createCard();

        box.getChildren().addAll(
            heading("Recent Transactions"),
            mutedLabel(
                "City Center Parking  \u2022  \u20B940"
            ),
            new Separator(),
            mutedLabel(
                "Mall Premium Parking  \u2022  \u20B960"
            )
        );

        pageContent.getChildren().add(box);
    }

    // EXPENSE TRACKER

    private static void showExpenseTracker() {

        addHeading(
            "Expense Tracker",
            "Review your parking expenses."
        );

        pageContent.getChildren().add(
            statCard(
                "Monthly Expense",
                "\u20B9850",
                "Sample total"
            )
        );

        pageContent.getChildren().add(
            statCard(
                "Parking Visits",
                "12",
                "Sample monthly visits"
            )
        );

        VBox box = createCard();

        box.getChildren().addAll(
            heading("Expense Summary"),
            mutedLabel(
                "Parking charges: \u20B9700"
            ),
            mutedLabel(
                "Other charges: \u20B9150"
            )
        );

        pageContent.getChildren().add(box);
    }

    // MY PROFILE

   // MY PROFILE

private static void showProfile() {

    addHeading(
        "My Profile",
        "Manage your personal information and account details."
    );

    VBox profileCard = createCard();

    // PROFILE PICTURE

    Label profileHeading = heading("Profile Information");

    ImageView profileImage = new ImageView();

    profileImage.setFitWidth(115);
    profileImage.setFitHeight(115);
    profileImage.setPreserveRatio(false);

    profileImage.setStyle(
        "-fx-background-radius: 60;"
    );

    Label imagePlaceholder = new Label("No Photo");

    imagePlaceholder.setStyle(
        "-fx-text-fill: " + TEAL + ";"
    );

    VBox imageBox = new VBox(
        8,
        imagePlaceholder,
        profileImage
    );

    imageBox.setAlignment(Pos.CENTER);

    Button uploadButton = primaryButton(
        "Upload Profile Picture"
    );

    uploadButton.setOnAction(event -> {

        FileChooser fileChooser = new FileChooser();

        fileChooser.setTitle("Select Profile Picture");

        fileChooser.getExtensionFilters().add(
            new FileChooser.ExtensionFilter(
                "Image Files",
                "*.png",
                "*.jpg",
                "*.jpeg"
            )
        );

        File selectedFile =
            fileChooser.showOpenDialog(dashboardStage);

        if (selectedFile != null) {

            Image image = new Image(
                selectedFile.toURI().toString()
            );

            profileImage.setImage(image);

            imagePlaceholder.setVisible(false);
        }
    });

    // PERSONAL DETAILS

    TextField name = createTextField("Full Name");

    TextField email = createTextField("Email Address");

    TextField alternateEmail =
        createTextField("Alternate Email Address");

    TextField phone =
        createTextField("Phone Number");

    TextField alternatePhone =
        createTextField("Alternate Phone Number");

    // GENDER

    Label genderLabel = mutedLabel("Gender");

    ComboBox<String> gender = new ComboBox<>();

    gender.getItems().addAll(
        "Male",
        "Female",
        "Other",
        "Prefer not to say"
    );

    gender.setPromptText("Select Gender");
    gender.setMaxWidth(Double.MAX_VALUE);
    gender.setPrefHeight(42);

    // ADDRESS

    Label addressLabel = mutedLabel("Address");

    TextArea address = new TextArea();

    address.setPromptText(
        "Enter your complete address"
    );

    address.setPrefRowCount(4);
    address.setWrapText(true);

    address.setStyle(
        "-fx-control-inner-background: " + CARD_BG + ";" +
        "-fx-border-color: " + BORDER + ";" +
        "-fx-border-radius: 8;" +
        "-fx-background-radius: 8;"
    );

    // SAVE BUTTON

    Button save = primaryButton("Save Profile");

    Label message = new Label();

    message.setTextFill(Color.web(TEAL));

    message.setWrapText(true);

    save.setOnAction(event -> {

        if (name.getText().trim().isEmpty()
                || email.getText().trim().isEmpty()
                || phone.getText().trim().isEmpty()) {

            message.setText(
                "Please enter your name, email and phone number."
            );

        } else {

            message.setText(
                "Profile details saved successfully!"
            );
        }
    });

    // ADD ALL COMPONENTS

    profileCard.getChildren().addAll(
        profileHeading,
        imageBox,
        uploadButton,

        heading("Personal Details"),
        mutedLabel("Full Name"),
        name,

        mutedLabel("Email Address"),
        email,

        mutedLabel("Alternate Email"),
        alternateEmail,

        mutedLabel("Phone Number"),
        phone,

        mutedLabel("Alternate Phone Number"),
        alternatePhone,

        genderLabel,
        gender,

        addressLabel,
        address,

        save,
        message
    );

    pageContent.getChildren().add(profileCard);
}
    // NOTIFICATIONS

    private static void showNotifications() {

        addHeading(
            "Notifications",
            "Parking updates and account alerts."
        );

        pageContent.getChildren().add(
            notificationCard(
                "Booking Updates",
                "Your parking booking information appears here."
            )
        );

        pageContent.getChildren().add(
            notificationCard(
                "Payment Updates",
                "Payment notifications will appear here."
            )
        );

        pageContent.getChildren().add(
            notificationCard(
                "Parking Alerts",
                "Nearby parking notifications will appear here."
            )
        );
    }

    private static VBox notificationCard(
            String title,
            String description) {

        VBox box = createCard();

        box.getChildren().addAll(
            heading(title),
            mutedLabel(description)
        );

        return box;
    }

    // HELP AND SUPPORT

    private static void showHelp() {

        addHeading(
            "Help & Support",
            "How can we help you with ParkPilot?"
        );

        VBox box = createCard();

        TextField subject = createTextField(
            "Issue subject"
        );

        javafx.scene.control.TextArea details =
            new javafx.scene.control.TextArea();

        details.setPromptText(
            "Describe your issue"
        );

        details.setPrefRowCount(5);

        details.setWrapText(true);

        details.setStyle(
            "-fx-control-inner-background: " + CARD_BG + ";" +
            "-fx-border-color: " + BORDER + ";" +
            "-fx-border-radius: 8;" +
            "-fx-background-radius: 8;"
        );

        Button submit = primaryButton(
            "Submit Request"
        );

        Label message = new Label();

        message.setTextFill(
            Color.web(TEAL)
        );

        submit.setOnAction(event -> {

            if (subject.getText().trim().isEmpty()
                    || details.getText().trim().isEmpty()) {

                message.setText(
                    "Please enter the subject and issue details."
                );

            } else {

                message.setText(
                    "Demo support request submitted."
                );
            }
        });

        box.getChildren().addAll(
            heading("Contact Support"),
            subject,
            details,
            submit,
            message
        );

        pageContent.getChildren().add(box);
    }

    // PARKING CARD

    private static VBox parkingCard(
            String name,
            String details,
            String price) {

        VBox box = createCard();

        Label title = heading(name);

        Label subtitle = mutedLabel(details);

        Label priceLabel = new Label(price);

        priceLabel.setFont(
            Font.font(
                "Arial",
                FontWeight.BOLD,
                17
            )
        );

        priceLabel.setTextFill(
            Color.web(TEXT)
        );

        Button booking = primaryButton(
            "View Booking Options"
        );

        Label message = new Label();

        message.setTextFill(
            Color.web(TEAL)
        );

        message.setWrapText(true);

        booking.setOnAction(event ->
            message.setText(
                "Demo listing. Connect the real booking workflow here."
            )
        );

        box.getChildren().addAll(
            title,
            subtitle,
            priceLabel,
            booking,
            message
        );

        return box;
    }

    // REUSABLE HEADING

    private static void addHeading(
            String title,
            String description) {

        pageContent.getChildren().add(
            heading(title)
        );

        pageContent.getChildren().add(
            mutedLabel(description)
        );
    }

    // HEADING LABEL

    private static Label heading(String text) {

        Label label = new Label(text);

        label.setFont(
            Font.font(
                "Arial",
                FontWeight.BOLD,
                19
            )
        );

        label.setTextFill(
            Color.web(TEXT)
        );

        label.setWrapText(true);

        return label;
    }

    // MUTED LABEL

    private static Label mutedLabel(String text) {

        Label label = new Label(text);

        label.setFont(
            Font.font("Arial", 12)
        );

        label.setTextFill(
            Color.web(MUTED)
        );

        label.setWrapText(true);

        return label;
    }

    // CREATE CARD

    private static VBox createCard() {

        VBox box = new VBox(13);

        box.setPadding(
            new Insets(20)
        );

        box.setFillWidth(true);

        box.setMaxWidth(
            Double.MAX_VALUE
        );

        box.setStyle(
            "-fx-background-color: " + CARD_BG + ";" +
            "-fx-background-radius: 15;" +
            "-fx-border-color: " + BORDER + ";" +
            "-fx-border-radius: 15;" +
            "-fx-border-width: 1;"
        );

        return box;
    }

    // TEXT FIELD

    private static TextField createTextField(
            String prompt) {

        TextField field = new TextField();

        field.setPromptText(prompt);

        field.setPrefHeight(42);

        field.setStyle(
            "-fx-background-color: " + CARD_BG + ";" +
            "-fx-border-color: " + BORDER + ";" +
            "-fx-border-radius: 8;" +
            "-fx-background-radius: 8;" +
            "-fx-padding: 10;" +
            "-fx-text-fill: " + TEXT + ";" +
            "-fx-prompt-text-fill: " + MUTED + ";"
        );

        return field;
    }

    // GREEN BUTTON

    private static Button primaryButton(
            String text) {

        Button button = new Button(text);

        button.setFont(
            Font.font(
                "Arial",
                FontWeight.BOLD,
                12
            )
        );

        button.setTextFill(
            Color.WHITE
        );

        button.setPadding(
            new Insets(11, 17, 11, 17)
        );

        button.setCursor(
            Cursor.HAND
        );

        button.setStyle(
            "-fx-background-color: " + TEAL + ";" +
            "-fx-background-radius: 8;"
        );

        button.setOnMouseEntered(event -> {

            button.setStyle(
                "-fx-background-color: " + DARK_TEAL + ";" +
                "-fx-background-radius: 8;"
            );
        });

        button.setOnMouseExited(event -> {

            button.setStyle(
                "-fx-background-color: " + TEAL + ";" +
                "-fx-background-radius: 8;"
            );
        });

        return button;
    }
}