package src.com.parkandshop.view.admin;

//import src.com.parkandshop.view.Admin;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Separator;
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
import javafx.stage.Stage;

public class Admin {

    private static final String IVORY = "#F3EBDD";
    private static final String PAGE_BG = "#F8F4EB";
    private static final String CARD = "#FFFEFA";
    private static final String TEAL = "#176D73";
    private static final String DARK_TEAL = "#11565B";
    private static final String TEXT = "#263A3D";
    private static final String MUTED = "#718080";
    private static final String BORDER = "#D9E4DE";
    private static final String ACTIVE = "#D9EAE0";

    private static final String[] MENU = {
        "Admin Overview",
        "Users",
        "Parking Owners",
        "Parking Verification",
        "Parking Locations",
        "Bookings",
        "Payments",
        "Service Providers",
        "Reports",
        "Activity Logs"
    };

    private static final String[] ICONS = {
        "\u2302", "\u263A", "\u2659", "\u2713", "\u2316",
        "\u2637", "\u20B9", "\u2699", "\u25A4", "\u25F7"
    };

    private static Stage stage;
    private static VBox pageContent;
    private static VBox sidebar;
    private static Label pageTitle;
    private static Label pageSubtitle;

    public static void show(Stage primaryStage) {
        stage = primaryStage;

        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: " + PAGE_BG + ";");

        sidebar = createSidebar();

        VBox header = createHeader();

        pageContent = new VBox(18);
        pageContent.setPadding(new Insets(25));
        pageContent.setFillWidth(true);
        pageContent.setStyle("-fx-background-color: " + PAGE_BG + ";");

        ScrollPane scroll = new ScrollPane(pageContent);
        scroll.setFitToWidth(true);
        scroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scroll.setStyle(
            "-fx-background: " + PAGE_BG + ";" +
            "-fx-background-color: " + PAGE_BG + ";" +
            "-fx-border-color: transparent;"
        );

        VBox main = new VBox(header, scroll);
        VBox.setVgrow(scroll, Priority.ALWAYS);
        main.setMinWidth(0);

        root.setLeft(sidebar);
        root.setCenter(main);

        Scene scene = new Scene(root, 1250, 780);

        stage.setTitle("ParkPilot - Admin Dashboard");
        stage.setScene(scene);
        stage.setMinWidth(1000);
        stage.setMinHeight(650);
        stage.setMaximized(true);
        stage.show();

        showPage("Admin Overview");
    }

    // --------------------------------------------------
    // SIDEBAR
    // --------------------------------------------------

    private static VBox createSidebar() {
        VBox side = new VBox(0);
        side.setPrefWidth(245);
        side.setMinWidth(220);
        side.setMaxWidth(245);
        side.setFillWidth(true);
        side.setPadding(new Insets(24, 13, 16, 13));
        side.setStyle(
            "-fx-background-color: " + IVORY + ";" +
            "-fx-border-color: transparent " + BORDER +
            " transparent transparent;" +
            "-fx-border-width: 0 1 0 0;"
        );

        Label logo = new Label("PARKPILOT");
        logo.setFont(Font.font("Arial", FontWeight.EXTRA_BOLD, 23));
        logo.setTextFill(Color.web(TEAL));

        Label tagline = new Label("ADMINISTRATION");
        tagline.setFont(Font.font("Arial", FontWeight.BOLD, 10));
        tagline.setTextFill(Color.web(MUTED));

        VBox brand = new VBox(4, logo, tagline);
        brand.setPadding(new Insets(0, 8, 22, 8));

        Separator divider = new Separator();
        divider.setStyle("-fx-background-color: " + BORDER + ";");

        VBox menuBox = new VBox(5);
        menuBox.setPadding(new Insets(18, 0, 10, 0));
        menuBox.setFillWidth(true);

        for (int i = 0; i < MENU.length; i++) {
            menuBox.getChildren().add(
                createMenuButton(MENU[i], ICONS[i])
            );
        }

        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);

        Label account = new Label("\u25CF  Administrator");
        account.setFont(Font.font("Arial", FontWeight.BOLD, 12));
        account.setTextFill(Color.web(TEAL));
        account.setPadding(new Insets(12, 8,0,0));

        Button logout = new Button("\u2190  Logout");
        logout.setMaxWidth(Double.MAX_VALUE);
        logout.setPadding(new Insets(12));
        logout.setFont(Font.font("Arial", FontWeight.BOLD, 12));
        logout.setTextFill(Color.web(TEAL));
        logout.setCursor(Cursor.HAND);
        logout.setStyle(
            "-fx-background-color: #D9EAE5;" +
            "-fx-background-radius: 9;"
        );

        logout.setOnAction(event -> {
            new Admin().show(stage);
        });

        side.getChildren().addAll(
            brand, divider, menuBox, spacer, account, logout
        );

        return side;
    }

    private static Button createMenuButton(
            String title, String icon) {

        Label iconLabel = new Label(icon);
        iconLabel.setMinWidth(24);
        iconLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        iconLabel.setTextFill(Color.web(TEAL));

        Label text = new Label(title);
        text.setFont(Font.font("Arial", 12));
        text.setTextFill(Color.web(TEXT));
        text.setWrapText(true);

        HBox row = new HBox(9, iconLabel, text);
        row.setAlignment(Pos.CENTER_LEFT);

        Button button = new Button();
        button.setGraphic(row);
        button.setUserData(title);
        button.setAlignment(Pos.CENTER_LEFT);
        button.setMaxWidth(Double.MAX_VALUE);
        button.setPadding(new Insets(12, 9, 12, 9));
        button.setCursor(Cursor.HAND);
        button.setStyle(
            "-fx-background-color: transparent;" +
            "-fx-background-radius: 9;"
        );

        button.setOnAction(event -> showPage(title));

        button.setOnMouseEntered(event -> {
            if (!title.equals(currentPage())) {
                button.setStyle(
                    "-fx-background-color: #E8E0CF;" +
                    "-fx-background-radius: 9;"
                );
            }
        });

        button.setOnMouseExited(event -> {
            if (!title.equals(currentPage())) {
                button.setStyle(
                    "-fx-background-color: transparent;" +
                    "-fx-background-radius: 9;"
                );
            }
        });

        return button;
    }

    private static String currentPage() {
        return pageTitle == null
            ? "Admin Overview"
            : pageTitle.getText();
    }

    private static void updateSelection(String selected) {
        if (sidebar == null) {
            return;
        }

        for (Node node : sidebar.getChildren()) {
            if (node instanceof VBox) {
                VBox box = (VBox) node;

                for (Node child : box.getChildren()) {
                    if (child instanceof Button) {
                        Button button = (Button) child;
                        Object data = button.getUserData();

                        if (data == null) {
                            continue;
                        }

                        if (selected.equals(data.toString())) {
                            button.setStyle(
                                "-fx-background-color: " + ACTIVE + ";" +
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

    // --------------------------------------------------
    // HEADER
    // --------------------------------------------------

    private static VBox createHeader() {
        pageTitle = new Label("Admin Overview");
        pageTitle.setFont(Font.font("Arial", FontWeight.BOLD, 25));
        pageTitle.setTextFill(Color.web(TEXT));

        pageSubtitle = new Label(
            "Monitor your ParkPilot operations"
        );
        pageSubtitle.setFont(Font.font("Arial", 12));
        pageSubtitle.setTextFill(Color.web(MUTED));

        VBox titles = new VBox(5, pageTitle, pageSubtitle);

        Button activity = new Button("Activity Logs");
        activity.setFont(Font.font("Arial", FontWeight.BOLD, 12));
        activity.setTextFill(Color.web(TEAL));
        activity.setPadding(new Insets(11, 14, 11, 14));
        activity.setCursor(Cursor.HAND);
        activity.setStyle(
            "-fx-background-color: #D9EAE5;" +
            "-fx-background-radius: 9;"
        );
        activity.setOnAction(event -> showPage("Activity Logs"));

        Button account = new Button("Admin Account");
        account.setFont(Font.font("Arial", FontWeight.BOLD, 12));
        account.setTextFill(Color.WHITE);
        account.setPadding(new Insets(11, 15, 11, 15));
        account.setCursor(Cursor.HAND);
        account.setStyle(
            "-fx-background-color: " + TEAL + ";" +
            "-fx-background-radius: 9;"
        );
        account.setOnAction(event -> showPage("Admin Overview"));

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        HBox actions = new HBox(10, activity, account);
        actions.setAlignment(Pos.CENTER_RIGHT);

        HBox header = new HBox(18, titles, spacer, actions);
        header.setAlignment(Pos.CENTER_LEFT);
        header.setPadding(new Insets(18, 25, 18, 25));
        header.setStyle(
            "-fx-background-color: " + CARD + ";" +
            "-fx-border-color: transparent transparent " + BORDER +
            " transparent;" +
            "-fx-border-width: 0 0 1 0;"
        );

        return new VBox(header);
    }

    // --------------------------------------------------
    // PAGE ROUTER
    // --------------------------------------------------

    private static void showPage(String page) {
        pageTitle.setText(page);
        pageSubtitle.setText("ParkPilot  \u2022  " + page);
        pageContent.getChildren().clear();

        switch (page) {
            case "Admin Overview":
                showOverview();
                break;

            case "Users":
                showUsers();
                break;

            case "Parking Owners":
                showParkingOwners();
                break;

            case "Parking Verification":
                showVerification();
                break;

            case "Parking Locations":
                showLocations();
                break;

            case "Bookings":
                showBookings();
                break;

            case "Payments":
                showPayments();
                break;

            case "Service Providers":
                showServiceProviders();
                break;

            case "Reports":
                showReports();
                break;

            case "Activity Logs":
                showActivityLogs();
                break;

            default:
                showOverview();
        }

        updateSelection(page);
    }

    // --------------------------------------------------
    // ADMIN OVERVIEW
    // --------------------------------------------------

    private static void showOverview() {
        addHeading(
            "Admin Overview",
            "A quick summary of the parking management system."
        );

        GridPane stats = new GridPane();
        stats.setHgap(14);
        stats.setVgap(14);

        for (int i = 0; i < 4; i++) {
            ColumnConstraints column = new ColumnConstraints();
            column.setPercentWidth(25);
            column.setHgrow(Priority.ALWAYS);
            stats.getColumnConstraints().add(column);
        }

        stats.add(statCard("Total Users", "1,248", "Sample data"), 0, 0);
        stats.add(statCard("Parking Owners", "86", "Sample data"), 1, 0);
        stats.add(statCard("Active Bookings", "214", "Sample data"), 2, 0);
        stats.add(statCard("Total Revenue", "\u20B912,400", "Sample data"), 3, 0);

        pageContent.getChildren().add(stats);

        addHeading(
            "Management Overview",
            "Quick access to the main admin operations."
        );

        GridPane shortcuts = new GridPane();
        shortcuts.setHgap(14);
        shortcuts.setVgap(14);

        for (int i = 0; i < 3; i++) {
            ColumnConstraints column = new ColumnConstraints();
            column.setPercentWidth(100.0 / 3.0);
            column.setHgrow(Priority.ALWAYS);
            shortcuts.getColumnConstraints().add(column);
        }

        shortcuts.add(shortcutCard(
            "User Management",
            "Review and manage registered users.",
            "Users"
        ), 0, 0);

        shortcuts.add(shortcutCard(
            "Parking Verification",
            "Review owner parking submissions.",
            "Parking Verification"
        ), 1, 0);

        shortcuts.add(shortcutCard(
            "Booking Management",
            "Review parking booking records.",
            "Bookings"
        ), 2, 0);

        pageContent.getChildren().add(shortcuts);

        VBox recent = createCard();
        recent.getChildren().addAll(
            heading("Recent Activity"),
            activityRow("User Registration", "New user registered", "Today"),
            new Separator(),
            activityRow("Parking Request", "Verification pending", "Today"),
            new Separator(),
            activityRow("Booking Update", "Sample booking record", "Yesterday")
        );

        pageContent.getChildren().add(recent);
    }

    private static VBox shortcutCard(
            String title, String description, String destination) {

        VBox box = createCard();
        box.getChildren().addAll(
            heading(title),
            mutedLabel(description)
        );

        Button open = primaryButton("Open Section");
        open.setOnAction(event -> showPage(destination));
        box.getChildren().add(open);

        return box;
    }

    // --------------------------------------------------
    // USERS
    // --------------------------------------------------

    private static void showUsers() {
        addHeading(
            "User Management",
            "Review user records and account status."
        );

        HBox searchRow = new HBox(10);
        searchRow.setAlignment(Pos.CENTER_LEFT);

        javafx.scene.control.TextField search = createTextField(
            "Search by user name or email"
        );
        HBox.setHgrow(search, Priority.ALWAYS);

        Button searchButton = primaryButton("Search");
        Label message = mutedLabel("");

        searchButton.setOnAction(event ->
            message.setText(
                search.getText().trim().isEmpty()
                    ? "Enter a name or email to search."
                    : "Demo search: " + search.getText().trim()
            )
        );

        searchRow.getChildren().addAll(search, searchButton);
        pageContent.getChildren().add(searchRow);

        VBox table = createCard();
        table.getChildren().add(tableHeader(
            "User", "Email", "Status", "Action"
        ));

        table.getChildren().add(userRow(
            "Aarav Sharma", "aarav@example.com", "Active"
        ));
        table.getChildren().add(userRow(
            "Priya Patil", "priya@example.com", "Active"
        ));
        table.getChildren().add(userRow(
            "Rahul Mehta", "rahul@example.com", "Pending"
        ));

        pageContent.getChildren().addAll(table, message);
    }

    private static HBox userRow(
            String name, String email, String status) {

        Label user = new Label(name);
        Label mail = new Label(email);
        Label state = new Label(status);
        styleStatus(state);

        Button action = smallButton("View");
        action.setOnAction(event ->
            showMessage("User details", name + " — " + email)
        );

        HBox row = tableRow(user, mail, state, action);
        return row;
    }

    // --------------------------------------------------
    // PARKING OWNERS
    // --------------------------------------------------

    private static void showParkingOwners() {
        addHeading(
            "Parking Owners",
            "Manage parking owner accounts."
        );

        VBox box = createCard();
        box.getChildren().add(tableHeader(
            "Owner", "Location", "Status", "Action"
        ));

        box.getChildren().add(ownerRow(
            "City Center Owner", "Central Area", "Verified"
        ));
        box.getChildren().add(ownerRow(
            "Mall Parking Owner", "Mall District", "Pending"
        ));
        box.getChildren().add(ownerRow(
            "Green Park Owner", "Green Park", "Verified"
        ));

        pageContent.getChildren().add(box);
    }

    private static HBox ownerRow(
            String owner, String location, String status) {

        Label name = new Label(owner);
        Label place = new Label(location);
        Label state = new Label(status);
        styleStatus(state);

        Button view = smallButton("View");
        view.setOnAction(event ->
            showMessage("Parking Owner", owner + " — " + location)
        );

        return tableRow(name, place, state, view);
    }

    // --------------------------------------------------
    // PARKING VERIFICATION
    // --------------------------------------------------

    private static void showVerification() {
        addHeading(
            "Parking Verification",
            "Review parking submissions awaiting approval."
        );

        pageContent.getChildren().add(verificationCard(
            "City Center Parking", "Central Area"
        ));

        pageContent.getChildren().add(verificationCard(
            "Mall Premium Parking", "Mall District"
        ));

        pageContent.getChildren().add(verificationCard(
            "Green Park Zone", "Green Park"
        ));
    }

    private static VBox verificationCard(
            String name, String location) {

        VBox box = createCard();

        Label state = new Label("Pending Verification");
        state.setTextFill(Color.web("#946200"));
        state.setFont(Font.font("Arial", FontWeight.BOLD, 11));

        HBox actions = new HBox(10);
        actions.setAlignment(Pos.CENTER_LEFT);

        Button approve = primaryButton("Approve");
        Button reject = smallButton("Reject");

        Label message = mutedLabel("");

        approve.setOnAction(event -> {
            state.setText("Approved");
            state.setTextFill(Color.web(TEAL));
            message.setText("Demo status updated to approved.");
        });

        reject.setOnAction(event -> {
            state.setText("Rejected");
            state.setTextFill(Color.web("#B42318"));
            message.setText("Demo status updated to rejected.");
        });

        actions.getChildren().addAll(approve, reject);

        box.getChildren().addAll(
            heading(name),
            mutedLabel("Location: " + location),
            state,
            actions,
            message
        );

        return box;
    }

    // --------------------------------------------------
    // PARKING LOCATIONS
    // --------------------------------------------------

    private static void showLocations() {
        addHeading(
            "Parking Locations",
            "Review registered parking locations."
        );

        pageContent.getChildren().add(parkingLocationCard(
            "City Center Parking", "Central Area", "24 sample slots"
        ));

        pageContent.getChildren().add(parkingLocationCard(
            "Mall Premium Parking", "Mall District", "42 sample slots"
        ));

        pageContent.getChildren().add(parkingLocationCard(
            "Green Park Zone", "Green Park", "18 sample slots"
        ));
    }

    private static VBox parkingLocationCard(
            String name, String location, String slots) {

        VBox box = createCard();
        box.getChildren().addAll(
            heading(name),
            mutedLabel("Location: " + location),
            mutedLabel("Capacity: " + slots)
        );

        Button view = primaryButton("View Location");
        view.setOnAction(event ->
            showMessage(name, location + " — " + slots)
        );

        box.getChildren().add(view);
        return box;
    }

    // --------------------------------------------------
    // BOOKINGS
    // --------------------------------------------------

    private static void showBookings() {
        addHeading(
            "Booking Management",
            "Review parking reservation records."
        );

        VBox box = createCard();
        box.getChildren().add(tableHeader(
            "Parking", "Booking ID", "Status", "Action"
        ));

        box.getChildren().add(bookingRow(
            "City Center Parking", "BK-1001", "Confirmed"
        ));

        box.getChildren().add(bookingRow(
            "Mall Premium Parking", "BK-1002", "Pending"
        ));

        box.getChildren().add(bookingRow(
            "Green Park Zone", "BK-1003", "Completed"
        ));

        pageContent.getChildren().add(box);
    }

    private static HBox bookingRow(
            String parking, String id, String status) {

        Label location = new Label(parking);
        Label bookingId = new Label(id);
        Label state = new Label(status);
        styleStatus(state);

        Button view = smallButton("View");
        view.setOnAction(event ->
            showMessage("Booking Details", id + " — " + parking)
        );

        return tableRow(location, bookingId, state, view);
    }

    // --------------------------------------------------
    // PAYMENTS
    // --------------------------------------------------

    private static void showPayments() {
        addHeading(
            "Payment Management",
            "Review payment summaries and transaction records."
        );

        GridPane stats = new GridPane();
        stats.setHgap(14);

        for (int i = 0; i < 3; i++) {
            ColumnConstraints column = new ColumnConstraints();
            column.setPercentWidth(100.0 / 3.0);
            column.setHgrow(Priority.ALWAYS);
            stats.getColumnConstraints().add(column);
        }

        stats.add(statCard(
            "Sample Revenue", "\u20B912,400", "Demo total"
        ), 0, 0);

        stats.add(statCard(
            "Transactions", "186", "Demo count"
        ), 1, 0);

        stats.add(statCard(
            "Pending Payments", "\u20B9800", "Demo total"
        ), 2, 0);

        pageContent.getChildren().add(stats);

        VBox box = createCard();
        box.getChildren().addAll(
            heading("Recent Payments"),
            paymentRow("City Center Parking", "\u20B940", "Paid"),
            new Separator(),
            paymentRow("Mall Premium Parking", "\u20B960", "Paid"),
            new Separator(),
            paymentRow("Green Park Zone", "\u20B930", "Pending")
        );

        pageContent.getChildren().add(box);
    }

    private static HBox paymentRow(
            String location, String amount, String status) {

        Label name = new Label(location);
        Label value = new Label(amount);
        Label state = new Label(status);
        styleStatus(state);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        HBox row = new HBox(10, name, spacer, value, state);
        row.setAlignment(Pos.CENTER_LEFT);
        return row;
    }

    // --------------------------------------------------
    // SERVICE PROVIDERS
    // --------------------------------------------------

    private static void showServiceProviders() {
        addHeading(
            "Service Providers",
            "Review providers and parking support services."
        );

        pageContent.getChildren().add(providerCard(
            "EV Charging", "Charging station service", "Active"
        ));

        pageContent.getChildren().add(providerCard(
            "Cleaning Services", "Parking area cleaning", "Active"
        ));

        pageContent.getChildren().add(providerCard(
            "Repair Services", "Vehicle assistance service", "Pending"
        ));
    }

    private static VBox providerCard(
            String name, String description, String status) {

        VBox box = createCard();

        Label state = new Label(status);
        styleStatus(state);

        Button view = smallButton("View Details");
        view.setOnAction(event ->
            showMessage(name, description + " — " + status)
        );

        box.getChildren().addAll(
            heading(name), mutedLabel(description), state, view
        );

        return box;
    }

    // --------------------------------------------------
    // REPORTS
    // --------------------------------------------------

    private static void showReports() {
        addHeading(
            "Reports & Analytics",
            "Review summary reports for parking operations."
        );

        pageContent.getChildren().add(reportCard(
            "Revenue Report",
            "Review sample revenue and payment summaries."
        ));

        pageContent.getChildren().add(reportCard(
            "Booking Report",
            "Review sample booking and reservation totals."
        ));

        pageContent.getChildren().add(reportCard(
            "Parking Usage Report",
            "Review sample parking usage information."
        ));
    }

    private static VBox reportCard(
            String title, String description) {

        VBox box = createCard();

        Button generate = primaryButton("Generate Sample Report");
        Label message = mutedLabel("");

        generate.setOnAction(event ->
            message.setText(
                "Demo report request created: " + title
            )
        );

        box.getChildren().addAll(
            heading(title),
            mutedLabel(description),
            generate,
            message
        );

        return box;
    }

    // --------------------------------------------------
    // ACTIVITY LOGS
    // --------------------------------------------------

    private static void showActivityLogs() {
        addHeading(
            "Activity Logs",
            "Review sample events in the admin panel."
        );

        VBox box = createCard();
        box.getChildren().addAll(
            heading("Recent Activity"),
            activityRow("Admin Login", "Admin opened dashboard", "Today"),
            new Separator(),
            activityRow("User Registration", "New user record", "Today"),
            new Separator(),
            activityRow("Parking Verification", "Review required", "Today"),
            new Separator(),
            activityRow("Payment Record", "Sample transaction", "Yesterday")
        );

        pageContent.getChildren().add(box);
    }

    private static HBox activityRow(
            String title, String description, String time) {

        VBox details = new VBox(
            4, headingSmall(title), mutedLabel(description)
        );

        Label timeLabel = mutedLabel(time);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        HBox row = new HBox(12, details, spacer, timeLabel);
        row.setAlignment(Pos.CENTER_LEFT);
        return row;
    }

    // --------------------------------------------------
    // SHARED UI COMPONENTS
    // --------------------------------------------------

    private static void addHeading(
            String title, String description) {

        pageContent.getChildren().add(heading(title));
        pageContent.getChildren().add(mutedLabel(description));
    }

    private static Label heading(String text) {
        Label label = new Label(text);
        label.setFont(Font.font("Arial", FontWeight.BOLD, 19));
        label.setTextFill(Color.web(TEXT));
        label.setWrapText(true);
        return label;
    }

    private static Label headingSmall(String text) {
        Label label = new Label(text);
        label.setFont(Font.font("Arial", FontWeight.BOLD, 13));
        label.setTextFill(Color.web(TEXT));
        label.setWrapText(true);
        return label;
    }

    private static Label mutedLabel(String text) {
        Label label = new Label(text);
        label.setFont(Font.font("Arial", 12));
        label.setTextFill(Color.web(MUTED));
        label.setWrapText(true);
        return label;
    }

    private static VBox createCard() {
        VBox box = new VBox(13);
        box.setPadding(new Insets(20));
        box.setFillWidth(true);
        box.setMaxWidth(Double.MAX_VALUE);
        box.setStyle(
            "-fx-background-color: " + CARD + ";" +
            "-fx-background-radius: 15;" +
            "-fx-border-color: " + BORDER + ";" +
            "-fx-border-radius: 15;" +
            "-fx-border-width: 1;"
        );
        return box;
    }

    private static VBox statCard(
            String title, String value, String description) {

        VBox box = createCard();

        Label titleLabel = mutedLabel(title);

        Label valueLabel = new Label(value);
        valueLabel.setFont(Font.font("Arial", FontWeight.BOLD, 23));
        valueLabel.setTextFill(Color.web(TEAL));
        valueLabel.setWrapText(true);

        box.getChildren().addAll(
            titleLabel, valueLabel, mutedLabel(description)
        );

        box.setMaxWidth(Double.MAX_VALUE);
        GridPane.setHgrow(box, Priority.ALWAYS);

        return box;
    }

    private static HBox tableHeader(
            String first, String second, String third, String fourth) {

        Label a = tableLabel(first, true);
        Label b = tableLabel(second, true);
        Label c = tableLabel(third, true);
        Label d = tableLabel(fourth, true);

        HBox row = tableRow(a, b, c, d);
        row.setPadding(new Insets(10, 8, 12, 8));
        row.setStyle(
            "-fx-background-color: " + IVORY + ";" +
            "-fx-background-radius: 8;"
        );

        return row;
    }

    private static HBox tableRow(
            Node first, Node second, Node third, Node fourth) {

        HBox row = new HBox(10);
        row.setAlignment(Pos.CENTER_LEFT);
        row.setPadding(new Insets(11, 8, 11, 8));

        HBox.setHgrow(first, Priority.ALWAYS);
        HBox.setHgrow(second, Priority.ALWAYS);
        HBox.setHgrow(third, Priority.ALWAYS);

        first.setManaged(true);
        second.setManaged(true);
        third.setManaged(true);

        if (first instanceof Label) {
            ((Label) first).setMaxWidth(Double.MAX_VALUE);
        }
        if (second instanceof Label) {
            ((Label) second).setMaxWidth(Double.MAX_VALUE);
        }
        if (third instanceof Label) {
            ((Label) third).setMaxWidth(Double.MAX_VALUE);
        }

        row.getChildren().addAll(first, second, third, fourth);
        return row;
    }

    private static Label tableLabel(String text, boolean bold) {
        Label label = new Label(text);
        label.setFont(Font.font(
            "Arial",
            bold ? FontWeight.BOLD : FontWeight.NORMAL,
            11
        ));
        label.setTextFill(Color.web(TEXT));
        label.setWrapText(true);
        return label;
    }

    private static void styleStatus(Label label) {
        label.setFont(Font.font("Arial", FontWeight.BOLD, 11));
        label.setTextFill(Color.web(TEAL));
        label.setWrapText(true);
    }

    private static Button primaryButton(String text) {
        Button button = new Button(text);
        button.setFont(Font.font("Arial", FontWeight.BOLD, 12));
        button.setTextFill(Color.WHITE);
        button.setPadding(new Insets(11, 16, 11, 16));
        button.setCursor(Cursor.HAND);
        button.setStyle(
            "-fx-background-color: " + TEAL + ";" +
            "-fx-background-radius: 8;"
        );

        button.setOnMouseEntered(event ->
            button.setStyle(
                "-fx-background-color: " + DARK_TEAL + ";" +
                "-fx-background-radius: 8;"
            )
        );

        button.setOnMouseExited(event ->
            button.setStyle(
                "-fx-background-color: " + TEAL + ";" +
                "-fx-background-radius: 8;"
            )
        );

        return button;
    }

    private static Button smallButton(String text) {
        Button button = new Button(text);
        button.setFont(Font.font("Arial", FontWeight.BOLD, 11));
        button.setTextFill(Color.web(TEAL));
        button.setPadding(new Insets(8, 12, 8, 12));
        button.setCursor(Cursor.HAND);
        button.setStyle(
            "-fx-background-color: #D9EAE5;" +
            "-fx-background-radius: 7;"
        );
        return button;
    }

    private static javafx.scene.control.TextField createTextField(
            String prompt) {

        javafx.scene.control.TextField field =
            new javafx.scene.control.TextField();

        field.setPromptText(prompt);
        field.setPrefHeight(42);
        field.setStyle(
            "-fx-background-color: " + CARD + ";" +
            "-fx-border-color: " + BORDER + ";" +
            "-fx-border-radius: 8;" +
            "-fx-background-radius: 8;" +
            "-fx-padding: 0 12;" +
            "-fx-text-fill: " + TEXT + ";" +
            "-fx-prompt-text-fill: " + MUTED + ";"
        );

        return field;
    }

    private static void showMessage(
            String title, String message) {

        javafx.scene.control.Alert alert =
            new javafx.scene.control.Alert(
                javafx.scene.control.Alert.AlertType.INFORMATION
            );

        alert.setTitle("ParkPilot Admin");
        alert.setHeaderText(title);
        alert.setContentText(message);
        alert.showAndWait();
    }
}