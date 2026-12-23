/* 
package src.com.parkandshop.view.owner;

import javafx.animation.*;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.collections.*;
import javafx.geometry.*;
import javafx.scene.*;
import javafx.scene.chart.*;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.File;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class OwnerDashboard extends Application {

    // =====================================================
    // GLAMOROUS GLASSY VIOLET THEME (SIDEBAR REMAINS DARK VIOLET)
    // =====================================================

    private static final String SIDEBAR = "#24143F";
    private static final String SIDEBAR_HOVER = "#49306D";
    private static final String PURPLE = "#8049D6";
    private static final String PURPLE_DARK = "#542B91";
    private static final String PURPLE_LIGHT = "#E4D5FA";
    private static final String TEXT_DARK = "#111827";
    private static final String GREEN = "#065F46";
    private static final String RED = "#D84D68";
    private static final String ORANGE = "#D97706";

    private StackPane appContainer;
    private BorderPane root;
    private VBox pageContent;
    private VBox menuContainer;
    private Label toastLabel;

    private Label pageTitle;
    private Label pageSubtitle;
    private Label headerDate;

    private Stage mainStage;

    // Track active analytics animations so they stop cleanly when changing pages
    private final List<Animation> activeChartAnimations = new ArrayList<>();

    private String currentPage = "Overview";
    private String ownerName = "Parking Business Owner";
    private String ownerEmail = "owner@example.com";
    private String ownerPhone = "";
    private String businessName = "ParkPilot Parking";
    private String ownerAddress = "";
    private Image profileImage;

    // =====================================================
    // APPLICATION DATA
    // =====================================================

    private final ObservableList<ParkingLocation> locations = FXCollections.observableArrayList();
    private final ObservableList<Booking> bookings = FXCollections.observableArrayList();
    private final ObservableList<Staff> staffMembers = FXCollections.observableArrayList();
    private final ObservableList<Maintenance> maintenanceList = FXCollections.observableArrayList();
    private final ObservableList<Review> reviews = FXCollections.observableArrayList();
    private final ObservableList<QueueEntry> waitingQueue = FXCollections.observableArrayList();
    private final ObservableList<Invoice> invoices = FXCollections.observableArrayList();
    private final ObservableList<String> notifications = FXCollections.observableArrayList();

    private int totalBookings = 186;
    private int totalEntries = 94;
    private int totalExits = 68;
    private int marketplaceCommission = 8;
    private double totalRevenue = 48250;

    // =====================================================
    // START
    // =====================================================

    @Override
    public void start(Stage stage) {
        mainStage = stage;
        initializeSampleData();

        root = new BorderPane();
        root.setStyle("-fx-background-color: linear-gradient(to bottom right, #E2D1FF 0%, #D4BCFA 45%, #EBDFFF 100%);");

        createSidebar();
        createMainLayout();

        // Floating animated toast notification overlay
        toastLabel = new Label();
        toastLabel.setVisible(false);
        toastLabel.setOpacity(0);
        toastLabel.setMouseTransparent(true);
        StackPane.setAlignment(toastLabel, Pos.BOTTOM_RIGHT);
        StackPane.setMargin(toastLabel, new Insets(0, 28, 28, 0));

        appContainer = new StackPane(root, toastLabel);

        Scene scene = new Scene(appContainer, 1536, 900);

        stage.setTitle("ParkPilot | Owner Dashboard");
        stage.setMinWidth(1150);
        stage.setMinHeight(680);
        stage.setMaximized(true);
        stage.setScene(scene);
        stage.show();

        navigateTo("Overview");
    }

    // =====================================================
    // SAMPLE DATA
    // =====================================================

    private void initializeSampleData() {
        locations.addAll(
                new ParkingLocation("PARK001", "Phoenix Mall Parking", "Viman Nagar, Pune", 120, 37, 30, "Verified"),
                new ParkingLocation("PARK002", "City Central Parking", "FC Road, Pune", 80, 22, 25, "Verified"),
                new ParkingLocation("PARK003", "Business Square", "Baner, Pune", 100, 61, 35, "Pending"),
                new ParkingLocation("PARK004", "Airport Smart Parking", "Viman Nagar, Pune", 150, 91, 50, "Verified")
        );

        bookings.addAll(
                new Booking("BK1001", "Rahul Sharma", "MH12AB1234", "Phoenix Mall Parking", "Car", 250, "Confirmed", "10:30 AM"),
                new Booking("BK1002", "Priya Patil", "MH14CD5678", "City Central Parking", "Car", 180, "Pending", "11:15 AM"),
                new Booking("BK1003", "Amit Joshi", "MH12EF9012", "Business Square", "Bike", 100, "Confirmed", "12:00 PM"),
                new Booking("BK1004", "Sneha Kulkarni", "MH12GH3456", "Airport Smart Parking", "Car", 400, "Completed", "09:00 AM"),
                new Booking("BK1005", "Rohit More", "MH12JK7890", "Phoenix Mall Parking", "SUV", 300, "Cancelled", "01:00 PM")
        );

        staffMembers.addAll(
                new Staff("ST001", "Aakash Pawar", "Parking Supervisor", "9876543210", "Active"),
                new Staff("ST002", "Neha Shah", "Gate Operator", "9876543211", "Active"),
                new Staff("ST003", "Vikas More", "Security Staff", "9876543212", "Active"),
                new Staff("ST004", "Riya Deshmukh", "Billing Executive", "9876543213", "On Leave")
        );

        maintenanceList.addAll(
                new Maintenance("MT001", "Phoenix Mall Parking", "Gate Barrier", "High", "Pending"),
                new Maintenance("MT002", "City Central Parking", "CCTV Camera", "Medium", "In Progress"),
                new Maintenance("MT003", "Airport Smart Parking", "EV Charger", "High", "Completed")
        );

        reviews.addAll(
                new Review("Rahul Sharma", "Phoenix Mall Parking", 5, "Excellent parking and security."),
                new Review("Priya Patil", "City Central Parking", 4, "Good service and convenient location."),
                new Review("Amit Joshi", "Business Square", 3, "Waiting time was slightly high.")
        );

        waitingQueue.addAll(
                new QueueEntry("Q001", "Karan Mehta", "MH12LM1111", "Car", "Waiting"),
                new QueueEntry("Q002", "Pooja Shah", "MH12NO2222", "SUV", "Waiting"),
                new QueueEntry("Q003", "Sahil Patil", "MH12PQ3333", "Bike", "Waiting")
        );

        invoices.addAll(
                new Invoice("INV001", "Rahul Sharma", 250, "Paid"),
                new Invoice("INV002", "Priya Patil", 180, "Pending"),
                new Invoice("INV003", "Sneha Kulkarni", 400, "Paid")
        );

        notifications.addAll(
                "New parking reservation received",
                "Phoenix Mall occupancy is above 65%",
                "EV charger maintenance required",
                "Monthly revenue report is ready"
        );
    }

    // =====================================================
    // SIDEBAR (310px, DARK VIOLET, ANIMATED LOGO)
    // =====================================================

    private void createSidebar() {
        VBox sidebar = new VBox(0);
        sidebar.setPrefWidth(310);
        sidebar.setMinWidth(310);
        sidebar.setMaxWidth(310);
        sidebar.setStyle("-fx-background-color:" + SIDEBAR + ";");

        HBox brand = new HBox(14);
        brand.setAlignment(Pos.CENTER_LEFT);
        brand.setPadding(new Insets(26, 20, 26, 24));

        Label logo = new Label("P");
        logo.setPrefSize(50, 50);
        logo.setAlignment(Pos.CENTER);
        logo.setStyle(
                "-fx-background-color: linear-gradient(to bottom right, #9333EA, " + PURPLE + ");" +
                "-fx-background-radius: 14;" +
                "-fx-text-fill: #FFFFFF;" +
                "-fx-font-family: 'Arial';" +
                "-fx-font-size: 27px;" +
                "-fx-font-weight: bold;"
        );
        logo.setEffect(new DropShadow(14, Color.rgb(147, 51, 234, 0.55)));

        // Continuous gentle breathing pulse on the brand logo
        ScaleTransition logoPulse = new ScaleTransition(Duration.seconds(1.8), logo);
        logoPulse.setFromX(0.96); logoPulse.setFromY(0.96);
        logoPulse.setToX(1.06); logoPulse.setToY(1.06);
        logoPulse.setAutoReverse(true);
        logoPulse.setCycleCount(Animation.INDEFINITE);
        logoPulse.setInterpolator(Interpolator.EASE_BOTH);
        logoPulse.play();

        VBox brandText = new VBox(3);
        Label brandName = new Label("ParkPilot");
        brandName.setStyle("-fx-text-fill: #FFFFFF; -fx-font-family: 'Arial'; -fx-font-size: 24px; -fx-font-weight: bold;");
        Label brandSub = new Label("OWNER MANAGEMENT");
        brandSub.setStyle("-fx-text-fill: #BCA8D9; -fx-font-family: 'Arial'; -fx-font-size: 11px; -fx-font-weight: bold;");
        brandText.getChildren().addAll(brandName, brandSub);
        brand.getChildren().addAll(logo, brandText);

        Label section = new Label("BUSINESS MANAGEMENT");
        section.setPadding(new Insets(14, 22, 10, 24));
        section.setStyle("-fx-text-fill: #A895C6; -fx-font-family: 'Arial'; -fx-font-size: 11px; -fx-font-weight: bold;");

        menuContainer = new VBox(6);
        menuContainer.setPadding(new Insets(6, 14, 16, 14));

        String[][] items = {
                {"▦", "Overview"},
                {"⌂", "Parking Management"},
                {"▣", "Bookings & Operations"},
                {"◉", "Availability & Sharing"},
                {"₹", "Pricing & Revenue"},
                {"▧", "Payments & Invoices"},
                {"♙", "Staff & Maintenance"},
                {"⚡", "EV & Equipment"},
                {"☆", "Customers & Reviews"},
                {"▥", "Analytics & Reports"},
                {"♙", "Owner Profile"},
                {"⚙", "Settings"}
        };

        for (String[] item : items) {
            menuContainer.getChildren().add(createMenuButton(item[0], item[1]));
        }

        ScrollPane scroll = new ScrollPane(menuContainer);
        scroll.setFitToWidth(true);
        scroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scroll.setStyle("-fx-background-color:transparent;-fx-background:transparent;-fx-border-color:transparent;");
        VBox.setVgrow(scroll, Priority.ALWAYS);

        Region separator = new Region();
        separator.setPrefHeight(1);
        separator.setStyle("-fx-background-color:#493361;");

        HBox ownerBox = new HBox(12);
        ownerBox.setAlignment(Pos.CENTER_LEFT);
        ownerBox.setPadding(new Insets(18, 20, 20, 20));

        Label avatar = new Label("O");
        avatar.setPrefSize(46, 46);
        avatar.setAlignment(Pos.CENTER);
        avatar.setStyle(
                "-fx-background-color:" + PURPLE + ";" +
                "-fx-background-radius: 50;" +
                "-fx-text-fill: #FFFFFF;" +
                "-fx-font-family: 'Arial';" +
                "-fx-font-size: 20px;" +
                "-fx-font-weight: bold;"
        );

        VBox ownerInfo = new VBox(4);
        Label name = new Label(ownerName);
        name.setStyle("-fx-text-fill: #FFFFFF; -fx-font-family: 'Arial'; -fx-font-size: 13px; -fx-font-weight: bold;");
        Label role = new Label("Parking Business Owner");
        role.setStyle("-fx-text-fill: #BCA8D9; -fx-font-family: 'Arial'; -fx-font-size: 11px;");
        ownerInfo.getChildren().addAll(name, role);
        ownerBox.getChildren().addAll(avatar, ownerInfo);

        sidebar.getChildren().addAll(brand, section, scroll, separator, ownerBox);
        root.setLeft(sidebar);
    }

    private HBox createMenuButton(String icon, String title) {
        HBox button = new HBox(14);
        button.setAlignment(Pos.CENTER_LEFT);
        button.setPadding(new Insets(14, 14, 14, 18));
        button.setMaxWidth(Double.MAX_VALUE);
        button.setCursor(Cursor.HAND);
        button.setUserData(title);

        Label symbol = new Label(icon);
        symbol.setMinWidth(24);
        symbol.setStyle("-fx-text-fill: #D6C5EF; -fx-font-family: 'Arial'; -fx-font-size: 20px;");

        Label text = new Label(title);
        text.setStyle("-fx-text-fill: #D6C5EF; -fx-font-family: 'Arial'; -fx-font-size: 14px; -fx-font-weight: bold;");

        button.getChildren().addAll(symbol, text);
        button.setOnMouseClicked(e -> navigateTo(title));

        button.setOnMouseEntered(e -> {
            if (!title.equals(currentPage)) {
                button.setStyle("-fx-background-color:" + SIDEBAR_HOVER + ";-fx-background-radius:11;");
                TranslateTransition nudge = new TranslateTransition(Duration.millis(120), button);
                nudge.setToX(5);
                nudge.play();
            }
        });

        button.setOnMouseExited(e -> {
            TranslateTransition reset = new TranslateTransition(Duration.millis(120), button);
            reset.setToX(0);
            reset.play();
            updateMenuSelection();
        });

        return button;
    }

    private void updateMenuSelection() {
        for (Node node : menuContainer.getChildren()) {
            HBox button = (HBox) node;
            String title = (String) button.getUserData();
            Label icon = (Label) button.getChildren().get(0);
            Label text = (Label) button.getChildren().get(1);

            if (title.equals(currentPage)) {
                button.setStyle("-fx-background-color:linear-gradient(to right, " + PURPLE + ", #9333EA);-fx-background-radius:11;");
                icon.setStyle("-fx-text-fill: #FFFFFF; -fx-font-family: 'Arial'; -fx-font-size: 20px;");
                text.setStyle("-fx-text-fill: #FFFFFF; -fx-font-family: 'Arial'; -fx-font-size: 14px; -fx-font-weight: bold;");
            } else {
                button.setStyle("-fx-background-color:transparent;");
                icon.setStyle("-fx-text-fill: #D6C5EF; -fx-font-family: 'Arial'; -fx-font-size: 20px;");
                text.setStyle("-fx-text-fill: #D6C5EF; -fx-font-family: 'Arial'; -fx-font-size: 14px; -fx-font-weight: bold;");
            }
        }
    }

    // =====================================================
    // MAIN HEADER (GLAMOROUS VIOLET GRADIENT + TOP-RIGHT LOGOUT)
    // =====================================================

    private void createMainLayout() {
        VBox main = new VBox(0);
        main.setStyle("-fx-background-color: linear-gradient(to bottom right, #E2D1FF 0%, #D4BCFA 45%, #EBDFFF 100%);");

        HBox header = new HBox(12);
        header.setPadding(new Insets(18, 24, 18, 24));
        header.setAlignment(Pos.CENTER_LEFT);
        header.setStyle(
                "-fx-background-color: linear-gradient(to right, rgba(235, 223, 255, 0.96), rgba(214, 191, 255, 0.94));" +
                "-fx-border-color: transparent transparent #9F7AEA transparent;" +
                "-fx-border-width: 1.5;" +
                "-fx-effect: dropshadow(gaussian, rgba(91, 33, 182, 0.18), 16, 0, 0, 4);"
        );

        VBox titleBox = new VBox(4);
        pageTitle = new Label("Overview");
        pageTitle.setStyle("-fx-text-fill: #000000; -fx-font-family: 'Arial'; -fx-font-size: 24px; -fx-font-weight: bold;");
        pageSubtitle = new Label("Manage your parking business");
        pageSubtitle.setStyle("-fx-text-fill: #374151; -fx-font-family: 'Arial'; -fx-font-size: 12px; -fx-font-weight: bold;");
        titleBox.getChildren().addAll(pageTitle, pageSubtitle);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        headerDate = new Label();
        headerDate.setStyle("-fx-text-fill: #111827; -fx-font-family: 'Arial'; -fx-font-size: 12px; -fx-font-weight: bold;");
        updateDate();

        Timeline clock = new Timeline(new KeyFrame(Duration.seconds(30), e -> updateDate()));
        clock.setCycleCount(Animation.INDEFINITE);
        clock.play();

        Button notification = secondaryButton("♢ Notifications (" + notifications.size() + ")",
                () -> navigateTo("EV & Equipment"));
        Button profile = primaryButton("My Profile", () -> navigateTo("Owner Profile"));

        Button logoutBtn = new Button("↪ Logout");
        String logoutBase = "-fx-background-color:#FEE2E2;-fx-text-fill:#B91C1C;-fx-font-size:12px;-fx-font-weight:bold;-fx-padding:11 16;-fx-background-radius:10;-fx-cursor:hand;";
        String logoutHover = "-fx-background-color:#EF4444;-fx-text-fill:white;-fx-font-size:12px;-fx-font-weight:bold;-fx-padding:11 16;-fx-background-radius:10;-fx-cursor:hand;";
        logoutBtn.setStyle(logoutBase);
        logoutBtn.setOnAction(e -> logout());
        logoutBtn.setOnMouseEntered(e -> {
            logoutBtn.setStyle(logoutHover);
            ScaleTransition st = new ScaleTransition(Duration.millis(140), logoutBtn);
            st.setToX(1.05); st.setToY(1.05); st.play();
        });
        logoutBtn.setOnMouseExited(e -> {
            logoutBtn.setStyle(logoutBase);
            ScaleTransition st = new ScaleTransition(Duration.millis(140), logoutBtn);
            st.setToX(1.0); st.setToY(1.0); st.play();
        });

        header.getChildren().addAll(titleBox, spacer, headerDate, notification, profile, logoutBtn);

        pageContent = new VBox(20);
        pageContent.setPadding(new Insets(25, 28, 35, 28));

        ScrollPane contentScroll = new ScrollPane(pageContent);
        contentScroll.setFitToWidth(true);
        contentScroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        contentScroll.setStyle("-fx-background-color: transparent; -fx-background: transparent;");
        VBox.setVgrow(contentScroll, Priority.ALWAYS);

        main.getChildren().addAll(header, contentScroll);
        root.setCenter(main);
    }

    private void updateDate() {
        if (headerDate != null) {
            headerDate.setText(LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd MMM yyyy  |  hh:mm a")));
        }
    }

    // =====================================================
    // NAVIGATION
    // =====================================================

    private void stopChartAnimations() {
        for (Animation anim : activeChartAnimations) {
            anim.stop();
        }
        activeChartAnimations.clear();
    }

    private void navigateTo(String page) {
        stopChartAnimations();

        currentPage = page;
        pageTitle.setText(page);
        pageSubtitle.setText("ParkPilot Owner Portal  /  " + page);
        updateMenuSelection();
        pageContent.getChildren().clear();

        switch (page) {
            case "Overview": showDashboard(); break;
            case "Parking Management": showParkingManagement(); break;
            case "Bookings & Operations": showBookings(); break;
            case "Availability & Sharing": showAvailability(); break;
            case "Pricing & Revenue": showPricingRevenue(); break;
            case "Payments & Invoices": showInvoices(); break;
            case "Staff & Maintenance": showStaffMaintenance(); break;
            case "EV & Equipment": showEVEquipment(); break;
            case "Customers & Reviews": showCustomers(); break;
            case "Analytics & Reports": showAnalytics(); break;
            case "Owner Profile": showProfile(); break;
            case "Settings": showSettings(); break;
            default: showDashboard(); break;
        }

        animatePage();
    }

    private void animatePage() {
        int delay = 0;
        for (Node child : pageContent.getChildren()) {
            child.setOpacity(0);
            child.setTranslateY(14);
            FadeTransition fade = new FadeTransition(Duration.millis(320), child);
            fade.setToValue(1);
            TranslateTransition slide = new TranslateTransition(Duration.millis(320), child);
            slide.setToY(0);
            slide.setInterpolator(Interpolator.EASE_OUT);
            ParallelTransition pt = new ParallelTransition(fade, slide);
            pt.setDelay(Duration.millis(delay));
            pt.play();
            delay = Math.min(delay + 55, 330);
        }
    }

    // =====================================================
    // COMMON UI (BOLD DARK TEXT + GLOSSY VIOLET PANELS)
    // =====================================================

    private Label heading(String value) {
        Label label = new Label(value);
        label.setStyle(
                "-fx-text-fill: #000000;" +
                "-fx-font-family: 'Arial';" +
                "-fx-font-size: 20px;" +
                "-fx-font-weight: bold;"
        );
        return label;
    }

    private Label muted(String value) {
        Label label = new Label(value);
        label.setStyle(
                "-fx-text-fill: #1F2937;" +
                "-fx-font-family: 'Arial';" +
                "-fx-font-size: 12px;" +
                "-fx-font-weight: bold;"
        );
        return label;
    }

    private VBox card(String title, String value, String description, String icon) {
        VBox box = new VBox(11);
        box.setPadding(new Insets(19));
        box.setMinHeight(140);

        HBox top = new HBox();
        top.setAlignment(Pos.CENTER_LEFT);

        Label name = new Label(title);
        name.setStyle(
                "-fx-text-fill: #111827;" +
                "-fx-font-family: 'Arial';" +
                "-fx-font-size: 13px;" +
                "-fx-font-weight: bold;"
        );

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label symbol = new Label(icon);
        symbol.setStyle(
                "-fx-text-fill: #2E1065;" +
                "-fx-font-family: 'Arial';" +
                "-fx-font-size: 22px;" +
                "-fx-font-weight: bold;"
        );

        top.getChildren().addAll(name, spacer, symbol);

        Label number = new Label(value);
        number.setStyle(
                "-fx-text-fill: #000000;" +
                "-fx-font-family: 'Arial';" +
                "-fx-font-size: 32px;" +
                "-fx-font-weight: bold;"
        );

        Label detail = new Label(description);
        detail.setStyle(
                "-fx-text-fill: #065F46;" +
                "-fx-font-family: 'Arial';" +
                "-fx-font-size: 12px;" +
                "-fx-font-weight: bold;"
        );

        box.getChildren().addAll(top, number, detail);
        addVioletHoverAnimation(box);
        return box;
    }

    private HBox statCards() {
        HBox row = new HBox(15);
        row.getChildren().addAll(
                card("Total Locations", String.valueOf(locations.size()), "Registered parking facilities", "⌂"),
                card("Total Bookings", String.valueOf(totalBookings), "All recorded reservations", "▣"),
                card("Total Revenue", "₹" + String.format("%.0f", totalRevenue), "Business revenue", "₹"),
                card("Total Slots", String.valueOf(getTotalSlots()), "Across all facilities", "▤")
        );
        for (Node node : row.getChildren()) {
            HBox.setHgrow(node, Priority.ALWAYS);
        }
        return row;
    }

    private int getTotalSlots() { return locations.stream().mapToInt(p -> p.totalSlots).sum(); }
    private int getOccupiedSlots() { return locations.stream().mapToInt(p -> p.occupiedSlots).sum(); }
    private int getAvailableSlots() { return locations.stream().mapToInt(p -> p.availableSlots).sum(); }

    private VBox panel(String title) {
        VBox box = new VBox(15);
        box.setPadding(new Insets(22));
        box.setStyle(
                "-fx-background-color: linear-gradient(to bottom right, #F3EAFF 0%, #DFCDFF 55%, #D3B9FF 100%);" +
                "-fx-background-radius: 18;" +
                "-fx-border-color: linear-gradient(to bottom right, #FFFFFF, #A855F7);" +
                "-fx-border-radius: 18;" +
                "-fx-border-width: 1.6;"
        );
        box.setEffect(new DropShadow(18, 0, 6, Color.rgb(91, 33, 182, 0.22)));
        box.getChildren().add(heading(title));
        return box;
    }

    private Button primaryButton(String title, Runnable action) {
        Button button = new Button(title);
        String base =
                "-fx-background-color: linear-gradient(to right, #6D28D9, #9333EA, #A855F7);" +
                "-fx-text-fill: #FFFFFF;" +
                "-fx-font-size: 12.5px;" +
                "-fx-font-weight: bold;" +
                "-fx-padding: 12 20;" +
                "-fx-background-radius: 12;" +
                "-fx-border-color: rgba(255,255,255,0.35);" +
                "-fx-border-radius: 12;" +
                "-fx-border-width: 1.0;" +
                "-fx-cursor: hand;";
        String hover =
                "-fx-background-color: linear-gradient(to right, #5B21B6, #7E22CE, #9333EA);" +
                "-fx-text-fill: #FFFFFF;" +
                "-fx-font-size: 12.5px;" +
                "-fx-font-weight: bold;" +
                "-fx-padding: 12 20;" +
                "-fx-background-radius: 12;" +
                "-fx-border-color: #FFFFFF;" +
                "-fx-border-radius: 12;" +
                "-fx-border-width: 1.2;" +
                "-fx-cursor: hand;";
        DropShadow glow = new DropShadow(12, 0, 4, Color.rgb(109, 40, 217, 0.38));

        button.setStyle(base);
        button.setEffect(glow);
        button.setOnAction(e -> action.run());

        button.setOnMouseEntered(e -> {
            button.setStyle(hover);
            glow.setRadius(20);
            glow.setColor(Color.rgb(124, 58, 237, 0.55));
            ScaleTransition st = new ScaleTransition(Duration.millis(140), button);
            st.setToX(1.04); st.setToY(1.04); st.play();
        });
        button.setOnMouseExited(e -> {
            button.setStyle(base);
            glow.setRadius(12);
            glow.setColor(Color.rgb(109, 40, 217, 0.38));
            ScaleTransition st = new ScaleTransition(Duration.millis(140), button);
            st.setToX(1.0); st.setToY(1.0); st.play();
        });
        button.setOnMousePressed(e -> {
            ScaleTransition st = new ScaleTransition(Duration.millis(80), button);
            st.setToX(0.95); st.setToY(0.95); st.play();
        });
        button.setOnMouseReleased(e -> {
            ScaleTransition st = new ScaleTransition(Duration.millis(110), button);
            st.setToX(1.04); st.setToY(1.04); st.play();
        });
        return button;
    }

    private Button secondaryButton(String title, Runnable action) {
        Button button = new Button(title);
        String base =
                "-fx-background-color:" + PURPLE_LIGHT + ";" +
                "-fx-text-fill:" + TEXT_DARK + ";" +
                "-fx-font-weight:bold;" +
                "-fx-padding:10 15;" +
                "-fx-background-radius:10;" +
                "-fx-border-color:#A855F7;" +
                "-fx-border-radius:10;" +
                "-fx-cursor:hand;";
        String hover =
                "-fx-background-color:#D8B4FE;" +
                "-fx-text-fill:#000000;" +
                "-fx-font-weight:bold;" +
                "-fx-padding:10 15;" +
                "-fx-background-radius:10;" +
                "-fx-border-color:#6D28D9;" +
                "-fx-border-radius:10;" +
                "-fx-cursor:hand;";
        button.setStyle(base);
        button.setOnAction(e -> action.run());
        button.setOnMouseEntered(e -> {
            button.setStyle(hover);
            ScaleTransition st = new ScaleTransition(Duration.millis(130), button);
            st.setToX(1.03); st.setToY(1.03); st.play();
        });
        button.setOnMouseExited(e -> {
            button.setStyle(base);
            ScaleTransition st = new ScaleTransition(Duration.millis(130), button);
            st.setToX(1.0); st.setToY(1.0); st.play();
        });
        return button;
    }

    private void styleActionBtn(Button btn, String color, String hoverColor) {
        String base =
                "-fx-background-color: " + color + ";" +
                "-fx-text-fill: #FFFFFF;" +
                "-fx-font-family: 'Arial';" +
                "-fx-font-size: 10.5px;" +
                "-fx-font-weight: bold;" +
                "-fx-padding: 5 9 5 9;" +
                "-fx-background-radius: 6;" +
                "-fx-cursor: hand;";
        String hover =
                "-fx-background-color: " + hoverColor + ";" +
                "-fx-text-fill: #FFFFFF;" +
                "-fx-font-family: 'Arial';" +
                "-fx-font-size: 10.5px;" +
                "-fx-font-weight: bold;" +
                "-fx-padding: 5 9 5 9;" +
                "-fx-background-radius: 6;" +
                "-fx-cursor: hand;" +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.28), 7, 0, 0, 2);";
        btn.setStyle(base);
        btn.setOnMouseEntered(e -> {
            btn.setStyle(hover);
            ScaleTransition st = new ScaleTransition(Duration.millis(110), btn);
            st.setToX(1.06); st.setToY(1.06); st.play();
        });
        btn.setOnMouseExited(e -> {
            btn.setStyle(base);
            ScaleTransition st = new ScaleTransition(Duration.millis(110), btn);
            st.setToX(1.0); st.setToY(1.0); st.play();
        });
        btn.setOnMousePressed(e -> {
            ScaleTransition st = new ScaleTransition(Duration.millis(70), btn);
            st.setToX(0.94); st.setToY(0.94); st.play();
        });
        btn.setOnMouseReleased(e -> {
            ScaleTransition st = new ScaleTransition(Duration.millis(90), btn);
            st.setToX(1.06); st.setToY(1.06); st.play();
        });
    }

    private TextField textField(String prompt) {
        TextField field = new TextField();
        field.setPromptText(prompt);
        field.setPrefHeight(40);
        String normal = "-fx-background-color:#FFFFFF;-fx-text-fill:#000000;-fx-prompt-text-fill:#4B5563;-fx-background-radius:10;-fx-border-color:#A855F7;-fx-border-radius:10;-fx-border-width:1.2;-fx-padding:9;";
        String focused = "-fx-background-color:#FAF5FF;-fx-text-fill:#000000;-fx-prompt-text-fill:#4B5563;-fx-background-radius:10;-fx-border-color:#6D28D9;-fx-border-radius:10;-fx-border-width:2.0;-fx-padding:9;";
        field.setStyle(normal);
        field.focusedProperty().addListener((obs, oldVal, isFocused) -> {
            field.setStyle(isFocused ? focused : normal);
            ScaleTransition st = new ScaleTransition(Duration.millis(140), field);
            st.setToX(isFocused ? 1.01 : 1.0); st.setToY(isFocused ? 1.01 : 1.0); st.play();
        });
        return field;
    }

    private ComboBox<String> combo(String... values) {
        ComboBox<String> box = new ComboBox<>();
        box.getItems().addAll(values);
        box.setMaxWidth(Double.MAX_VALUE);
        box.setPrefHeight(40);
        box.getSelectionModel().selectFirst();
        box.setStyle("-fx-background-color:#FFFFFF;-fx-background-radius:10;-fx-border-color:#A855F7;-fx-border-radius:10;-fx-border-width:1.2;-fx-padding:2 6;");
        box.setOnMouseEntered(e -> box.setCursor(Cursor.HAND));
        return box;
    }

    private HBox formRow(String title, Node control) {
        HBox row = new HBox(15);
        row.setAlignment(Pos.CENTER_LEFT);
        Label label = new Label(title);
        label.setPrefWidth(165);
        label.setStyle("-fx-text-fill: #000000; -fx-font-family: 'Arial'; -fx-font-size: 13px; -fx-font-weight: bold;");
        HBox.setHgrow(control, Priority.ALWAYS);
        row.getChildren().addAll(label, control);
        return row;
    }

    private void showToast(String message, boolean isError) {
        toastLabel.setText(message);
        toastLabel.setStyle(isError
                ? "-fx-background-color:#FEE2E2;-fx-text-fill:#B91C1C;-fx-padding:12 18;-fx-background-radius:20;-fx-font-weight:bold;-fx-font-size:12px;"
                : "-fx-background-color:#2E1065;-fx-text-fill:#FFFFFF;-fx-padding:12 18;-fx-background-radius:20;-fx-font-weight:bold;-fx-font-size:12px;"
        );
        toastLabel.setEffect(new DropShadow(14, Color.rgb(76, 29, 149, 0.35)));
        toastLabel.setVisible(true);

        FadeTransition in = new FadeTransition(Duration.millis(200), toastLabel);
        in.setFromValue(0); in.setToValue(1);
        PauseTransition hold = new PauseTransition(Duration.seconds(2.6));
        FadeTransition out = new FadeTransition(Duration.millis(350), toastLabel);
        out.setFromValue(1); out.setToValue(0);
        out.setOnFinished(e -> toastLabel.setVisible(false));
        new SequentialTransition(in, hold, out).play();
    }

    private void shakeNode(Node node) {
        TranslateTransition tt = new TranslateTransition(Duration.millis(55), node);
        tt.setFromX(0); tt.setByX(8); tt.setCycleCount(6); tt.setAutoReverse(true);
        tt.play();
    }

    private void info(String message) { showToast("✓  " + message, false); }
    private void warning(String message) { showToast("⚠  " + message, true); }

    private boolean confirm(String message) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirm Action");
        alert.setHeaderText(message);
        return alert.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK;
    }

    // =====================================================
    // TABLE HELPER (RELIABLE DARK BOLD COLUMN HEADERS)
    // =====================================================

    private <T> TableView<T> createTable(ObservableList<T> data) {
        TableView<T> table = new TableView<>(data);
        table.setPrefHeight(380);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);
        table.setStyle(
                "-fx-background-color:#F5EEFF;" +
                "-fx-control-inner-background:#F5EEFF;" +
                "-fx-control-inner-background-alt:#E9D5FF;" +
                "-fx-background-radius:14;" +
                "-fx-border-color:#A855F7;" +
                "-fx-border-radius:14;" +
                "-fx-border-width:1.4;"
        );

        Runnable styleHeaders = () -> {
            table.lookupAll(".column-header-background").forEach(bg ->
                    bg.setStyle("-fx-background-color: #C4B5FD;")
            );
            table.lookupAll(".column-header").forEach(header ->
                    header.setStyle(
                            "-fx-background-color: linear-gradient(to bottom, #DDD6FE, #C4B5FD);" +
                            "-fx-border-color: transparent #A78BFA #7C3AED transparent;" +
                            "-fx-border-width: 0 1 2 0;" +
                            "-fx-padding: 10 8 10 8;"
                    )
            );
            table.lookupAll(".column-header .label").forEach(lbl ->
                    lbl.setStyle(
                            "-fx-text-fill: #111827;" +
                            "-fx-font-family: 'Arial';" +
                            "-fx-font-size: 13px;" +
                            "-fx-font-weight: bold;"
                    )
            );
            table.lookupAll(".filler").forEach(filler ->
                    filler.setStyle("-fx-background-color: linear-gradient(to bottom, #DDD6FE, #C4B5FD);")
            );
        };

        table.skinProperty().addListener((obs, oldSkin, newSkin) -> {
            if (newSkin != null) {
                PauseTransition pt = new PauseTransition(Duration.millis(40));
                pt.setOnFinished(e -> styleHeaders.run());
                pt.play();
            }
        });
        PauseTransition fallback = new PauseTransition(Duration.millis(120));
        fallback.setOnFinished(e -> styleHeaders.run());
        fallback.play();

        return table;
    }

    private <T> TableColumn<T, String> column(String title, java.util.function.Function<T, String> getter) {
        TableColumn<T, String> col = new TableColumn<>(title);
        col.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(getter.apply(data.getValue())));
        return col;
    }

    // =====================================================
    // 1. OVERVIEW (DEFAULT ORANGE REVENUE BARS)
    // =====================================================

    private void showDashboard() {
        HBox welcome = new HBox(20);
        welcome.setAlignment(Pos.CENTER_LEFT);
        welcome.setPadding(new Insets(26));
        welcome.setStyle(
                "-fx-background-color: linear-gradient(to right, #A78BFA, #C4B5FD);" +
                "-fx-background-radius: 18;" +
                "-fx-border-color: linear-gradient(to bottom right, #FFFFFF, #7C3AED);" +
                "-fx-border-radius: 18;" +
                "-fx-border-width: 1.6;"
        );
        welcome.setEffect(new DropShadow(18, 0, 6, Color.rgb(109, 40, 217, 0.30)));

        VBox welcomeText = new VBox(8);
        Label title = new Label("Welcome back, " + ownerName + "!");
        title.setStyle("-fx-text-fill: #000000; -fx-font-family: 'Arial'; -fx-font-size: 24px; -fx-font-weight: bold;");

        Label subtitle = new Label("Manage your parking business from one place.");
        subtitle.setStyle("-fx-text-fill: #1F2937; -fx-font-family: 'Arial'; -fx-font-size: 13.5px; -fx-font-weight: bold;");
        welcomeText.getChildren().addAll(title, subtitle);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button add = primaryButton("+ Add Parking", () -> navigateTo("Parking Management"));

        welcome.getChildren().addAll(welcomeText, spacer, add);
        pageContent.getChildren().addAll(welcome, statCards());

        HBox operational = new HBox(15);
        operational.getChildren().addAll(
                card("Occupied Slots", String.valueOf(getOccupiedSlots()), "Currently in use", "◉"),
                card("Available Slots", String.valueOf(getAvailableSlots()), "Ready for booking", "✓"),
                card("Today's Entries", String.valueOf(totalEntries), "Vehicle entries", "↘"),
                card("Today's Exits", String.valueOf(totalExits), "Vehicle exits", "↗")
        );
        for (Node node : operational.getChildren()) {
            HBox.setHgrow(node, Priority.ALWAYS);
        }
        pageContent.getChildren().add(operational);

        CategoryAxis x = new CategoryAxis();
        NumberAxis y = new NumberAxis(0, 55000, 10000);
        y.setAutoRanging(false);
        x.setCategories(FXCollections.observableArrayList("Jan", "Feb", "Mar", "Apr", "May", "Jun"));

        BarChart<String, Number> chart = new BarChart<>(x, y);
        chart.setTitle("Monthly Revenue");
        chart.setLegendVisible(false);
        chart.setAnimated(false);
        chart.setCategoryGap(28);
        chart.setBarGap(6);
        chart.setMinHeight(320);
        chart.setPrefHeight(340);

        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.getData().add(new XYChart.Data<>("Jan", 25000));
        series.getData().add(new XYChart.Data<>("Feb", 32000));
        series.getData().add(new XYChart.Data<>("Mar", 28000));
        series.getData().add(new XYChart.Data<>("Apr", 41000));
        series.getData().add(new XYChart.Data<>("May", 38000));
        series.getData().add(new XYChart.Data<>("Jun", totalRevenue));
        chart.getData().add(series);

        x.setStyle("-fx-tick-label-fill: #111827; -fx-font-weight: bold;");
        y.setStyle("-fx-tick-label-fill: #111827; -fx-font-weight: bold;");

        Platform.runLater(() -> {
            Node chartTitle = chart.lookup(".chart-title");
            if (chartTitle != null) {
                chartTitle.setStyle("-fx-text-fill: #000000; -fx-font-weight: bold; -fx-font-size: 16px;");
            }
        });

        VBox chartPanel = panel("Business Revenue Overview");
        addVioletHoverAnimation(chartPanel);
        chartPanel.getChildren().add(chart);
        pageContent.getChildren().add(chartPanel);

        addSection("Recent Bookings", bookingTable(bookings));
        addSection("Parking Locations", parkingCards());
    }

    private void addSection(String title, Node content) {
        pageContent.getChildren().addAll(heading(title), content);
    }

    // =====================================================
    // 2. PARKING MANAGEMENT
    // =====================================================

    private void showParkingManagement() {
        pageContent.getChildren().add(toolbar("Parking Facility Management",
                primaryButton("+ Register Facility", this::registerFacility)));
        pageContent.getChildren().add(parkingCards());
        pageContent.getChildren().add(secondaryButton("Open Selected Location on Google Maps", this::openMap));
    }

    private HBox toolbar(String title, Button... buttons) {
        HBox bar = new HBox(10);
        bar.setAlignment(Pos.CENTER_LEFT);
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        bar.getChildren().addAll(heading(title), spacer);
        bar.getChildren().addAll(buttons);
        return bar;
    }

    private VBox parkingCards() {
        VBox list = new VBox(13);
        for (ParkingLocation p : locations) {
            VBox box = panel(p.name);
            addVioletHoverAnimation(box);

            Label identifier = muted("Facility ID: " + p.id);
            Label address = muted("⌖ " + p.address);
            Label slotInfo = new Label("Total: " + p.totalSlots + "     Occupied: " + p.occupiedSlots + "     Available: " + p.availableSlots);
            slotInfo.setStyle("-fx-text-fill: #000000; -fx-font-family: 'Arial'; -fx-font-size: 13px; -fx-font-weight: bold;");

            ProgressBar progress = new ProgressBar(p.totalSlots == 0 ? 0 : (double) p.occupiedSlots / p.totalSlots);
            progress.setMaxWidth(Double.MAX_VALUE);
            progress.setPrefHeight(12);

            Label price = new Label("₹" + p.price + " / hour");
            price.setStyle("-fx-text-fill: #2E1065; -fx-font-family: 'Arial'; -fx-font-size: 14px; -fx-font-weight: bold;");
            Label status = new Label(p.verification);
            status.setStyle("-fx-text-fill: #065F46; -fx-font-family: 'Arial'; -fx-font-size: 12px; -fx-font-weight: bold;");

            HBox buttons = new HBox(10,
                    secondaryButton("Edit Facility", () -> editLocation(p)),
                    secondaryButton("Manage Slots", () -> showSlots(p)),
                    secondaryButton("Delete", () -> deleteLocation(p))
            );
            box.getChildren().addAll(identifier, address, slotInfo, progress, price, status, buttons);
            list.getChildren().add(box);
        }
        return list;
    }

    private void registerFacility() {
        TextField name = textField("Facility name");
        TextField address = textField("Full address");
        TextField slots = textField("Total parking slots");
        TextField price = textField("Hourly price");
        TextField phone = textField("Contact number");
        ComboBox<String> type = combo("Mall Parking", "Public Parking", "Private Parking", "Airport Parking", "Commercial Parking");

        VBox form = panel("Register New Parking Facility");
        form.getChildren().addAll(
                formRow("Facility Name", name), formRow("Facility Type", type),
                formRow("Address", address), formRow("Total Slots", slots),
                formRow("Price per Hour", price), formRow("Contact Number", phone),
                primaryButton("Save Facility", () -> {
                    try {
                        if (name.getText().isBlank() || address.getText().isBlank()) {
                            shakeNode(name); warning("Please enter facility name and address."); return;
                        }
                        int total = Integer.parseInt(slots.getText());
                        double rate = Double.parseDouble(price.getText());
                        if (total <= 0 || rate < 0) { warning("Enter valid slot count and price."); return; }
                        locations.add(new ParkingLocation("PARK" + (locations.size() + 101), name.getText(), address.getText(), total, 0, rate, "Pending"));
                        info("Parking facility registered successfully.");
                        navigateTo("Parking Management");
                    } catch (NumberFormatException ex) { shakeNode(slots); warning("Enter valid numeric values."); }
                })
        );
        pageContent.getChildren().add(form);
    }

    private void editLocation(ParkingLocation p) {
        TextField name = textField(p.name);
        TextField address = textField(p.address);
        TextField slots = textField(String.valueOf(p.totalSlots));
        TextField price = textField(String.valueOf(p.price));

        VBox form = panel("Edit Parking Facility");
        form.getChildren().addAll(
                formRow("Facility Name", name), formRow("Address", address),
                formRow("Total Slots", slots), formRow("Hourly Price", price),
                primaryButton("Save Changes", () -> {
                    try {
                        int total = Integer.parseInt(slots.getText());
                        double rate = Double.parseDouble(price.getText());
                        if (name.getText().isBlank() || total < p.occupiedSlots || total <= 0 || rate < 0) {
                            warning("Invalid facility information."); return;
                        }
                        p.name = name.getText(); p.address = address.getText();
                        p.totalSlots = total; p.availableSlots = total - p.occupiedSlots; p.price = rate;
                        info("Facility updated."); navigateTo("Parking Management");
                    } catch (NumberFormatException ex) { warning("Enter valid numeric values."); }
                })
        );
        pageContent.getChildren().add(form);
    }

    private void deleteLocation(ParkingLocation p) {
        if (confirm("Delete " + p.name + "?")) {
            locations.remove(p); info("Facility deleted."); navigateTo("Parking Management");
        }
    }

    private void openMap() {
        if (locations.isEmpty()) { warning("No parking facilities available."); return; }
        ParkingLocation p = locations.get(0);
        getHostServices().showDocument("https://www.google.com/maps/search/?api=1&query=" +
                java.net.URLEncoder.encode(p.address, java.nio.charset.StandardCharsets.UTF_8));
    }

    private void showSlots(ParkingLocation p) {
        pageContent.getChildren().clear();
        pageContent.getChildren().add(heading("Slot Management - " + p.name));

        GridPane grid = new GridPane();
        grid.setHgap(12); grid.setVgap(12);
        int count = Math.min(p.totalSlots, 60);

        for (int i = 0; i < count; i++) {
            final int index = i;
            boolean occupied = i < p.occupiedSlots;
            Button slot = new Button("S" + (i + 1));
            slot.setPrefSize(75, 48);
            slot.setStyle("-fx-background-color:" + (occupied ? "#F8D7E0" : "#D5F4E6") +
                    ";-fx-text-fill:" + (occupied ? RED : GREEN) + ";-fx-font-weight:bold;-fx-background-radius:9;-fx-cursor:hand;");
            slot.setOnAction(e -> {
                if (confirm("Change status of slot S" + (index + 1) + "?")) {
                    if (occupied && p.occupiedSlots > 0) { p.occupiedSlots--; p.availableSlots++; }
                    else if (!occupied && p.availableSlots > 0) { p.occupiedSlots++; p.availableSlots--; }
                    showSlots(p);
                }
            });
            grid.add(slot, i % 8, i / 8);
        }

        pageContent.getChildren().addAll(muted("Green: Available     Pink: Occupied"), grid,
                primaryButton("Back to Parking Management", () -> navigateTo("Parking Management")));
    }

    // =====================================================
    // 3. BOOKINGS & OPERATIONS (DARK HEADERS + STATUS BADGES)
    // =====================================================

    private void showBookings() {
        pageContent.getChildren().add(toolbar("Booking Management", primaryButton("+ Manual Booking", this::addManualBooking)));
        TextField search = textField("Search booking, customer or vehicle");
        ComboBox<String> status = combo("All", "Pending", "Confirmed", "Checked In", "Completed", "Cancelled");
        TableView<Booking> table = bookingTable(bookings);

        Button searchButton = primaryButton("Search", () -> {
            ObservableList<Booking> filtered = FXCollections.observableArrayList();
            String query = search.getText().toLowerCase();
            for (Booking b : bookings) {
                boolean textMatch = b.customer.toLowerCase().contains(query) || b.id.toLowerCase().contains(query) || b.vehicleNumber.toLowerCase().contains(query);
                boolean statusMatch = status.getValue().equals("All") || b.status.equals(status.getValue());
                if (textMatch && statusMatch) filtered.add(b);
            }
            table.setItems(filtered);
        });

        pageContent.getChildren().addAll(new HBox(10, search, status, searchButton), table,
                heading("Waiting Queue"), queueTable(),
                primaryButton("Allocate Next Waiting Customer", this::allocateQueue));
    }

    private TableView<Booking> bookingTable(ObservableList<Booking> data) {
        TableView<Booking> table = createTable(data);
        table.getColumns().add(column("Booking ID", b -> b.id));
        table.getColumns().add(column("Customer", b -> b.customer));
        table.getColumns().add(column("Vehicle Number", b -> b.vehicleNumber));
        table.getColumns().add(column("Location", b -> b.location));
        table.getColumns().add(column("Vehicle", b -> b.vehicle));
        table.getColumns().add(column("Time", b -> b.time));
        table.getColumns().add(column("Amount", b -> "₹" + b.amount));

        TableColumn<Booking, String> statusCol = column("Status", b -> b.status);
        statusCol.setCellFactory(col -> new TableCell<>() {
            @Override
            protected void updateItem(String status, boolean empty) {
                super.updateItem(status, empty);
                if (empty || status == null) {
                    setGraphic(null);
                    setText(null);
                } else {
                    Label badge = new Label(status);
                    String bg = switch (status) {
                        case "Completed", "Confirmed" -> "#D1FAE5";
                        case "Checked In" -> "#EDE9FE";
                        case "Pending" -> "#FEF3C7";
                        case "Cancelled" -> "#FEE2E2";
                        default -> "#E5E7EB";
                    };
                    String fg = switch (status) {
                        case "Completed", "Confirmed" -> "#065F46";
                        case "Checked In" -> "#5B21B6";
                        case "Pending" -> "#92400E";
                        case "Cancelled" -> "#991B1B";
                        default -> "#111827";
                    };
                    badge.setStyle(
                            "-fx-background-color: " + bg + ";" +
                            "-fx-text-fill: " + fg + ";" +
                            "-fx-font-family: 'Arial';" +
                            "-fx-font-size: 11px;" +
                            "-fx-font-weight: bold;" +
                            "-fx-padding: 4 10 4 10;" +
                            "-fx-background-radius: 12;"
                    );
                    setGraphic(badge);
                    setText(null);
                    setAlignment(Pos.CENTER_LEFT);
                }
            }
        });
        table.getColumns().add(statusCol);

        TableColumn<Booking, Void> action = new TableColumn<>("Actions");
        action.setCellFactory(param -> new TableCell<>() {
            private final Button confirmButton = new Button("Confirm");
            private final Button entryButton = new Button("Entry");
            private final Button exitButton = new Button("Exit");
            private final Button cancelButton = new Button("Cancel");
            {
                confirmButton.setOnAction(e -> {
                    Booking b = getTableView().getItems().get(getIndex());
                    b.status = "Confirmed"; getTableView().refresh(); info("Booking confirmed.");
                });
                entryButton.setOnAction(e -> {
                    Booking b = getTableView().getItems().get(getIndex());
                    if (!b.status.equals("Confirmed")) { warning("Only confirmed bookings can check in."); return; }
                    ParkingLocation p = findLocation(b.location);
                    if (p == null || p.availableSlots <= 0) { warning("No available slots."); return; }
                    p.occupiedSlots++; p.availableSlots--; b.status = "Checked In"; totalEntries++;
                    getTableView().refresh(); info("Vehicle entry recorded.");
                });
                exitButton.setOnAction(e -> {
                    Booking b = getTableView().getItems().get(getIndex());
                    if (!b.status.equals("Checked In")) { warning("Vehicle must be checked in first."); return; }
                    ParkingLocation p = findLocation(b.location);
                    if (p != null && p.occupiedSlots > 0) { p.occupiedSlots--; p.availableSlots++; }
                    b.status = "Completed"; totalExits++; totalRevenue += b.amount;
                    getTableView().refresh(); info("Vehicle exit recorded.");
                });
                cancelButton.setOnAction(e -> {
                    Booking b = getTableView().getItems().get(getIndex());
                    if (confirm("Cancel booking " + b.id + "?")) { b.status = "Cancelled"; getTableView().refresh(); }
                });

                styleActionBtn(confirmButton, "#059669", "#047857"); // Bold Green
                styleActionBtn(entryButton,   "#7C3AED", "#5B21B6"); // Bold Violet
                styleActionBtn(exitButton,    "#D97706", "#B45309"); // Bold Amber
                styleActionBtn(cancelButton,  "#DC2626", "#991B1B"); // Bold Red
            }
            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : new HBox(5, confirmButton, entryButton, exitButton, cancelButton));
            }
        });
        table.getColumns().add(action);
        return table;
    }

    private TableView<QueueEntry> queueTable() {
        TableView<QueueEntry> table = createTable(waitingQueue);
        table.getColumns().add(column("Queue ID", q -> q.id));
        table.getColumns().add(column("Customer", q -> q.customer));
        table.getColumns().add(column("Vehicle", q -> q.vehicle));
        table.getColumns().add(column("Type", q -> q.type));

        TableColumn<QueueEntry, String> qStatusCol = column("Status", q -> q.status);
        qStatusCol.setCellFactory(col -> new TableCell<>() {
            @Override
            protected void updateItem(String status, boolean empty) {
                super.updateItem(status, empty);
                if (empty || status == null) {
                    setGraphic(null);
                    setText(null);
                } else {
                    Label badge = new Label(status);
                    boolean allocated = status.equalsIgnoreCase("Allocated");
                    badge.setStyle(
                            "-fx-background-color: " + (allocated ? "#D1FAE5" : "#EDE9FE") + ";" +
                            "-fx-text-fill: " + (allocated ? "#065F46" : "#5B21B6") + ";" +
                            "-fx-font-family: 'Arial';" +
                            "-fx-font-size: 11px;" +
                            "-fx-font-weight: bold;" +
                            "-fx-padding: 4 10 4 10;" +
                            "-fx-background-radius: 12;"
                    );
                    setGraphic(badge);
                    setText(null);
                    setAlignment(Pos.CENTER_LEFT);
                }
            }
        });
        table.getColumns().add(qStatusCol);

        return table;
    }

    private void allocateQueue() {
        if (waitingQueue.isEmpty()) { info("Waiting queue is empty."); return; }
        QueueEntry q = waitingQueue.get(0);
        ParkingLocation available = locations.stream().filter(p -> p.availableSlots > 0).findFirst().orElse(null);
        if (available == null) { warning("No available parking slots."); return; }
        q.status = "Allocated"; available.occupiedSlots++; available.availableSlots--;
        info(q.customer + " allocated at " + available.name);
        navigateTo("Bookings & Operations");
    }

    private void addManualBooking() {
        TextField customer = textField("Customer name");
        TextField vehicle = textField("Vehicle registration number");
        TextField amount = textField("Booking amount");
        ComboBox<String> location = combo(locations.stream().map(p -> p.name).toArray(String[]::new));
        ComboBox<String> vehicleType = combo("Car", "Bike", "SUV", "Electric Vehicle");

        VBox form = panel("Create Manual Booking");
        form.getChildren().addAll(
                formRow("Customer", customer), formRow("Vehicle Number", vehicle),
                formRow("Parking Facility", location), formRow("Vehicle Type", vehicleType), formRow("Amount", amount),
                primaryButton("Create Booking", () -> {
                    try {
                        if (customer.getText().isBlank() || vehicle.getText().isBlank()) {
                            shakeNode(customer); warning("Enter customer and vehicle details."); return;
                        }
                        double price = Double.parseDouble(amount.getText());
                        if (price < 0 || findLocation(location.getValue()) == null) { warning("Enter valid booking information."); return; }
                        bookings.add(new Booking("BK" + (1000 + bookings.size() + 1), customer.getText(), vehicle.getText(),
                                location.getValue(), vehicleType.getValue(), price, "Confirmed",
                                LocalDateTime.now().format(DateTimeFormatter.ofPattern("hh:mm a"))));
                        totalBookings++; info("Booking created successfully."); navigateTo("Bookings & Operations");
                    } catch (NumberFormatException ex) { shakeNode(amount); warning("Enter a valid amount."); }
                })
        );
        pageContent.getChildren().add(form);
    }

    // =====================================================
    // 4. AVAILABILITY & SHARING
    // =====================================================

    private void showAvailability() {
        HBox stats = new HBox(15,
                card("Total Slots", String.valueOf(getTotalSlots()), "All facilities", "▤"),
                card("Occupied", String.valueOf(getOccupiedSlots()), "Currently in use", "◉"),
                card("Available", String.valueOf(getAvailableSlots()), "Ready for booking", "✓")
        );
        for (Node n : stats.getChildren()) HBox.setHgrow(n, Priority.ALWAYS);

        pageContent.getChildren().addAll(heading("Live Parking Availability"), stats,
                primaryButton("Refresh Availability", () -> navigateTo("Availability & Sharing")), parkingCards());

        TextField slotId = textField("Parking slot ID");
        TextField duration = textField("Sharing duration in hours");
        TextField rate = textField("Sharing price");
        VBox sharing = panel("Temporary Parking Space Sharing");
        sharing.getChildren().addAll(formRow("Slot ID", slotId), formRow("Duration", duration), formRow("Price", rate),
                primaryButton("Publish Sharing Offer", () -> {
                    if (slotId.getText().isBlank() || duration.getText().isBlank() || rate.getText().isBlank()) {
                        shakeNode(slotId); warning("Fill all sharing details."); return;
                    }
                    info("Temporary parking sharing offer created.");
                }));
        pageContent.getChildren().add(sharing);
    }

    // =====================================================
    // 5. PRICING & REVENUE (DEFAULT ORANGE REVENUE BARS)
    // =====================================================

    private void showPricingRevenue() {
        pageContent.getChildren().addAll(statCards(),
                card("Marketplace Commission", marketplaceCommission + "%", "Current commission rate", "₹"));

        ComboBox<String> location = combo(locations.stream().map(p -> p.name).toArray(String[]::new));
        TextField normal = textField("Normal hourly price");
        TextField peak = textField("Peak hourly price");

        Runnable loadCurrentPrice = () -> {
            ParkingLocation p = findLocation(location.getValue());
            if (p != null) {
                normal.setText(String.format("%.0f", p.price));
                peak.setText(String.format("%.0f", p.price * 1.4));
            }
        };
        loadCurrentPrice.run();
        location.setOnAction(e -> loadCurrentPrice.run());

        VBox pricing = panel("Parking Pricing Configuration");
        addVioletHoverAnimation(pricing);
        pricing.getChildren().addAll(
                formRow("Facility", location),
                formRow("Normal Price", normal),
                formRow("Peak Price", peak),
                primaryButton("Save Pricing", () -> {
                    try {
                        ParkingLocation p = findLocation(location.getValue());
                        if (p == null) { warning("Select a valid facility."); return; }
                        double value = Double.parseDouble(normal.getText());
                        double peakValue = Double.parseDouble(peak.getText());
                        if (value < 0 || peakValue < 0) { shakeNode(normal); warning("Price cannot be negative."); return; }
                        p.price = value;
                        info("Pricing updated for " + p.name + " (₹" + String.format("%.0f", value) + "/hr)");
                    } catch (NumberFormatException ex) { shakeNode(normal); warning("Enter valid prices."); }
                })
        );

        TextField commission = textField(String.valueOf(marketplaceCommission));
        VBox commissionPanel = panel("Marketplace Commission");
        commissionPanel.getChildren().addAll(formRow("Commission (%)", commission),
                primaryButton("Update Commission", () -> {
                    try {
                        int value = Integer.parseInt(commission.getText());
                        if (value < 0 || value > 100) { shakeNode(commission); warning("Commission must be between 0 and 100."); return; }
                        marketplaceCommission = value;
                        info("Marketplace commission updated to " + value + "%");
                        navigateTo("Pricing & Revenue");
                    } catch (NumberFormatException ex) { shakeNode(commission); warning("Enter a valid percentage."); }
                }));

        pageContent.getChildren().addAll(pricing, commissionPanel);

        CategoryAxis x = new CategoryAxis();
        NumberAxis y = new NumberAxis(0, 55000, 10000);
        y.setAutoRanging(false);
        x.setCategories(FXCollections.observableArrayList("Jan", "Feb", "Mar", "Apr", "May", "Jun"));

        BarChart<String, Number> chart = new BarChart<>(x, y);
        chart.setTitle("Revenue Overview");
        chart.setLegendVisible(false);
        chart.setAnimated(false);
        chart.setCategoryGap(28);
        chart.setBarGap(6);
        chart.setMinHeight(320);
        chart.setPrefHeight(350);

        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.getData().addAll(
                new XYChart.Data<>("Jan", 25000), new XYChart.Data<>("Feb", 32000),
                new XYChart.Data<>("Mar", 41000), new XYChart.Data<>("Apr", 36000),
                new XYChart.Data<>("May", 49000), new XYChart.Data<>("Jun", totalRevenue)
        );
        chart.getData().add(series);

        x.setStyle("-fx-tick-label-fill: #111827; -fx-font-weight: bold;");
        y.setStyle("-fx-tick-label-fill: #111827; -fx-font-weight: bold;");

        Platform.runLater(() -> {
            Node chartTitle = chart.lookup(".chart-title");
            if (chartTitle != null) {
                chartTitle.setStyle("-fx-text-fill: #000000; -fx-font-weight: bold; -fx-font-size: 16px;");
            }
        });

        VBox chartPanel = panel("Monthly Revenue Analysis");
        addVioletHoverAnimation(chartPanel);
        chartPanel.getChildren().add(chart);
        pageContent.getChildren().add(chartPanel);

        TextField discount = textField("Discount percentage");
        VBox discountPanel = panel("Demand-Based Discounts");
        discountPanel.getChildren().addAll(formRow("Discount (%)", discount),
                primaryButton("Create Discount", () -> {
                    try {
                        double value = Double.parseDouble(discount.getText());
                        if (value <= 0 || value > 100) { shakeNode(discount); warning("Discount must be between 1 and 100."); return; }
                        info(value + "% discount created for this session.");
                    } catch (NumberFormatException ex) { shakeNode(discount); warning("Enter valid discount."); }
                }));
        pageContent.getChildren().add(discountPanel);
    }

    // =====================================================
    // 6. PAYMENTS & INVOICES
    // =====================================================

    private void showInvoices() {
        TableView<Invoice> table = createTable(invoices);
        table.getColumns().add(column("Invoice ID", i -> i.id));
        table.getColumns().add(column("Customer", i -> i.customer));
        table.getColumns().add(column("Amount", i -> "₹" + i.amount));
        table.getColumns().add(column("Payment Status", i -> i.status));

        pageContent.getChildren().addAll(heading("Payments & Invoice Management"),
                card("Total Invoices", String.valueOf(invoices.size()), "Generated invoices", "▧"), table,
                primaryButton("Generate Invoice", () -> {
                    invoices.add(new Invoice("INV" + (invoices.size() + 101), "New Customer", 250, "Pending"));
                    navigateTo("Payments & Invoices"); info("Invoice generated.");
                }));
    }

    // =====================================================
    // 7. STAFF & MAINTENANCE
    // =====================================================

    private void showStaffMaintenance() {
        pageContent.getChildren().add(toolbar("Parking Staff Management", primaryButton("+ Add Staff", this::addStaff)));
        TableView<Staff> staffTable = createTable(staffMembers);
        staffTable.getColumns().add(column("Staff ID", s -> s.id));
        staffTable.getColumns().add(column("Name", s -> s.name));
        staffTable.getColumns().add(column("Designation", s -> s.role));
        staffTable.getColumns().add(column("Phone", s -> s.phone));
        staffTable.getColumns().add(column("Status", s -> s.status));
        pageContent.getChildren().add(staffTable);

        pageContent.getChildren().add(toolbar("Maintenance Management", primaryButton("+ New Maintenance Task", this::addMaintenance)));
        TableView<Maintenance> maintenanceTable = createTable(maintenanceList);
        maintenanceTable.getColumns().add(column("Task ID", m -> m.id));
        maintenanceTable.getColumns().add(column("Facility", m -> m.location));
        maintenanceTable.getColumns().add(column("Equipment", m -> m.equipment));
        maintenanceTable.getColumns().add(column("Priority", m -> m.priority));
        maintenanceTable.getColumns().add(column("Status", m -> m.status));
        pageContent.getChildren().add(maintenanceTable);
    }

    private void addStaff() {
        TextField name = textField("Staff name");
        TextField phone = textField("Phone number");
        ComboBox<String> role = combo("Parking Supervisor", "Gate Operator", "Security Staff", "Billing Executive");
        VBox form = panel("Add New Staff Member");
        form.getChildren().addAll(formRow("Name", name), formRow("Phone", phone), formRow("Designation", role),
                primaryButton("Save Staff", () -> {
                    if (name.getText().isBlank() || phone.getText().isBlank()) { shakeNode(name); warning("Enter staff details."); return; }
                    staffMembers.add(new Staff("ST" + (staffMembers.size() + 101), name.getText(), role.getValue(), phone.getText(), "Active"));
                    info("Staff member added."); navigateTo("Staff & Maintenance");
                }));
        pageContent.getChildren().add(form);
    }

    private void addMaintenance() {
        TextField equipment = textField("Equipment name");
        ComboBox<String> location = combo(locations.stream().map(p -> p.name).toArray(String[]::new));
        ComboBox<String> priority = combo("High", "Medium", "Low");
        VBox form = panel("Create Maintenance Task");
        form.getChildren().addAll(formRow("Equipment", equipment), formRow("Facility", location), formRow("Priority", priority),
                primaryButton("Create Task", () -> {
                    if (equipment.getText().isBlank()) { shakeNode(equipment); warning("Enter equipment name."); return; }
                    maintenanceList.add(new Maintenance("MT" + (maintenanceList.size() + 101), location.getValue(), equipment.getText(), priority.getValue(), "Pending"));
                    navigateTo("Staff & Maintenance"); info("Maintenance task created.");
                }));
        pageContent.getChildren().add(form);
    }

    // =====================================================
    // 8. EV & EQUIPMENT (ANIMATED GLAMOROUS CARDS)
    // =====================================================

    private void showEVEquipment() {
        HBox stats = new HBox(15,
                card("Total EV Chargers", "12", "Configured charger units", "⚡"),
                card("Available Chargers", "8", "Ready for charging", "✓"),
                card("Charging Sessions", "24", "Sample daily sessions", "↻")
        );
        for (Node n : stats.getChildren()) HBox.setHgrow(n, Priority.ALWAYS);
        pageContent.getChildren().addAll(heading("EV Charging Management"), stats);

        for (ParkingLocation p : locations) {
            CheckBox ev = new CheckBox("EV Charging Available");
            ev.setSelected(p.evAvailable);
            ev.setStyle("-fx-text-fill: #111827; -fx-font-weight: bold; -fx-font-size: 13px;");
            VBox box = panel(p.name);
            addVioletHoverAnimation(box);
            box.getChildren().addAll(
                    muted("Configure EV charger availability"),
                    ev,
                    primaryButton("Save EV Configuration", () -> {
                        p.evAvailable = ev.isSelected();
                        info("EV configuration updated for " + p.name);
                    })
            );
            pageContent.getChildren().add(box);
        }

        pageContent.getChildren().add(heading("Equipment Notifications"));
        for (String message : new ArrayList<>(notifications)) {
            HBox alert = new HBox(12);
            alert.setPadding(new Insets(15));
            alert.setAlignment(Pos.CENTER_LEFT);
            alert.setStyle(
                    "-fx-background-color: linear-gradient(to right, #F5EEFF, #E4D5FA);" +
                    "-fx-background-radius:12;" +
                    "-fx-border-color:#A855F7;" +
                    "-fx-border-radius:12;" +
                    "-fx-border-width:1.2;"
            );
            Label text = new Label("⚠  " + message);
            text.setStyle("-fx-text-fill: #000000; -fx-font-family: 'Arial'; -fx-font-size: 13px; -fx-font-weight: bold;");
            Region space = new Region();
            HBox.setHgrow(space, Priority.ALWAYS);
            Button resolve = secondaryButton("Resolve", () -> { notifications.remove(message); navigateTo("EV & Equipment"); });
            alert.getChildren().addAll(text, space, resolve);
            pageContent.getChildren().add(alert);
        }

        pageContent.getChildren().add(primaryButton("Add Equipment Alert", () -> {
            TextInputDialog dialog = new TextInputDialog();
            dialog.setTitle("New Equipment Alert"); dialog.setHeaderText("Add an alert"); dialog.setContentText("Alert message:");
            dialog.showAndWait().ifPresent(value -> {
                if (!value.isBlank()) { notifications.add(value); navigateTo("EV & Equipment"); }
            });
        }));
    }

    // =====================================================
    // 9. CUSTOMERS & REVIEWS
    // =====================================================

    private void showCustomers() {
        pageContent.getChildren().addAll(
                card("Loyalty Members", "246", "Sample loyalty accounts", "♧"),
                card("Rewards Redeemed", "89", "Sample redeemed rewards", "★"),
                heading("Customer Reviews")
        );
        for (Review review : reviews) {
            VBox box = panel(review.customer);
            addVioletHoverAnimation(box);
            Label stars = new Label("★".repeat(review.rating));
            stars.setStyle("-fx-text-fill: " + ORANGE + "; -fx-font-family: 'Arial'; -fx-font-size: 19px; -fx-font-weight: bold;");
            Label comment = new Label(review.comment);
            comment.setStyle("-fx-text-fill: #000000; -fx-font-family: 'Arial'; -fx-font-size: 13px; -fx-font-weight: bold;");
            box.getChildren().addAll(muted(review.location), stars, comment,
                    secondaryButton("Reply to Review", () -> {
                        TextInputDialog dialog = new TextInputDialog();
                        dialog.setTitle("Customer Reply"); dialog.setHeaderText("Reply to " + review.customer); dialog.setContentText("Your reply:");
                        dialog.showAndWait().ifPresent(reply -> { if (!reply.isBlank()) info("Reply saved for this session."); });
                    }));
            pageContent.getChildren().add(box);
        }

        TextField company = textField("Company name");
        TextField contact = textField("Contact person");
        TextField spaces = textField("Required parking spaces");
        VBox corporate = panel("Corporate Parking Contracts");
        corporate.getChildren().addAll(formRow("Company", company), formRow("Contact", contact), formRow("Spaces", spaces),
                primaryButton("Create Contract", () -> {
                    if (company.getText().isBlank() || contact.getText().isBlank()) { shakeNode(company); warning("Enter company details."); return; }
                    info("Corporate contract created for this session.");
                }));
        pageContent.getChildren().add(corporate);
    }

    // =====================================================
    // 10. ANALYTICS & REPORTS (LARGE PIE + CLICK-TO-OPEN REPORTS)
    // =====================================================

    private void showAnalytics() {
        pageContent.getChildren().addAll(statCards(), heading("Occupancy Analytics"));

        PieChart pie = new PieChart();
        PieChart.Data occupiedData = new PieChart.Data("Occupied (" + getOccupiedSlots() + ")", getOccupiedSlots());
        PieChart.Data availableData = new PieChart.Data("Available (" + getAvailableSlots() + ")", getAvailableSlots());
        pie.getData().addAll(occupiedData, availableData);
        pie.setTitle("Overall Parking Occupancy (Live)");
        pie.setLegendSide(Side.RIGHT);
        pie.setLabelsVisible(true);
        pie.setMinHeight(460);
        pie.setPrefHeight(500);
        pie.setMaxWidth(Double.MAX_VALUE);
        pie.setAnimated(true);

        Platform.runLater(() -> {
            Node pieTitle = pie.lookup(".chart-title");
            if (pieTitle != null) {
                pieTitle.setStyle("-fx-text-fill: #000000; -fx-font-weight: bold; -fx-font-size: 16px;");
            }
        });

        ScaleTransition piePulse = new ScaleTransition(Duration.seconds(2.2), pie);
        piePulse.setFromX(0.98); piePulse.setFromY(0.98);
        piePulse.setToX(1.03); piePulse.setToY(1.03);
        piePulse.setAutoReverse(true);
        piePulse.setCycleCount(Animation.INDEFINITE);
        piePulse.setInterpolator(Interpolator.EASE_BOTH);
        piePulse.play();
        activeChartAnimations.add(piePulse);

        int baseOccupied = getOccupiedSlots();
        int baseAvailable = getAvailableSlots();
        Timeline pieWave = new Timeline(new KeyFrame(Duration.seconds(2.0), e -> {
            double shift = (Math.random() * 14) - 7;
            occupiedData.setPieValue(Math.max(10, baseOccupied + shift));
            availableData.setPieValue(Math.max(10, baseAvailable - shift));
        }));
        pieWave.setCycleCount(Animation.INDEFINITE);
        pieWave.play();
        activeChartAnimations.add(pieWave);

        VBox pieCard = panel("Occupancy Distribution");
        addVioletHoverAnimation(pieCard);
        pieCard.setAlignment(Pos.CENTER);
        pieCard.getChildren().add(pie);
        pageContent.getChildren().add(pieCard);

        CategoryAxis x = new CategoryAxis();
        NumberAxis y = new NumberAxis(0, 100, 10);
        y.setAutoRanging(false);
        x.setStyle("-fx-tick-label-fill: #111827; -fx-font-weight: bold;");
        y.setStyle("-fx-tick-label-fill: #111827; -fx-font-weight: bold;");

        LineChart<String, Number> peak = new LineChart<>(x, y);
        peak.setTitle("Peak-Hour Occupancy (Live)");
        peak.setPrefHeight(360);
        peak.setAnimated(true);

        Platform.runLater(() -> {
            Node lineTitle = peak.lookup(".chart-title");
            if (lineTitle != null) {
                lineTitle.setStyle("-fx-text-fill: #000000; -fx-font-weight: bold; -fx-font-size: 16px;");
            }
        });

        XYChart.Series<String, Number> series = new XYChart.Series<>();
        int[] baseValues = {20, 45, 75, 85, 70, 95, 55};
        String[] times = {"8 AM", "10 AM", "12 PM", "2 PM", "4 PM", "6 PM", "8 PM"};
        for (int i = 0; i < times.length; i++) {
            series.getData().add(new XYChart.Data<>(times[i], baseValues[i]));
        }
        peak.getData().add(series);

        final int[] tick = {0};
        Timeline lineWave = new Timeline(new KeyFrame(Duration.millis(900), e -> {
            tick[0]++;
            for (int i = 0; i < series.getData().size(); i++) {
                double offset = Math.sin((tick[0] + i) * 0.7) * 9;
                double nextVal = Math.max(8, Math.min(98, baseValues[i] + offset));
                series.getData().get(i).setYValue(nextVal);
            }
        }));
        lineWave.setCycleCount(Animation.INDEFINITE);
        lineWave.play();
        activeChartAnimations.add(lineWave);

        VBox lineCard = panel("Live Peak-Hour Occupancy Trend");
        addVioletHoverAnimation(lineCard);
        lineCard.getChildren().add(peak);
        pageContent.getChildren().add(lineCard);

        pageContent.getChildren().add(heading("Business Reports"));

        VBox reportViewer = panel("Report Viewer");
        addVioletHoverAnimation(reportViewer);
        reportViewer.setVisible(false);
        reportViewer.setManaged(false);

        Label reportTitleLbl = (Label) reportViewer.getChildren().get(0);
        TextArea reportArea = new TextArea();
        reportArea.setEditable(false);
        reportArea.setPrefHeight(260);
        reportArea.setStyle("-fx-control-inner-background:#FFFFFF;-fx-text-fill:#000000;-fx-font-family:'Consolas';-fx-font-size:13px;");

        final String[] currentReportName = {""};

        HBox reportActions = new HBox(12,
                primaryButton("Save Report File", () -> saveReportToFile(currentReportName[0], reportArea.getText())),
                secondaryButton("Close Report", () -> {
                    reportViewer.setVisible(false);
                    reportViewer.setManaged(false);
                })
        );

        reportViewer.getChildren().addAll(reportArea, reportActions);

        String[] reports = {
                "Parking Occupancy Report",
                "Revenue Report",
                "Booking Report",
                "Staff Report",
                "Maintenance Report",
                "Customer Review Report"
        };

        FlowPane reportButtons = new FlowPane(12, 12);
        for (String report : reports) {
            Button btn = secondaryButton("View " + report, () -> {
                currentReportName[0] = report;
                reportTitleLbl.setText(report);
                reportArea.setText(buildReportText(report));

                reportViewer.setVisible(true);
                reportViewer.setManaged(true);

                FadeTransition ft = new FadeTransition(Duration.millis(260), reportViewer);
                ft.setFromValue(0.2);
                ft.setToValue(1.0);
                ft.play();

                info("Opened " + report);
            });
            reportButtons.getChildren().add(btn);
        }

        pageContent.getChildren().addAll(reportButtons, reportViewer);
    }

    private void saveReportToFile(String reportName, String content) {
        if (reportName == null || reportName.isEmpty()) return;
        FileChooser chooser = new FileChooser();
        chooser.setTitle("Save " + reportName);
        chooser.setInitialFileName(reportName.replace(" ", "_") + "_" + LocalDate.now() + ".txt");
        chooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Text Report (*.txt)", "*.txt"),
                new FileChooser.ExtensionFilter("All Files (*.*)", "*.*")
        );
        File file = chooser.showSaveDialog(mainStage);
        if (file != null) {
            try {
                java.nio.file.Files.writeString(file.toPath(), content);
                info("Saved to " + file.getName());
            } catch (Exception ex) {
                warning("Could not save report: " + ex.getMessage());
            }
        }
    }

    private String buildReportText(String report) {
        StringBuilder sb = new StringBuilder();
        sb.append("====================================================\n");
        sb.append("  ").append(report.toUpperCase()).append("\n");
        sb.append("  Generated: ").append(LocalDate.now()).append("\n");
        sb.append("====================================================\n\n");

        switch (report) {
            case "Parking Occupancy Report":
                sb.append("Total Facilities : ").append(locations.size()).append("\n");
                sb.append("Total Slots      : ").append(getTotalSlots()).append("\n");
                sb.append("Occupied Slots   : ").append(getOccupiedSlots()).append("\n");
                sb.append("Available Slots  : ").append(getAvailableSlots()).append("\n\n");
                for (ParkingLocation p : locations) {
                    sb.append(String.format("- %-24s | Total: %3d | Occupied: %3d | Available: %3d | %s\n",
                            p.name, p.totalSlots, p.occupiedSlots, p.availableSlots, p.verification));
                }
                break;

            case "Revenue Report":
                sb.append("Total Revenue          : ₹").append(String.format("%.2f", totalRevenue)).append("\n");
                sb.append("Marketplace Commission : ").append(marketplaceCommission).append("%\n");
                sb.append("Net Earnings (est.)    : ₹").append(String.format("%.2f", totalRevenue * (1 - marketplaceCommission / 100.0))).append("\n\n");
                for (ParkingLocation p : locations) {
                    sb.append(String.format("- %-24s | Rate: ₹%.0f/hr | Active Vehicles: %d\n", p.name, p.price, p.occupiedSlots));
                }
                break;

            case "Booking Report":
                sb.append("Total Bookings : ").append(totalBookings).append("\n");
                sb.append("Today's Entries: ").append(totalEntries).append("\n");
                sb.append("Today's Exits  : ").append(totalExits).append("\n\n");
                for (Booking b : bookings) {
                    sb.append(String.format("- %s | %-15s | %-10s | ₹%.0f | %s\n", b.id, b.customer, b.vehicleNumber, b.amount, b.status));
                }
                break;

            case "Staff Report":
                sb.append("Total Staff Members: ").append(staffMembers.size()).append("\n\n");
                for (Staff s : staffMembers) {
                    sb.append(String.format("- %s | %-16s | %-18s | %s | %s\n", s.id, s.name, s.role, s.phone, s.status));
                }
                break;

            case "Maintenance Report":
                sb.append("Total Maintenance Tasks: ").append(maintenanceList.size()).append("\n\n");
                for (Maintenance m : maintenanceList) {
                    sb.append(String.format("- %s | %-22s | %-14s | %-6s | %s\n", m.id, m.location, m.equipment, m.priority, m.status));
                }
                break;

            case "Customer Review Report":
                sb.append("Total Reviews: ").append(reviews.size()).append("\n\n");
                for (Review r : reviews) {
                    sb.append(String.format("- %-15s | %-22s | %d/5 Stars\n  \"%s\"\n\n", r.customer, r.location, r.rating, r.comment));
                }
                break;

            default:
                sb.append("No data available.");
        }
        return sb.toString();
    }

    // =====================================================
    // 11. OWNER PROFILE
    // =====================================================

    private void showProfile() {
        VBox profile = panel("Owner Profile Information");
        HBox top = new HBox(20); top.setAlignment(Pos.CENTER_LEFT);
        ImageView photo = new ImageView(); photo.setFitWidth(115); photo.setFitHeight(115); photo.setPreserveRatio(false);
        if (profileImage != null) photo.setImage(profileImage);

        StackPane photoFrame = new StackPane();
        photoFrame.setPrefSize(120, 120); photoFrame.setMaxSize(120, 120);
        photoFrame.setStyle("-fx-background-color:" + PURPLE_LIGHT + ";-fx-background-radius:60;-fx-border-color:" + PURPLE + ";-fx-border-width:3;-fx-border-radius:60;");
        Label defaultAvatar = new Label("O");
        defaultAvatar.setStyle("-fx-text-fill: " + PURPLE_DARK + "; -fx-font-family: 'Arial'; -fx-font-size: 40px; -fx-font-weight: bold;");
        photoFrame.getChildren().add(profileImage != null ? photo : defaultAvatar);

        VBox photoDetails = new VBox(10);
        Label owner = new Label(ownerName);
        owner.setStyle("-fx-text-fill: #000000; -fx-font-family: 'Arial'; -fx-font-size: 19px; -fx-font-weight: bold;");
        photoDetails.getChildren().addAll(owner, muted("Parking Business Owner"), secondaryButton("Upload Profile Photo", this::uploadProfilePhoto));
        top.getChildren().addAll(photoFrame, photoDetails);

        TextField name = textField(ownerName);
        TextField email = textField(ownerEmail);
        TextField phone = textField(ownerPhone);
        TextField business = textField(businessName);
        TextField address = textField(ownerAddress);

        profile.getChildren().addAll(top, new Region(), heading("Personal Information"),
                formRow("Owner Name", name), formRow("Email Address", email), formRow("Mobile Number", phone),
                heading("Business Information"), formRow("Business Name", business), formRow("Business Address", address),
                primaryButton("Save Profile Changes", () -> {
                    if (name.getText().isBlank() || email.getText().isBlank()) { shakeNode(name); warning("Name and email are required."); return; }
                    if (!email.getText().contains("@")) { shakeNode(email); warning("Enter a valid email address."); return; }
                    ownerName = name.getText(); ownerEmail = email.getText(); ownerPhone = phone.getText();
                    businessName = business.getText(); ownerAddress = address.getText();
                    info("Owner profile updated successfully."); navigateTo("Owner Profile");
                }));
        pageContent.getChildren().add(profile);
    }

    private void uploadProfilePhoto() {
        FileChooser chooser = new FileChooser();
        chooser.setTitle("Choose Owner Profile Photo");
        chooser.getExtensionFilters().addAll(new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg"));
        File file = chooser.showOpenDialog(mainStage);
        if (file != null) {
            try {
                profileImage = new Image(file.toURI().toString());
                if (profileImage.isError()) { warning("Unable to load selected image."); profileImage = null; return; }
                navigateTo("Owner Profile");
            } catch (Exception ex) { warning("Unable to load profile image."); }
        }
    }

    // =====================================================
    // 12. SETTINGS
    // =====================================================

    private void showSettings() {
        VBox settings = panel("Notification Preferences");
        CheckBox booking = new CheckBox("Booking Notifications");
        CheckBox revenue = new CheckBox("Revenue Notifications");
        CheckBox equipment = new CheckBox("Equipment Failure Alerts");
        CheckBox staff = new CheckBox("Staff Activity Notifications");
        CheckBox email = new CheckBox("Email Notifications");
        CheckBox security = new CheckBox("Security Alerts");
        booking.setSelected(true); equipment.setSelected(true); security.setSelected(true);
        for (CheckBox check : Arrays.asList(booking, revenue, equipment, staff, email, security)) {
            check.setStyle("-fx-text-fill: #000000; -fx-font-family: 'Arial'; -fx-font-size: 13px; -fx-font-weight: bold;");
        }
        settings.getChildren().addAll(booking, revenue, equipment, staff, email, security,
                primaryButton("Save Preferences", () -> info("Notification preferences saved for this session.")));

        VBox emergency = panel("Emergency Closure");
        ComboBox<String> location = combo(locations.stream().map(p -> p.name).toArray(String[]::new));
        TextField reason = textField("Reason for emergency closure");
        emergency.getChildren().addAll(muted("Use this option only during a genuine emergency."),
                formRow("Facility", location), formRow("Reason", reason),
                primaryButton("Close Parking Facility", () -> {
                    if (reason.getText().isBlank()) { shakeNode(reason); warning("Enter a closure reason."); return; }
                    if (confirm("Confirm emergency closure?")) {
                        ParkingLocation p = findLocation(location.getValue());
                        if (p != null) { p.verification = "Emergency Closed"; p.availableSlots = 0; }
                        notifications.add("Emergency closure: " + location.getValue() + " - " + reason.getText());
                        info("Facility marked as emergency closed."); navigateTo("Settings");
                    }
                }));
        pageContent.getChildren().addAll(settings, emergency);
    }

    // =====================================================
    // UTILITIES & GLAMOROUS HOVER ANIMATION
    // =====================================================

    private ParkingLocation findLocation(String name) {
        for (ParkingLocation p : locations) {
            if (p.name.equals(name)) return p;
        }
        return null;
    }

    private void logout() {
        stopChartAnimations();
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("ParkPilot Logout");
        alert.setHeaderText("Are you sure you want to logout?");
        alert.setContentText("You will leave the Owner Dashboard.");
        alert.showAndWait().ifPresent(result -> { if (result == ButtonType.OK) mainStage.close(); });
    }

    private void addVioletHoverAnimation(Region card) {
        String normalStyle =
                "-fx-background-color: linear-gradient(to bottom right, #F5EEFF 0%, #E0CEFF 55%, #D5BCFF 100%);" +
                "-fx-background-radius: 18;" +
                "-fx-border-color: linear-gradient(to bottom right, #FFFFFF, #A855F7);" +
                "-fx-border-radius: 18;" +
                "-fx-border-width: 1.6;";

        DropShadow shadow = new DropShadow();
        shadow.setColor(Color.rgb(91, 33, 182, 0.20));
        shadow.setRadius(14);
        shadow.setOffsetY(5);
        card.setStyle(normalStyle);
        card.setEffect(shadow);

        Color startTop = Color.web("#F5EEFF"), endTop = Color.web("#E9D5FF");
        Color startBottom = Color.web("#D5BCFF"), endBottom = Color.web("#C084FC");
        Color startBorder = Color.web("#A855F7"), endBorder = Color.web("#6D28D9");
        Color startShadow = Color.rgb(91, 33, 182, 0.20), endShadow = Color.rgb(124, 58, 237, 0.48);

        DoubleProperty progress = new SimpleDoubleProperty(0);
        progress.addListener((obs, oldVal, newVal) -> {
            double t = newVal.doubleValue();
            card.setStyle(String.format(
                    "-fx-background-color: linear-gradient(to bottom right, %s 0%%, %s 100%%);" +
                    "-fx-background-radius: 18;" +
                    "-fx-border-color: %s;" +
                    "-fx-border-radius: 18;" +
                    "-fx-border-width: %.2f;",
                    toHex(startTop.interpolate(endTop, t)),
                    toHex(startBottom.interpolate(endBottom, t)),
                    toHex(startBorder.interpolate(endBorder, t)),
                    1.6 + (0.9 * t)
            ));
            shadow.setColor(startShadow.interpolate(endShadow, t));
            shadow.setRadius(14 + (14 * t));
            shadow.setOffsetY(5 + (5 * t));
        });

        card.setOnMouseEntered(e -> {
            card.setCursor(Cursor.HAND);
            new Timeline(new KeyFrame(Duration.millis(210),
                    new KeyValue(progress, 1, Interpolator.EASE_OUT),
                    new KeyValue(card.scaleXProperty(), 1.03, Interpolator.EASE_OUT),
                    new KeyValue(card.scaleYProperty(), 1.03, Interpolator.EASE_OUT),
                    new KeyValue(card.translateYProperty(), -5, Interpolator.EASE_OUT)
            )).play();
        });

        card.setOnMouseExited(e -> new Timeline(new KeyFrame(Duration.millis(210),
                new KeyValue(progress, 0, Interpolator.EASE_IN),
                new KeyValue(card.scaleXProperty(), 1.0, Interpolator.EASE_IN),
                new KeyValue(card.scaleYProperty(), 1.0, Interpolator.EASE_IN),
                new KeyValue(card.translateYProperty(), 0, Interpolator.EASE_IN)
        )).play());
    }

    private String toHex(Color c) {
        return String.format("#%02X%02X%02X",
                (int) Math.round(c.getRed() * 255),
                (int) Math.round(c.getGreen() * 255),
                (int) Math.round(c.getBlue() * 255));
    }

    // =====================================================
    // DATA MODELS
    // =====================================================

    private static class ParkingLocation {
        String id, name, address, verification;
        int totalSlots, occupiedSlots, availableSlots;
        double price;
        boolean evAvailable = false;

        ParkingLocation(String id, String name, String address, int totalSlots, int occupiedSlots, double price, String verification) {
            this.id = id; this.name = name; this.address = address;
            this.totalSlots = totalSlots; this.occupiedSlots = occupiedSlots;
            this.availableSlots = totalSlots - occupiedSlots;
            this.price = price; this.verification = verification;
        }
    }

    private static class Booking {
        String id, customer, vehicleNumber, location, vehicle, status, time;
        double amount;

        Booking(String id, String customer, String vehicleNumber, String location, String vehicle, double amount, String status, String time) {
            this.id = id; this.customer = customer; this.vehicleNumber = vehicleNumber;
            this.location = location; this.vehicle = vehicle; this.amount = amount;
            this.status = status; this.time = time;
        }
    }

    private static class Staff {
        String id, name, role, phone, status;

        Staff(String id, String name, String role, String phone, String status) {
            this.id = id; this.name = name; this.role = role; this.phone = phone; this.status = status;
        }
    }

    private static class Maintenance {
        String id, location, equipment, priority, status;

        Maintenance(String id, String location, String equipment, String priority, String status) {
            this.id = id; this.location = location; this.equipment = equipment; this.priority = priority; this.status = status;
        }
    }

    private static class Review {
        String customer, location, comment;
        int rating;

        Review(String customer, String location, int rating, String comment) {
            this.customer = customer; this.location = location; this.rating = rating; this.comment = comment;
        }
    }

    private static class QueueEntry {
        String id, customer, vehicle, type, status;

        QueueEntry(String id, String customer, String vehicle, String type, String status) {
            this.id = id; this.customer = customer; this.vehicle = vehicle; this.type = type; this.status = status;
        }
    }

    private static class Invoice {
        String id, customer, status;
        double amount;

        Invoice(String id, String customer, double amount, String status) {
            this.id = id; this.customer = customer; this.amount = amount; this.status = status;
        }
    }

    // =====================================================
    // MAIN
    // =====================================================

    public static void main(String[] args) {
        launch(args);
    }
}
*/
package src.com.parkandshop.view.owner;

import javafx.animation.*;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.collections.*;
import javafx.geometry.*;
import javafx.scene.*;
import javafx.scene.chart.*;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.File;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class OwnerDashboard extends Application {

    // =====================================================
    // GLAMOROUS GLASSY VIOLET THEME (SIDEBAR REMAINS DARK VIOLET)
    // =====================================================

    private static final String SIDEBAR = "#24143F";
    private static final String SIDEBAR_HOVER = "#49306D";
    private static final String PURPLE = "#8049D6";
    private static final String PURPLE_DARK = "#542B91";
    private static final String PURPLE_LIGHT = "#E4D5FA";
    private static final String TEXT_DARK = "#111827";
    private static final String GREEN = "#065F46";
    private static final String RED = "#D84D68";
    private static final String ORANGE = "#D97706";

    private StackPane appContainer;
    private BorderPane root;
    private VBox pageContent;
    private VBox menuContainer;
    private Label toastLabel;

    private Label pageTitle;
    private Label pageSubtitle;
    private Label headerDate;

    private Stage mainStage;

    // Track active analytics animations so they stop cleanly when changing pages
    private final List<Animation> activeChartAnimations = new ArrayList<>();

    private String currentPage = "Overview";
    private String ownerName = "Parking Business Owner";
    private String ownerEmail = "owner@example.com";
    private String ownerPhone = "";
    private String businessName = "ParkPilot Parking";
    private String ownerAddress = "";
    private Image profileImage;

    // =====================================================
    // APPLICATION DATA
    // =====================================================

    private final ObservableList<ParkingLocation> locations = FXCollections.observableArrayList();
    private final ObservableList<Booking> bookings = FXCollections.observableArrayList();
    private final ObservableList<Staff> staffMembers = FXCollections.observableArrayList();
    private final ObservableList<Maintenance> maintenanceList = FXCollections.observableArrayList();
    private final ObservableList<Review> reviews = FXCollections.observableArrayList();
    private final ObservableList<QueueEntry> waitingQueue = FXCollections.observableArrayList();
    private final ObservableList<Invoice> invoices = FXCollections.observableArrayList();
    private final ObservableList<String> notifications = FXCollections.observableArrayList();

    private int totalBookings = 186;
    private int totalEntries = 94;
    private int totalExits = 68;
    private int marketplaceCommission = 8;
    private double totalRevenue = 48250;

    // =====================================================
    // START
    // =====================================================

    @Override
    public void start(Stage stage) {
        mainStage = stage;
        initializeSampleData();

        root = new BorderPane();
        root.setStyle("-fx-background-color: linear-gradient(to bottom right, #E2D1FF 0%, #D4BCFA 45%, #EBDFFF 100%);");

        createSidebar();
        createMainLayout();

        // Floating animated toast notification overlay
        toastLabel = new Label();
        toastLabel.setVisible(false);
        toastLabel.setOpacity(0);
        toastLabel.setMouseTransparent(true);
        StackPane.setAlignment(toastLabel, Pos.BOTTOM_RIGHT);
        StackPane.setMargin(toastLabel, new Insets(0, 28, 28, 0));

        appContainer = new StackPane(root, toastLabel);

        Scene scene = new Scene(appContainer, 1536, 900);

        stage.setTitle("ParkPilot | Owner Dashboard");
        stage.setMinWidth(1150);
        stage.setMinHeight(680);
        stage.setMaximized(true);
        stage.setScene(scene);
        stage.show();

        navigateTo("Overview");
    }

    // =====================================================
    // SAMPLE DATA
    // =====================================================

    private void initializeSampleData() {
        locations.addAll(
                new ParkingLocation("PARK001", "Phoenix Mall Parking", "Viman Nagar, Pune", 120, 37, 30, "Verified"),
                new ParkingLocation("PARK002", "City Central Parking", "FC Road, Pune", 80, 22, 25, "Verified"),
                new ParkingLocation("PARK003", "Business Square", "Baner, Pune", 100, 61, 35, "Pending"),
                new ParkingLocation("PARK004", "Airport Smart Parking", "Viman Nagar, Pune", 150, 91, 50, "Verified")
        );

        bookings.addAll(
                new Booking("BK1001", "Rahul Sharma", "MH12AB1234", "Phoenix Mall Parking", "Car", 250, "Confirmed", "10:30 AM"),
                new Booking("BK1002", "Priya Patil", "MH14CD5678", "City Central Parking", "Car", 180, "Pending", "11:15 AM"),
                new Booking("BK1003", "Amit Joshi", "MH12EF9012", "Business Square", "Bike", 100, "Confirmed", "12:00 PM"),
                new Booking("BK1004", "Sneha Kulkarni", "MH12GH3456", "Airport Smart Parking", "Car", 400, "Completed", "09:00 AM"),
                new Booking("BK1005", "Rohit More", "MH12JK7890", "Phoenix Mall Parking", "SUV", 300, "Cancelled", "01:00 PM")
        );

        staffMembers.addAll(
                new Staff("ST001", "Aakash Pawar", "Parking Supervisor", "9876543210", "Active"),
                new Staff("ST002", "Neha Shah", "Gate Operator", "9876543211", "Active"),
                new Staff("ST003", "Vikas More", "Security Staff", "9876543212", "Active"),
                new Staff("ST004", "Riya Deshmukh", "Billing Executive", "9876543213", "On Leave")
        );

        maintenanceList.addAll(
                new Maintenance("MT001", "Phoenix Mall Parking", "Gate Barrier", "High", "Pending"),
                new Maintenance("MT002", "City Central Parking", "CCTV Camera", "Medium", "In Progress"),
                new Maintenance("MT003", "Airport Smart Parking", "EV Charger", "High", "Completed")
        );

        reviews.addAll(
                new Review("Rahul Sharma", "Phoenix Mall Parking", 5, "Excellent parking and security."),
                new Review("Priya Patil", "City Central Parking", 4, "Good service and convenient location."),
                new Review("Amit Joshi", "Business Square", 3, "Waiting time was slightly high.")
        );

        waitingQueue.addAll(
                new QueueEntry("Q001", "Karan Mehta", "MH12LM1111", "Car", "Waiting"),
                new QueueEntry("Q002", "Pooja Shah", "MH12NO2222", "SUV", "Waiting"),
                new QueueEntry("Q003", "Sahil Patil", "MH12PQ3333", "Bike", "Waiting")
        );

        invoices.addAll(
                new Invoice("INV001", "Rahul Sharma", 250, "Paid"),
                new Invoice("INV002", "Priya Patil", 180, "Pending"),
                new Invoice("INV003", "Sneha Kulkarni", 400, "Paid")
        );

        notifications.addAll(
                "New parking reservation received",
                "Phoenix Mall occupancy is above 65%",
                "EV charger maintenance required",
                "Monthly revenue report is ready"
        );
    }

    // =====================================================
    // GLAMOROUS GLOSSY DARK SIDEBAR WITH PARKPILOT LOGO
    // =====================================================

    private void createSidebar() {
        VBox sidebar = new VBox(0);
        sidebar.setPrefWidth(315);
        sidebar.setMinWidth(315);
        sidebar.setMaxWidth(315);
        sidebar.setStyle(
                "-fx-background-color: linear-gradient(to bottom, #1E0B3B 0%, #2D1457 45%, #17082E 100%);" +
                "-fx-border-color: transparent #7C3AED transparent transparent;" +
                "-fx-border-width: 0 2 0 0;"
        );
        sidebar.setEffect(new DropShadow(20, 4, 0, Color.rgb(76, 29, 149, 0.45)));

        // ---- BRAND HEADER WITH CUSTOM LOGO ----
        HBox brand = new HBox(14);
        brand.setAlignment(Pos.CENTER_LEFT);
        brand.setPadding(new Insets(22, 18, 22, 20));
        brand.setStyle(
                "-fx-background-color: linear-gradient(to right, rgba(139, 92, 246, 0.18), rgba(255, 255, 255, 0.04));" +
                "-fx-border-color: transparent transparent rgba(167, 139, 250, 0.28) transparent;" +
                "-fx-border-width: 0 0 1.2 0;"
        );

        // Frosted white glossy frame so the dark-blue + orange logo stands out crisply
        StackPane logoFrame = new StackPane();
        logoFrame.setPrefSize(64, 64);
        logoFrame.setMinSize(64, 64);
        logoFrame.setMaxSize(64, 64);
        logoFrame.setStyle(
                "-fx-background-color: linear-gradient(to bottom right, #FFFFFF, #F5EEFF);" +
                "-fx-background-radius: 16;" +
                "-fx-border-color: linear-gradient(to bottom right, #FFFFFF, #A855F7);" +
                "-fx-border-radius: 16;" +
                "-fx-border-width: 1.8;"
        );
        DropShadow logoGlow = new DropShadow(16, Color.rgb(168, 85, 247, 0.65));
        logoFrame.setEffect(logoGlow);

        Image logoImg = loadLogoImage();
        if (logoImg != null && !logoImg.isError()) {
            ImageView logoView = new ImageView(logoImg);
            logoView.setFitWidth(54);
            logoView.setFitHeight(54);
            logoView.setPreserveRatio(true);
            logoView.setSmooth(true);
            logoFrame.getChildren().add(logoView);
        } else {
            Label fallback = new Label("P");
            fallback.setStyle("-fx-text-fill: #2E1065; -fx-font-family: 'Arial'; -fx-font-size: 28px; -fx-font-weight: bold;");
            logoFrame.getChildren().add(fallback);
        }

        // Smooth breathing pulse + glowing halo animation on the logo frame
        ScaleTransition logoPulse = new ScaleTransition(Duration.seconds(2.0), logoFrame);
        logoPulse.setFromX(0.97); logoPulse.setFromY(0.97);
        logoPulse.setToX(1.05); logoPulse.setToY(1.05);
        logoPulse.setAutoReverse(true);
        logoPulse.setCycleCount(Animation.INDEFINITE);
        logoPulse.setInterpolator(Interpolator.EASE_BOTH);
        logoPulse.play();

        Timeline glowPulse = new Timeline(
                new KeyFrame(Duration.ZERO, new KeyValue(logoGlow.radiusProperty(), 12)),
                new KeyFrame(Duration.seconds(2.0), new KeyValue(logoGlow.radiusProperty(), 24))
        );
        glowPulse.setAutoReverse(true);
        glowPulse.setCycleCount(Animation.INDEFINITE);
        glowPulse.play();

        VBox brandText = new VBox(3);
        Label brandName = new Label("ParkPilot");
        brandName.setStyle("-fx-text-fill: #FFFFFF; -fx-font-family: 'Arial'; -fx-font-size: 23px; -fx-font-weight: bold;");
        Label brandSub = new Label("OWNER MANAGEMENT");
        brandSub.setStyle("-fx-text-fill: #C4B5FD; -fx-font-family: 'Arial'; -fx-font-size: 10.5px; -fx-font-weight: bold;");
        brandText.getChildren().addAll(brandName, brandSub);
        brand.getChildren().addAll(logoFrame, brandText);

        // ---- SECTION LABEL ----
        Label section = new Label("BUSINESS MANAGEMENT");
        section.setPadding(new Insets(16, 22, 10, 24));
        section.setStyle("-fx-text-fill: #A78BFA; -fx-font-family: 'Arial'; -fx-font-size: 11px; -fx-font-weight: bold;");

        // ---- MENU ITEMS ----
        menuContainer = new VBox(6);
        menuContainer.setPadding(new Insets(6, 14, 16, 14));

        String[][] items = {
                {"▦", "Overview"},
                {"⌂", "Parking Management"},
                {"▣", "Bookings & Operations"},
                {"◉", "Availability & Sharing"},
                {"₹", "Pricing & Revenue"},
                {"▧", "Payments & Invoices"},
                {"♙", "Staff & Maintenance"},
                {"⚡", "EV & Equipment"},
                {"☆", "Customers & Reviews"},
                {"▥", "Analytics & Reports"},
                {"♙", "Owner Profile"},
                {"⚙", "Settings"}
        };

        for (String[] item : items) {
            menuContainer.getChildren().add(createMenuButton(item[0], item[1]));
        }

        ScrollPane scroll = new ScrollPane(menuContainer);
        scroll.setFitToWidth(true);
        scroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scroll.setStyle("-fx-background-color:transparent;-fx-background:transparent;-fx-border-color:transparent;");
        VBox.setVgrow(scroll, Priority.ALWAYS);

        Region separator = new Region();
        separator.setPrefHeight(1.2);
        separator.setStyle("-fx-background-color: linear-gradient(to right, transparent, #8B5CF6, transparent);");

        // ---- GLOSSY OWNER PROFILE FOOTER ----
        HBox ownerBox = new HBox(12);
        ownerBox.setAlignment(Pos.CENTER_LEFT);
        ownerBox.setPadding(new Insets(16, 18, 18, 18));
        ownerBox.setStyle("-fx-background-color: rgba(255, 255, 255, 0.05);");
        ownerBox.setCursor(Cursor.HAND);
        ownerBox.setOnMouseClicked(e -> navigateTo("Owner Profile"));

        Label avatar = new Label("O");
        avatar.setPrefSize(44, 44);
        avatar.setAlignment(Pos.CENTER);
        avatar.setStyle(
                "-fx-background-color: linear-gradient(to bottom right, #9333EA, #6D28D9);" +
                "-fx-background-radius: 50;" +
                "-fx-border-color: rgba(255,255,255,0.45);" +
                "-fx-border-radius: 50;" +
                "-fx-border-width: 1.4;" +
                "-fx-text-fill: #FFFFFF;" +
                "-fx-font-family: 'Arial';" +
                "-fx-font-size: 19px;" +
                "-fx-font-weight: bold;"
        );

        VBox ownerInfo = new VBox(3);
        Label name = new Label(ownerName);
        name.setStyle("-fx-text-fill: #FFFFFF; -fx-font-family: 'Arial'; -fx-font-size: 13px; -fx-font-weight: bold;");
        Label role = new Label("Parking Business Owner");
        role.setStyle("-fx-text-fill: #C4B5FD; -fx-font-family: 'Arial'; -fx-font-size: 11px;");
        ownerInfo.getChildren().addAll(name, role);
        ownerBox.getChildren().addAll(avatar, ownerInfo);

        sidebar.getChildren().addAll(brand, section, scroll, separator, ownerBox);
        root.setLeft(sidebar);
    }

    private Image loadLogoImage() {
        try {
            File file = new File("assets\\images\\p.jpg.jpeg");
            if (file.exists()) {
                return new Image(file.toURI().toString());
            }
            File fileForward = new File("assets/images/p.jpg.jpeg");
            if (fileForward.exists()) {
                return new Image(fileForward.toURI().toString());
            }
        } catch (Exception ignored) {}
        try {
            java.net.URL res = getClass().getResource("/assets/images/p.jpg.jpeg");
            if (res != null) return new Image(res.toExternalForm());
        } catch (Exception ignored) {}
        return null;
    }

    private HBox createMenuButton(String icon, String title) {
        HBox button = new HBox(14);
        button.setAlignment(Pos.CENTER_LEFT);
        button.setPadding(new Insets(13, 14, 13, 18));
        button.setMaxWidth(Double.MAX_VALUE);
        button.setCursor(Cursor.HAND);
        button.setUserData(title);

        Label symbol = new Label(icon);
        symbol.setMinWidth(24);
        symbol.setStyle("-fx-text-fill: #DDD6FE; -fx-font-family: 'Arial'; -fx-font-size: 19px;");

        Label text = new Label(title);
        text.setStyle("-fx-text-fill: #DDD6FE; -fx-font-family: 'Arial'; -fx-font-size: 14px; -fx-font-weight: bold;");

        button.getChildren().addAll(symbol, text);
        button.setOnMouseClicked(e -> navigateTo(title));

        button.setOnMouseEntered(e -> {
            if (!title.equals(currentPage)) {
                button.setStyle(
                        "-fx-background-color: linear-gradient(to right, rgba(139, 92, 246, 0.42), rgba(168, 85, 247, 0.22));" +
                        "-fx-background-radius: 12;" +
                        "-fx-border-color: rgba(196, 181, 253, 0.45);" +
                        "-fx-border-radius: 12;" +
                        "-fx-border-width: 1.0;"
                );
                TranslateTransition nudge = new TranslateTransition(Duration.millis(140), button);
                nudge.setToX(6);
                nudge.setInterpolator(Interpolator.EASE_OUT);
                nudge.play();
            }
        });

        button.setOnMouseExited(e -> {
            TranslateTransition reset = new TranslateTransition(Duration.millis(140), button);
            reset.setToX(0);
            reset.setInterpolator(Interpolator.EASE_IN);
            reset.play();
            updateMenuSelection();
        });

        return button;
    }

    private void updateMenuSelection() {
        for (Node node : menuContainer.getChildren()) {
            HBox button = (HBox) node;
            String title = (String) button.getUserData();
            Label icon = (Label) button.getChildren().get(0);
            Label text = (Label) button.getChildren().get(1);

            if (title.equals(currentPage)) {
                button.setStyle(
                        "-fx-background-color: linear-gradient(to right, #7C3AED 0%, #9333EA 55%, #A855F7 100%);" +
                        "-fx-background-radius: 12;" +
                        "-fx-border-color: rgba(255, 255, 255, 0.45);" +
                        "-fx-border-radius: 12;" +
                        "-fx-border-width: 1.2;"
                );
                button.setEffect(new DropShadow(14, 0, 3, Color.rgb(147, 51, 234, 0.55)));
                icon.setStyle("-fx-text-fill: #FFFFFF; -fx-font-family: 'Arial'; -fx-font-size: 19px;");
                text.setStyle("-fx-text-fill: #FFFFFF; -fx-font-family: 'Arial'; -fx-font-size: 14px; -fx-font-weight: bold;");
            } else {
                button.setStyle("-fx-background-color: transparent;");
                button.setEffect(null);
                icon.setStyle("-fx-text-fill: #DDD6FE; -fx-font-family: 'Arial'; -fx-font-size: 19px;");
                text.setStyle("-fx-text-fill: #DDD6FE; -fx-font-family: 'Arial'; -fx-font-size: 14px; -fx-font-weight: bold;");
            }
        }
    }

    // =====================================================
    // MAIN HEADER (GLAMOROUS VIOLET GRADIENT + TOP-RIGHT LOGOUT)
    // =====================================================

    private void createMainLayout() {
        VBox main = new VBox(0);
        main.setStyle("-fx-background-color: linear-gradient(to bottom right, #E2D1FF 0%, #D4BCFA 45%, #EBDFFF 100%);");

        HBox header = new HBox(12);
        header.setPadding(new Insets(18, 24, 18, 24));
        header.setAlignment(Pos.CENTER_LEFT);
        header.setStyle(
                "-fx-background-color: linear-gradient(to right, rgba(235, 223, 255, 0.96), rgba(214, 191, 255, 0.94));" +
                "-fx-border-color: transparent transparent #9F7AEA transparent;" +
                "-fx-border-width: 1.5;" +
                "-fx-effect: dropshadow(gaussian, rgba(91, 33, 182, 0.18), 16, 0, 0, 4);"
        );

        VBox titleBox = new VBox(4);
        pageTitle = new Label("Overview");
        pageTitle.setStyle("-fx-text-fill: #000000; -fx-font-family: 'Arial'; -fx-font-size: 24px; -fx-font-weight: bold;");
        pageSubtitle = new Label("Manage your parking business");
        pageSubtitle.setStyle("-fx-text-fill: #374151; -fx-font-family: 'Arial'; -fx-font-size: 12px; -fx-font-weight: bold;");
        titleBox.getChildren().addAll(pageTitle, pageSubtitle);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        headerDate = new Label();
        headerDate.setStyle("-fx-text-fill: #111827; -fx-font-family: 'Arial'; -fx-font-size: 12px; -fx-font-weight: bold;");
        updateDate();

        Timeline clock = new Timeline(new KeyFrame(Duration.seconds(30), e -> updateDate()));
        clock.setCycleCount(Animation.INDEFINITE);
        clock.play();

        Button notification = secondaryButton("♢ Notifications (" + notifications.size() + ")",
                () -> navigateTo("EV & Equipment"));
        Button profile = primaryButton("My Profile", () -> navigateTo("Owner Profile"));

        Button logoutBtn = new Button("↪ Logout");
        String logoutBase = "-fx-background-color:#FEE2E2;-fx-text-fill:#B91C1C;-fx-font-size:12px;-fx-font-weight:bold;-fx-padding:11 16;-fx-background-radius:10;-fx-cursor:hand;";
        String logoutHover = "-fx-background-color:#EF4444;-fx-text-fill:white;-fx-font-size:12px;-fx-font-weight:bold;-fx-padding:11 16;-fx-background-radius:10;-fx-cursor:hand;";
        logoutBtn.setStyle(logoutBase);
        logoutBtn.setOnAction(e -> logout());
        logoutBtn.setOnMouseEntered(e -> {
            logoutBtn.setStyle(logoutHover);
            ScaleTransition st = new ScaleTransition(Duration.millis(140), logoutBtn);
            st.setToX(1.05); st.setToY(1.05); st.play();
        });
        logoutBtn.setOnMouseExited(e -> {
            logoutBtn.setStyle(logoutBase);
            ScaleTransition st = new ScaleTransition(Duration.millis(140), logoutBtn);
            st.setToX(1.0); st.setToY(1.0); st.play();
        });

        header.getChildren().addAll(titleBox, spacer, headerDate, notification, profile, logoutBtn);

        pageContent = new VBox(20);
        pageContent.setPadding(new Insets(25, 28, 35, 28));

        ScrollPane contentScroll = new ScrollPane(pageContent);
        contentScroll.setFitToWidth(true);
        contentScroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        contentScroll.setStyle("-fx-background-color: transparent; -fx-background: transparent;");
        VBox.setVgrow(contentScroll, Priority.ALWAYS);

        main.getChildren().addAll(header, contentScroll);
        root.setCenter(main);
    }

    private void updateDate() {
        if (headerDate != null) {
            headerDate.setText(LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd MMM yyyy  |  hh:mm a")));
        }
    }

    // =====================================================
    // NAVIGATION
    // =====================================================

    private void stopChartAnimations() {
        for (Animation anim : activeChartAnimations) {
            anim.stop();
        }
        activeChartAnimations.clear();
    }

    private void navigateTo(String page) {
        stopChartAnimations();

        currentPage = page;
        pageTitle.setText(page);
        pageSubtitle.setText("ParkPilot Owner Portal  /  " + page);
        updateMenuSelection();
        pageContent.getChildren().clear();

        switch (page) {
            case "Overview": showDashboard(); break;
            case "Parking Management": showParkingManagement(); break;
            case "Bookings & Operations": showBookings(); break;
            case "Availability & Sharing": showAvailability(); break;
            case "Pricing & Revenue": showPricingRevenue(); break;
            case "Payments & Invoices": showInvoices(); break;
            case "Staff & Maintenance": showStaffMaintenance(); break;
            case "EV & Equipment": showEVEquipment(); break;
            case "Customers & Reviews": showCustomers(); break;
            case "Analytics & Reports": showAnalytics(); break;
            case "Owner Profile": showProfile(); break;
            case "Settings": showSettings(); break;
            default: showDashboard(); break;
        }

        animatePage();
    }

    private void animatePage() {
        int delay = 0;
        for (Node child : pageContent.getChildren()) {
            child.setOpacity(0);
            child.setTranslateY(14);
            FadeTransition fade = new FadeTransition(Duration.millis(320), child);
            fade.setToValue(1);
            TranslateTransition slide = new TranslateTransition(Duration.millis(320), child);
            slide.setToY(0);
            slide.setInterpolator(Interpolator.EASE_OUT);
            ParallelTransition pt = new ParallelTransition(fade, slide);
            pt.setDelay(Duration.millis(delay));
            pt.play();
            delay = Math.min(delay + 55, 330);
        }
    }

    // =====================================================
    // COMMON UI (BOLD DARK TEXT + GLOSSY VIOLET PANELS)
    // =====================================================

    private Label heading(String value) {
        Label label = new Label(value);
        label.setStyle(
                "-fx-text-fill: #000000;" +
                "-fx-font-family: 'Arial';" +
                "-fx-font-size: 20px;" +
                "-fx-font-weight: bold;"
        );
        return label;
    }

    private Label muted(String value) {
        Label label = new Label(value);
        label.setStyle(
                "-fx-text-fill: #1F2937;" +
                "-fx-font-family: 'Arial';" +
                "-fx-font-size: 12px;" +
                "-fx-font-weight: bold;"
        );
        return label;
    }

    private VBox card(String title, String value, String description, String icon) {
        VBox box = new VBox(11);
        box.setPadding(new Insets(19));
        box.setMinHeight(140);

        HBox top = new HBox();
        top.setAlignment(Pos.CENTER_LEFT);

        Label name = new Label(title);
        name.setStyle(
                "-fx-text-fill: #111827;" +
                "-fx-font-family: 'Arial';" +
                "-fx-font-size: 13px;" +
                "-fx-font-weight: bold;"
        );

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label symbol = new Label(icon);
        symbol.setStyle(
                "-fx-text-fill: #2E1065;" +
                "-fx-font-family: 'Arial';" +
                "-fx-font-size: 22px;" +
                "-fx-font-weight: bold;"
        );

        top.getChildren().addAll(name, spacer, symbol);

        Label number = new Label(value);
        number.setStyle(
                "-fx-text-fill: #000000;" +
                "-fx-font-family: 'Arial';" +
                "-fx-font-size: 32px;" +
                "-fx-font-weight: bold;"
        );

        Label detail = new Label(description);
        detail.setStyle(
                "-fx-text-fill: #065F46;" +
                "-fx-font-family: 'Arial';" +
                "-fx-font-size: 12px;" +
                "-fx-font-weight: bold;"
        );

        box.getChildren().addAll(top, number, detail);
        addVioletHoverAnimation(box);
        return box;
    }

    private HBox statCards() {
        HBox row = new HBox(15);
        row.getChildren().addAll(
                card("Total Locations", String.valueOf(locations.size()), "Registered parking facilities", "⌂"),
                card("Total Bookings", String.valueOf(totalBookings), "All recorded reservations", "▣"),
                card("Total Revenue", "₹" + String.format("%.0f", totalRevenue), "Business revenue", "₹"),
                card("Total Slots", String.valueOf(getTotalSlots()), "Across all facilities", "▤")
        );
        for (Node node : row.getChildren()) {
            HBox.setHgrow(node, Priority.ALWAYS);
        }
        return row;
    }

    private int getTotalSlots() { return locations.stream().mapToInt(p -> p.totalSlots).sum(); }
    private int getOccupiedSlots() { return locations.stream().mapToInt(p -> p.occupiedSlots).sum(); }
    private int getAvailableSlots() { return locations.stream().mapToInt(p -> p.availableSlots).sum(); }

    private VBox panel(String title) {
        VBox box = new VBox(15);
        box.setPadding(new Insets(22));
        box.setStyle(
                "-fx-background-color: linear-gradient(to bottom right, #F3EAFF 0%, #DFCDFF 55%, #D3B9FF 100%);" +
                "-fx-background-radius: 18;" +
                "-fx-border-color: linear-gradient(to bottom right, #FFFFFF, #A855F7);" +
                "-fx-border-radius: 18;" +
                "-fx-border-width: 1.6;"
        );
        box.setEffect(new DropShadow(18, 0, 6, Color.rgb(91, 33, 182, 0.22)));
        box.getChildren().add(heading(title));
        return box;
    }

    private Button primaryButton(String title, Runnable action) {
        Button button = new Button(title);
        String base =
                "-fx-background-color: linear-gradient(to right, #6D28D9, #9333EA, #A855F7);" +
                "-fx-text-fill: #FFFFFF;" +
                "-fx-font-size: 12.5px;" +
                "-fx-font-weight: bold;" +
                "-fx-padding: 12 20;" +
                "-fx-background-radius: 12;" +
                "-fx-border-color: rgba(255,255,255,0.35);" +
                "-fx-border-radius: 12;" +
                "-fx-border-width: 1.0;" +
                "-fx-cursor: hand;";
        String hover =
                "-fx-background-color: linear-gradient(to right, #5B21B6, #7E22CE, #9333EA);" +
                "-fx-text-fill: #FFFFFF;" +
                "-fx-font-size: 12.5px;" +
                "-fx-font-weight: bold;" +
                "-fx-padding: 12 20;" +
                "-fx-background-radius: 12;" +
                "-fx-border-color: #FFFFFF;" +
                "-fx-border-radius: 12;" +
                "-fx-border-width: 1.2;" +
                "-fx-cursor: hand;";
        DropShadow glow = new DropShadow(12, 0, 4, Color.rgb(109, 40, 217, 0.38));

        button.setStyle(base);
        button.setEffect(glow);
        button.setOnAction(e -> action.run());

        button.setOnMouseEntered(e -> {
            button.setStyle(hover);
            glow.setRadius(20);
            glow.setColor(Color.rgb(124, 58, 237, 0.55));
            ScaleTransition st = new ScaleTransition(Duration.millis(140), button);
            st.setToX(1.04); st.setToY(1.04); st.play();
        });
        button.setOnMouseExited(e -> {
            button.setStyle(base);
            glow.setRadius(12);
            glow.setColor(Color.rgb(109, 40, 217, 0.38));
            ScaleTransition st = new ScaleTransition(Duration.millis(140), button);
            st.setToX(1.0); st.setToY(1.0); st.play();
        });
        button.setOnMousePressed(e -> {
            ScaleTransition st = new ScaleTransition(Duration.millis(80), button);
            st.setToX(0.95); st.setToY(0.95); st.play();
        });
        button.setOnMouseReleased(e -> {
            ScaleTransition st = new ScaleTransition(Duration.millis(110), button);
            st.setToX(1.04); st.setToY(1.04); st.play();
        });
        return button;
    }

    private Button secondaryButton(String title, Runnable action) {
        Button button = new Button(title);
        String base =
                "-fx-background-color:" + PURPLE_LIGHT + ";" +
                "-fx-text-fill:" + TEXT_DARK + ";" +
                "-fx-font-weight:bold;" +
                "-fx-padding:10 15;" +
                "-fx-background-radius:10;" +
                "-fx-border-color:#A855F7;" +
                "-fx-border-radius:10;" +
                "-fx-cursor:hand;";
        String hover =
                "-fx-background-color:#D8B4FE;" +
                "-fx-text-fill:#000000;" +
                "-fx-font-weight:bold;" +
                "-fx-padding:10 15;" +
                "-fx-background-radius:10;" +
                "-fx-border-color:#6D28D9;" +
                "-fx-border-radius:10;" +
                "-fx-cursor:hand;";
        button.setStyle(base);
        button.setOnAction(e -> action.run());
        button.setOnMouseEntered(e -> {
            button.setStyle(hover);
            ScaleTransition st = new ScaleTransition(Duration.millis(130), button);
            st.setToX(1.03); st.setToY(1.03); st.play();
        });
        button.setOnMouseExited(e -> {
            button.setStyle(base);
            ScaleTransition st = new ScaleTransition(Duration.millis(130), button);
            st.setToX(1.0); st.setToY(1.0); st.play();
        });
        return button;
    }

    private void styleActionBtn(Button btn, String color, String hoverColor) {
        String base =
                "-fx-background-color: " + color + ";" +
                "-fx-text-fill: #FFFFFF;" +
                "-fx-font-family: 'Arial';" +
                "-fx-font-size: 10.5px;" +
                "-fx-font-weight: bold;" +
                "-fx-padding: 5 9 5 9;" +
                "-fx-background-radius: 6;" +
                "-fx-cursor: hand;";
        String hover =
                "-fx-background-color: " + hoverColor + ";" +
                "-fx-text-fill: #FFFFFF;" +
                "-fx-font-family: 'Arial';" +
                "-fx-font-size: 10.5px;" +
                "-fx-font-weight: bold;" +
                "-fx-padding: 5 9 5 9;" +
                "-fx-background-radius: 6;" +
                "-fx-cursor: hand;" +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.28), 7, 0, 0, 2);";
        btn.setStyle(base);
        btn.setOnMouseEntered(e -> {
            btn.setStyle(hover);
            ScaleTransition st = new ScaleTransition(Duration.millis(110), btn);
            st.setToX(1.06); st.setToY(1.06); st.play();
        });
        btn.setOnMouseExited(e -> {
            btn.setStyle(base);
            ScaleTransition st = new ScaleTransition(Duration.millis(110), btn);
            st.setToX(1.0); st.setToY(1.0); st.play();
        });
        btn.setOnMousePressed(e -> {
            ScaleTransition st = new ScaleTransition(Duration.millis(70), btn);
            st.setToX(0.94); st.setToY(0.94); st.play();
        });
        btn.setOnMouseReleased(e -> {
            ScaleTransition st = new ScaleTransition(Duration.millis(90), btn);
            st.setToX(1.06); st.setToY(1.06); st.play();
        });
    }

    private TextField textField(String prompt) {
        TextField field = new TextField();
        field.setPromptText(prompt);
        field.setPrefHeight(40);
        String normal = "-fx-background-color:#FFFFFF;-fx-text-fill:#000000;-fx-prompt-text-fill:#4B5563;-fx-background-radius:10;-fx-border-color:#A855F7;-fx-border-radius:10;-fx-border-width:1.2;-fx-padding:9;";
        String focused = "-fx-background-color:#FAF5FF;-fx-text-fill:#000000;-fx-prompt-text-fill:#4B5563;-fx-background-radius:10;-fx-border-color:#6D28D9;-fx-border-radius:10;-fx-border-width:2.0;-fx-padding:9;";
        field.setStyle(normal);
        field.focusedProperty().addListener((obs, oldVal, isFocused) -> {
            field.setStyle(isFocused ? focused : normal);
            ScaleTransition st = new ScaleTransition(Duration.millis(140), field);
            st.setToX(isFocused ? 1.01 : 1.0); st.setToY(isFocused ? 1.01 : 1.0); st.play();
        });
        return field;
    }

    private ComboBox<String> combo(String... values) {
        ComboBox<String> box = new ComboBox<>();
        box.getItems().addAll(values);
        box.setMaxWidth(Double.MAX_VALUE);
        box.setPrefHeight(40);
        box.getSelectionModel().selectFirst();
        box.setStyle("-fx-background-color:#FFFFFF;-fx-background-radius:10;-fx-border-color:#A855F7;-fx-border-radius:10;-fx-border-width:1.2;-fx-padding:2 6;");
        box.setOnMouseEntered(e -> box.setCursor(Cursor.HAND));
        return box;
    }

    private HBox formRow(String title, Node control) {
        HBox row = new HBox(15);
        row.setAlignment(Pos.CENTER_LEFT);
        Label label = new Label(title);
        label.setPrefWidth(165);
        label.setStyle("-fx-text-fill: #000000; -fx-font-family: 'Arial'; -fx-font-size: 13px; -fx-font-weight: bold;");
        HBox.setHgrow(control, Priority.ALWAYS);
        row.getChildren().addAll(label, control);
        return row;
    }

    private void showToast(String message, boolean isError) {
        toastLabel.setText(message);
        toastLabel.setStyle(isError
                ? "-fx-background-color:#FEE2E2;-fx-text-fill:#B91C1C;-fx-padding:12 18;-fx-background-radius:20;-fx-font-weight:bold;-fx-font-size:12px;"
                : "-fx-background-color:#2E1065;-fx-text-fill:#FFFFFF;-fx-padding:12 18;-fx-background-radius:20;-fx-font-weight:bold;-fx-font-size:12px;"
        );
        toastLabel.setEffect(new DropShadow(14, Color.rgb(76, 29, 149, 0.35)));
        toastLabel.setVisible(true);

        FadeTransition in = new FadeTransition(Duration.millis(200), toastLabel);
        in.setFromValue(0); in.setToValue(1);
        PauseTransition hold = new PauseTransition(Duration.seconds(2.6));
        FadeTransition out = new FadeTransition(Duration.millis(350), toastLabel);
        out.setFromValue(1); out.setToValue(0);
        out.setOnFinished(e -> toastLabel.setVisible(false));
        new SequentialTransition(in, hold, out).play();
    }

    private void shakeNode(Node node) {
        TranslateTransition tt = new TranslateTransition(Duration.millis(55), node);
        tt.setFromX(0); tt.setByX(8); tt.setCycleCount(6); tt.setAutoReverse(true);
        tt.play();
    }

    private void info(String message) { showToast("✓  " + message, false); }
    private void warning(String message) { showToast("⚠  " + message, true); }

    private boolean confirm(String message) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirm Action");
        alert.setHeaderText(message);
        return alert.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK;
    }

    // =====================================================
    // TABLE HELPER (RELIABLE DARK BOLD COLUMN HEADERS)
    // =====================================================

    private <T> TableView<T> createTable(ObservableList<T> data) {
        TableView<T> table = new TableView<>(data);
        table.setPrefHeight(380);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);
        table.setStyle(
                "-fx-background-color:#F5EEFF;" +
                "-fx-control-inner-background:#F5EEFF;" +
                "-fx-control-inner-background-alt:#E9D5FF;" +
                "-fx-background-radius:14;" +
                "-fx-border-color:#A855F7;" +
                "-fx-border-radius:14;" +
                "-fx-border-width:1.4;"
        );

        Runnable styleHeaders = () -> {
            table.lookupAll(".column-header-background").forEach(bg ->
                    bg.setStyle("-fx-background-color: #C4B5FD;")
            );
            table.lookupAll(".column-header").forEach(header ->
                    header.setStyle(
                            "-fx-background-color: linear-gradient(to bottom, #DDD6FE, #C4B5FD);" +
                            "-fx-border-color: transparent #A78BFA #7C3AED transparent;" +
                            "-fx-border-width: 0 1 2 0;" +
                            "-fx-padding: 10 8 10 8;"
                    )
            );
            table.lookupAll(".column-header .label").forEach(lbl ->
                    lbl.setStyle(
                            "-fx-text-fill: #111827;" +
                            "-fx-font-family: 'Arial';" +
                            "-fx-font-size: 13px;" +
                            "-fx-font-weight: bold;"
                    )
            );
            table.lookupAll(".filler").forEach(filler ->
                    filler.setStyle("-fx-background-color: linear-gradient(to bottom, #DDD6FE, #C4B5FD);")
            );
        };

        table.skinProperty().addListener((obs, oldSkin, newSkin) -> {
            if (newSkin != null) {
                PauseTransition pt = new PauseTransition(Duration.millis(40));
                pt.setOnFinished(e -> styleHeaders.run());
                pt.play();
            }
        });
        PauseTransition fallback = new PauseTransition(Duration.millis(120));
        fallback.setOnFinished(e -> styleHeaders.run());
        fallback.play();

        return table;
    }

    private <T> TableColumn<T, String> column(String title, java.util.function.Function<T, String> getter) {
        TableColumn<T, String> col = new TableColumn<>(title);
        col.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(getter.apply(data.getValue())));
        return col;
    }

    // =====================================================
    // 1. OVERVIEW (DEFAULT ORANGE REVENUE BARS)
    // =====================================================

    private void showDashboard() {
        HBox welcome = new HBox(20);
        welcome.setAlignment(Pos.CENTER_LEFT);
        welcome.setPadding(new Insets(26));
        welcome.setStyle(
                "-fx-background-color: linear-gradient(to right, #A78BFA, #C4B5FD);" +
                "-fx-background-radius: 18;" +
                "-fx-border-color: linear-gradient(to bottom right, #FFFFFF, #7C3AED);" +
                "-fx-border-radius: 18;" +
                "-fx-border-width: 1.6;"
        );
        welcome.setEffect(new DropShadow(18, 0, 6, Color.rgb(109, 40, 217, 0.30)));

        VBox welcomeText = new VBox(8);
        Label title = new Label("Welcome back, " + ownerName + "!");
        title.setStyle("-fx-text-fill: #000000; -fx-font-family: 'Arial'; -fx-font-size: 24px; -fx-font-weight: bold;");

        Label subtitle = new Label("Manage your parking business from one place.");
        subtitle.setStyle("-fx-text-fill: #1F2937; -fx-font-family: 'Arial'; -fx-font-size: 13.5px; -fx-font-weight: bold;");
        welcomeText.getChildren().addAll(title, subtitle);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button add = primaryButton("+ Add Parking", () -> navigateTo("Parking Management"));

        welcome.getChildren().addAll(welcomeText, spacer, add);
        pageContent.getChildren().addAll(welcome, statCards());

        HBox operational = new HBox(15);
        operational.getChildren().addAll(
                card("Occupied Slots", String.valueOf(getOccupiedSlots()), "Currently in use", "◉"),
                card("Available Slots", String.valueOf(getAvailableSlots()), "Ready for booking", "✓"),
                card("Today's Entries", String.valueOf(totalEntries), "Vehicle entries", "↘"),
                card("Today's Exits", String.valueOf(totalExits), "Vehicle exits", "↗")
        );
        for (Node node : operational.getChildren()) {
            HBox.setHgrow(node, Priority.ALWAYS);
        }
        pageContent.getChildren().add(operational);

        CategoryAxis x = new CategoryAxis();
        NumberAxis y = new NumberAxis(0, 55000, 10000);
        y.setAutoRanging(false);
        x.setCategories(FXCollections.observableArrayList("Jan", "Feb", "Mar", "Apr", "May", "Jun"));

        BarChart<String, Number> chart = new BarChart<>(x, y);
        chart.setTitle("Monthly Revenue");
        chart.setLegendVisible(false);
        chart.setAnimated(false);
        chart.setCategoryGap(28);
        chart.setBarGap(6);
        chart.setMinHeight(320);
        chart.setPrefHeight(340);

        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.getData().add(new XYChart.Data<>("Jan", 25000));
        series.getData().add(new XYChart.Data<>("Feb", 32000));
        series.getData().add(new XYChart.Data<>("Mar", 28000));
        series.getData().add(new XYChart.Data<>("Apr", 41000));
        series.getData().add(new XYChart.Data<>("May", 38000));
        series.getData().add(new XYChart.Data<>("Jun", totalRevenue));
        chart.getData().add(series);

        x.setStyle("-fx-tick-label-fill: #111827; -fx-font-weight: bold;");
        y.setStyle("-fx-tick-label-fill: #111827; -fx-font-weight: bold;");

        Platform.runLater(() -> {
            Node chartTitle = chart.lookup(".chart-title");
            if (chartTitle != null) {
                chartTitle.setStyle("-fx-text-fill: #000000; -fx-font-weight: bold; -fx-font-size: 16px;");
            }
        });

        VBox chartPanel = panel("Business Revenue Overview");
        addVioletHoverAnimation(chartPanel);
        chartPanel.getChildren().add(chart);
        pageContent.getChildren().add(chartPanel);

        addSection("Recent Bookings", bookingTable(bookings));
        addSection("Parking Locations", parkingCards());
    }

    private void addSection(String title, Node content) {
        pageContent.getChildren().addAll(heading(title), content);
    }

    // =====================================================
    // 2. PARKING MANAGEMENT
    // =====================================================

    private void showParkingManagement() {
        pageContent.getChildren().add(toolbar("Parking Facility Management",
                primaryButton("+ Register Facility", this::registerFacility)));
        pageContent.getChildren().add(parkingCards());
        pageContent.getChildren().add(secondaryButton("Open Selected Location on Google Maps", this::openMap));
    }

    private HBox toolbar(String title, Button... buttons) {
        HBox bar = new HBox(10);
        bar.setAlignment(Pos.CENTER_LEFT);
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        bar.getChildren().addAll(heading(title), spacer);
        bar.getChildren().addAll(buttons);
        return bar;
    }

    private VBox parkingCards() {
        VBox list = new VBox(13);
        for (ParkingLocation p : locations) {
            VBox box = panel(p.name);
            addVioletHoverAnimation(box);

            Label identifier = muted("Facility ID: " + p.id);
            Label address = muted("⌖ " + p.address);
            Label slotInfo = new Label("Total: " + p.totalSlots + "     Occupied: " + p.occupiedSlots + "     Available: " + p.availableSlots);
            slotInfo.setStyle("-fx-text-fill: #000000; -fx-font-family: 'Arial'; -fx-font-size: 13px; -fx-font-weight: bold;");

            ProgressBar progress = new ProgressBar(p.totalSlots == 0 ? 0 : (double) p.occupiedSlots / p.totalSlots);
            progress.setMaxWidth(Double.MAX_VALUE);
            progress.setPrefHeight(12);

            Label price = new Label("₹" + p.price + " / hour");
            price.setStyle("-fx-text-fill: #2E1065; -fx-font-family: 'Arial'; -fx-font-size: 14px; -fx-font-weight: bold;");
            Label status = new Label(p.verification);
            status.setStyle("-fx-text-fill: #065F46; -fx-font-family: 'Arial'; -fx-font-size: 12px; -fx-font-weight: bold;");

            HBox buttons = new HBox(10,
                    secondaryButton("Edit Facility", () -> editLocation(p)),
                    secondaryButton("Manage Slots", () -> showSlots(p)),
                    secondaryButton("Delete", () -> deleteLocation(p))
            );
            box.getChildren().addAll(identifier, address, slotInfo, progress, price, status, buttons);
            list.getChildren().add(box);
        }
        return list;
    }

    private void registerFacility() {
        TextField name = textField("Facility name");
        TextField address = textField("Full address");
        TextField slots = textField("Total parking slots");
        TextField price = textField("Hourly price");
        TextField phone = textField("Contact number");
        ComboBox<String> type = combo("Mall Parking", "Public Parking", "Private Parking", "Airport Parking", "Commercial Parking");

        VBox form = panel("Register New Parking Facility");
        form.getChildren().addAll(
                formRow("Facility Name", name), formRow("Facility Type", type),
                formRow("Address", address), formRow("Total Slots", slots),
                formRow("Price per Hour", price), formRow("Contact Number", phone),
                primaryButton("Save Facility", () -> {
                    try {
                        if (name.getText().isBlank() || address.getText().isBlank()) {
                            shakeNode(name); warning("Please enter facility name and address."); return;
                        }
                        int total = Integer.parseInt(slots.getText());
                        double rate = Double.parseDouble(price.getText());
                        if (total <= 0 || rate < 0) { warning("Enter valid slot count and price."); return; }
                        locations.add(new ParkingLocation("PARK" + (locations.size() + 101), name.getText(), address.getText(), total, 0, rate, "Pending"));
                        info("Parking facility registered successfully.");
                        navigateTo("Parking Management");
                    } catch (NumberFormatException ex) { shakeNode(slots); warning("Enter valid numeric values."); }
                })
        );
        pageContent.getChildren().add(form);
    }

    private void editLocation(ParkingLocation p) {
        TextField name = textField(p.name);
        TextField address = textField(p.address);
        TextField slots = textField(String.valueOf(p.totalSlots));
        TextField price = textField(String.valueOf(p.price));

        VBox form = panel("Edit Parking Facility");
        form.getChildren().addAll(
                formRow("Facility Name", name), formRow("Address", address),
                formRow("Total Slots", slots), formRow("Hourly Price", price),
                primaryButton("Save Changes", () -> {
                    try {
                        int total = Integer.parseInt(slots.getText());
                        double rate = Double.parseDouble(price.getText());
                        if (name.getText().isBlank() || total < p.occupiedSlots || total <= 0 || rate < 0) {
                            warning("Invalid facility information."); return;
                        }
                        p.name = name.getText(); p.address = address.getText();
                        p.totalSlots = total; p.availableSlots = total - p.occupiedSlots; p.price = rate;
                        info("Facility updated."); navigateTo("Parking Management");
                    } catch (NumberFormatException ex) { warning("Enter valid numeric values."); }
                })
        );
        pageContent.getChildren().add(form);
    }

    private void deleteLocation(ParkingLocation p) {
        if (confirm("Delete " + p.name + "?")) {
            locations.remove(p); info("Facility deleted."); navigateTo("Parking Management");
        }
    }

    private void openMap() {
        if (locations.isEmpty()) { warning("No parking facilities available."); return; }
        ParkingLocation p = locations.get(0);
        getHostServices().showDocument("https://www.google.com/maps/search/?api=1&query=" +
                java.net.URLEncoder.encode(p.address, java.nio.charset.StandardCharsets.UTF_8));
    }

    private void showSlots(ParkingLocation p) {
        pageContent.getChildren().clear();
        pageContent.getChildren().add(heading("Slot Management - " + p.name));

        GridPane grid = new GridPane();
        grid.setHgap(12); grid.setVgap(12);
        int count = Math.min(p.totalSlots, 60);

        for (int i = 0; i < count; i++) {
            final int index = i;
            boolean occupied = i < p.occupiedSlots;
            Button slot = new Button("S" + (i + 1));
            slot.setPrefSize(75, 48);
            slot.setStyle("-fx-background-color:" + (occupied ? "#F8D7E0" : "#D5F4E6") +
                    ";-fx-text-fill:" + (occupied ? RED : GREEN) + ";-fx-font-weight:bold;-fx-background-radius:9;-fx-cursor:hand;");
            slot.setOnAction(e -> {
                if (confirm("Change status of slot S" + (index + 1) + "?")) {
                    if (occupied && p.occupiedSlots > 0) { p.occupiedSlots--; p.availableSlots++; }
                    else if (!occupied && p.availableSlots > 0) { p.occupiedSlots++; p.availableSlots--; }
                    showSlots(p);
                }
            });
            grid.add(slot, i % 8, i / 8);
        }

        pageContent.getChildren().addAll(muted("Green: Available     Pink: Occupied"), grid,
                primaryButton("Back to Parking Management", () -> navigateTo("Parking Management")));
    }

    // =====================================================
    // 3. BOOKINGS & OPERATIONS (DARK HEADERS + STATUS BADGES)
    // =====================================================

    private void showBookings() {
        pageContent.getChildren().add(toolbar("Booking Management", primaryButton("+ Manual Booking", this::addManualBooking)));
        TextField search = textField("Search booking, customer or vehicle");
        ComboBox<String> status = combo("All", "Pending", "Confirmed", "Checked In", "Completed", "Cancelled");
        TableView<Booking> table = bookingTable(bookings);

        Button searchButton = primaryButton("Search", () -> {
            ObservableList<Booking> filtered = FXCollections.observableArrayList();
            String query = search.getText().toLowerCase();
            for (Booking b : bookings) {
                boolean textMatch = b.customer.toLowerCase().contains(query) || b.id.toLowerCase().contains(query) || b.vehicleNumber.toLowerCase().contains(query);
                boolean statusMatch = status.getValue().equals("All") || b.status.equals(status.getValue());
                if (textMatch && statusMatch) filtered.add(b);
            }
            table.setItems(filtered);
        });

        pageContent.getChildren().addAll(new HBox(10, search, status, searchButton), table,
                heading("Waiting Queue"), queueTable(),
                primaryButton("Allocate Next Waiting Customer", this::allocateQueue));
    }

    private TableView<Booking> bookingTable(ObservableList<Booking> data) {
        TableView<Booking> table = createTable(data);
        table.getColumns().add(column("Booking ID", b -> b.id));
        table.getColumns().add(column("Customer", b -> b.customer));
        table.getColumns().add(column("Vehicle Number", b -> b.vehicleNumber));
        table.getColumns().add(column("Location", b -> b.location));
        table.getColumns().add(column("Vehicle", b -> b.vehicle));
        table.getColumns().add(column("Time", b -> b.time));
        table.getColumns().add(column("Amount", b -> "₹" + b.amount));

        TableColumn<Booking, String> statusCol = column("Status", b -> b.status);
        statusCol.setCellFactory(col -> new TableCell<>() {
            @Override
            protected void updateItem(String status, boolean empty) {
                super.updateItem(status, empty);
                if (empty || status == null) {
                    setGraphic(null);
                    setText(null);
                } else {
                    Label badge = new Label(status);
                    String bg = switch (status) {
                        case "Completed", "Confirmed" -> "#D1FAE5";
                        case "Checked In" -> "#EDE9FE";
                        case "Pending" -> "#FEF3C7";
                        case "Cancelled" -> "#FEE2E2";
                        default -> "#E5E7EB";
                    };
                    String fg = switch (status) {
                        case "Completed", "Confirmed" -> "#065F46";
                        case "Checked In" -> "#5B21B6";
                        case "Pending" -> "#92400E";
                        case "Cancelled" -> "#991B1B";
                        default -> "#111827";
                    };
                    badge.setStyle(
                            "-fx-background-color: " + bg + ";" +
                            "-fx-text-fill: " + fg + ";" +
                            "-fx-font-family: 'Arial';" +
                            "-fx-font-size: 11px;" +
                            "-fx-font-weight: bold;" +
                            "-fx-padding: 4 10 4 10;" +
                            "-fx-background-radius: 12;"
                    );
                    setGraphic(badge);
                    setText(null);
                    setAlignment(Pos.CENTER_LEFT);
                }
            }
        });
        table.getColumns().add(statusCol);

        TableColumn<Booking, Void> action = new TableColumn<>("Actions");
        action.setCellFactory(param -> new TableCell<>() {
            private final Button confirmButton = new Button("Confirm");
            private final Button entryButton = new Button("Entry");
            private final Button exitButton = new Button("Exit");
            private final Button cancelButton = new Button("Cancel");
            {
                confirmButton.setOnAction(e -> {
                    Booking b = getTableView().getItems().get(getIndex());
                    b.status = "Confirmed"; getTableView().refresh(); info("Booking confirmed.");
                });
                entryButton.setOnAction(e -> {
                    Booking b = getTableView().getItems().get(getIndex());
                    if (!b.status.equals("Confirmed")) { warning("Only confirmed bookings can check in."); return; }
                    ParkingLocation p = findLocation(b.location);
                    if (p == null || p.availableSlots <= 0) { warning("No available slots."); return; }
                    p.occupiedSlots++; p.availableSlots--; b.status = "Checked In"; totalEntries++;
                    getTableView().refresh(); info("Vehicle entry recorded.");
                });
                exitButton.setOnAction(e -> {
                    Booking b = getTableView().getItems().get(getIndex());
                    if (!b.status.equals("Checked In")) { warning("Vehicle must be checked in first."); return; }
                    ParkingLocation p = findLocation(b.location);
                    if (p != null && p.occupiedSlots > 0) { p.occupiedSlots--; p.availableSlots++; }
                    b.status = "Completed"; totalExits++; totalRevenue += b.amount;
                    getTableView().refresh(); info("Vehicle exit recorded.");
                });
                cancelButton.setOnAction(e -> {
                    Booking b = getTableView().getItems().get(getIndex());
                    if (confirm("Cancel booking " + b.id + "?")) { b.status = "Cancelled"; getTableView().refresh(); }
                });

                styleActionBtn(confirmButton, "#059669", "#047857"); // Bold Green
                styleActionBtn(entryButton,   "#7C3AED", "#5B21B6"); // Bold Violet
                styleActionBtn(exitButton,    "#D97706", "#B45309"); // Bold Amber
                styleActionBtn(cancelButton,  "#DC2626", "#991B1B"); // Bold Red
            }
            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : new HBox(5, confirmButton, entryButton, exitButton, cancelButton));
            }
        });
        table.getColumns().add(action);
        return table;
    }

    private TableView<QueueEntry> queueTable() {
        TableView<QueueEntry> table = createTable(waitingQueue);
        table.getColumns().add(column("Queue ID", q -> q.id));
        table.getColumns().add(column("Customer", q -> q.customer));
        table.getColumns().add(column("Vehicle", q -> q.vehicle));
        table.getColumns().add(column("Type", q -> q.type));

        TableColumn<QueueEntry, String> qStatusCol = column("Status", q -> q.status);
        qStatusCol.setCellFactory(col -> new TableCell<>() {
            @Override
            protected void updateItem(String status, boolean empty) {
                super.updateItem(status, empty);
                if (empty || status == null) {
                    setGraphic(null);
                    setText(null);
                } else {
                    Label badge = new Label(status);
                    boolean allocated = status.equalsIgnoreCase("Allocated");
                    badge.setStyle(
                            "-fx-background-color: " + (allocated ? "#D1FAE5" : "#EDE9FE") + ";" +
                            "-fx-text-fill: " + (allocated ? "#065F46" : "#5B21B6") + ";" +
                            "-fx-font-family: 'Arial';" +
                            "-fx-font-size: 11px;" +
                            "-fx-font-weight: bold;" +
                            "-fx-padding: 4 10 4 10;" +
                            "-fx-background-radius: 12;"
                    );
                    setGraphic(badge);
                    setText(null);
                    setAlignment(Pos.CENTER_LEFT);
                }
            }
        });
        table.getColumns().add(qStatusCol);

        return table;
    }

    private void allocateQueue() {
        if (waitingQueue.isEmpty()) { info("Waiting queue is empty."); return; }
        QueueEntry q = waitingQueue.get(0);
        ParkingLocation available = locations.stream().filter(p -> p.availableSlots > 0).findFirst().orElse(null);
        if (available == null) { warning("No available parking slots."); return; }
        q.status = "Allocated"; available.occupiedSlots++; available.availableSlots--;
        info(q.customer + " allocated at " + available.name);
        navigateTo("Bookings & Operations");
    }

    private void addManualBooking() {
        TextField customer = textField("Customer name");
        TextField vehicle = textField("Vehicle registration number");
        TextField amount = textField("Booking amount");
        ComboBox<String> location = combo(locations.stream().map(p -> p.name).toArray(String[]::new));
        ComboBox<String> vehicleType = combo("Car", "Bike", "SUV", "Electric Vehicle");

        VBox form = panel("Create Manual Booking");
        form.getChildren().addAll(
                formRow("Customer", customer), formRow("Vehicle Number", vehicle),
                formRow("Parking Facility", location), formRow("Vehicle Type", vehicleType), formRow("Amount", amount),
                primaryButton("Create Booking", () -> {
                    try {
                        if (customer.getText().isBlank() || vehicle.getText().isBlank()) {
                            shakeNode(customer); warning("Enter customer and vehicle details."); return;
                        }
                        double price = Double.parseDouble(amount.getText());
                        if (price < 0 || findLocation(location.getValue()) == null) { warning("Enter valid booking information."); return; }
                        bookings.add(new Booking("BK" + (1000 + bookings.size() + 1), customer.getText(), vehicle.getText(),
                                location.getValue(), vehicleType.getValue(), price, "Confirmed",
                                LocalDateTime.now().format(DateTimeFormatter.ofPattern("hh:mm a"))));
                        totalBookings++; info("Booking created successfully."); navigateTo("Bookings & Operations");
                    } catch (NumberFormatException ex) { shakeNode(amount); warning("Enter a valid amount."); }
                })
        );
        pageContent.getChildren().add(form);
    }

    // =====================================================
    // 4. AVAILABILITY & SHARING
    // =====================================================

    private void showAvailability() {
        HBox stats = new HBox(15,
                card("Total Slots", String.valueOf(getTotalSlots()), "All facilities", "▤"),
                card("Occupied", String.valueOf(getOccupiedSlots()), "Currently in use", "◉"),
                card("Available", String.valueOf(getAvailableSlots()), "Ready for booking", "✓")
        );
        for (Node n : stats.getChildren()) HBox.setHgrow(n, Priority.ALWAYS);

        pageContent.getChildren().addAll(heading("Live Parking Availability"), stats,
                primaryButton("Refresh Availability", () -> navigateTo("Availability & Sharing")), parkingCards());

        TextField slotId = textField("Parking slot ID");
        TextField duration = textField("Sharing duration in hours");
        TextField rate = textField("Sharing price");
        VBox sharing = panel("Temporary Parking Space Sharing");
        sharing.getChildren().addAll(formRow("Slot ID", slotId), formRow("Duration", duration), formRow("Price", rate),
                primaryButton("Publish Sharing Offer", () -> {
                    if (slotId.getText().isBlank() || duration.getText().isBlank() || rate.getText().isBlank()) {
                        shakeNode(slotId); warning("Fill all sharing details."); return;
                    }
                    info("Temporary parking sharing offer created.");
                }));
        pageContent.getChildren().add(sharing);
    }

    // =====================================================
    // 5. PRICING & REVENUE (DEFAULT ORANGE REVENUE BARS)
    // =====================================================

    private void showPricingRevenue() {
        pageContent.getChildren().addAll(statCards(),
                card("Marketplace Commission", marketplaceCommission + "%", "Current commission rate", "₹"));

        ComboBox<String> location = combo(locations.stream().map(p -> p.name).toArray(String[]::new));
        TextField normal = textField("Normal hourly price");
        TextField peak = textField("Peak hourly price");

        Runnable loadCurrentPrice = () -> {
            ParkingLocation p = findLocation(location.getValue());
            if (p != null) {
                normal.setText(String.format("%.0f", p.price));
                peak.setText(String.format("%.0f", p.price * 1.4));
            }
        };
        loadCurrentPrice.run();
        location.setOnAction(e -> loadCurrentPrice.run());

        VBox pricing = panel("Parking Pricing Configuration");
        addVioletHoverAnimation(pricing);
        pricing.getChildren().addAll(
                formRow("Facility", location),
                formRow("Normal Price", normal),
                formRow("Peak Price", peak),
                primaryButton("Save Pricing", () -> {
                    try {
                        ParkingLocation p = findLocation(location.getValue());
                        if (p == null) { warning("Select a valid facility."); return; }
                        double value = Double.parseDouble(normal.getText());
                        double peakValue = Double.parseDouble(peak.getText());
                        if (value < 0 || peakValue < 0) { shakeNode(normal); warning("Price cannot be negative."); return; }
                        p.price = value;
                        info("Pricing updated for " + p.name + " (₹" + String.format("%.0f", value) + "/hr)");
                    } catch (NumberFormatException ex) { shakeNode(normal); warning("Enter valid prices."); }
                })
        );

        TextField commission = textField(String.valueOf(marketplaceCommission));
        VBox commissionPanel = panel("Marketplace Commission");
        commissionPanel.getChildren().addAll(formRow("Commission (%)", commission),
                primaryButton("Update Commission", () -> {
                    try {
                        int value = Integer.parseInt(commission.getText());
                        if (value < 0 || value > 100) { shakeNode(commission); warning("Commission must be between 0 and 100."); return; }
                        marketplaceCommission = value;
                        info("Marketplace commission updated to " + value + "%");
                        navigateTo("Pricing & Revenue");
                    } catch (NumberFormatException ex) { shakeNode(commission); warning("Enter a valid percentage."); }
                }));

        pageContent.getChildren().addAll(pricing, commissionPanel);

        CategoryAxis x = new CategoryAxis();
        NumberAxis y = new NumberAxis(0, 55000, 10000);
        y.setAutoRanging(false);
        x.setCategories(FXCollections.observableArrayList("Jan", "Feb", "Mar", "Apr", "May", "Jun"));

        BarChart<String, Number> chart = new BarChart<>(x, y);
        chart.setTitle("Revenue Overview");
        chart.setLegendVisible(false);
        chart.setAnimated(false);
        chart.setCategoryGap(28);
        chart.setBarGap(6);
        chart.setMinHeight(320);
        chart.setPrefHeight(350);

        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.getData().addAll(
                new XYChart.Data<>("Jan", 25000), new XYChart.Data<>("Feb", 32000),
                new XYChart.Data<>("Mar", 41000), new XYChart.Data<>("Apr", 36000),
                new XYChart.Data<>("May", 49000), new XYChart.Data<>("Jun", totalRevenue)
        );
        chart.getData().add(series);

        x.setStyle("-fx-tick-label-fill: #111827; -fx-font-weight: bold;");
        y.setStyle("-fx-tick-label-fill: #111827; -fx-font-weight: bold;");

        Platform.runLater(() -> {
            Node chartTitle = chart.lookup(".chart-title");
            if (chartTitle != null) {
                chartTitle.setStyle("-fx-text-fill: #000000; -fx-font-weight: bold; -fx-font-size: 16px;");
            }
        });

        VBox chartPanel = panel("Monthly Revenue Analysis");
        addVioletHoverAnimation(chartPanel);
        chartPanel.getChildren().add(chart);
        pageContent.getChildren().add(chartPanel);

        TextField discount = textField("Discount percentage");
        VBox discountPanel = panel("Demand-Based Discounts");
        discountPanel.getChildren().addAll(formRow("Discount (%)", discount),
                primaryButton("Create Discount", () -> {
                    try {
                        double value = Double.parseDouble(discount.getText());
                        if (value <= 0 || value > 100) { shakeNode(discount); warning("Discount must be between 1 and 100."); return; }
                        info(value + "% discount created for this session.");
                    } catch (NumberFormatException ex) { shakeNode(discount); warning("Enter valid discount."); }
                }));
        pageContent.getChildren().add(discountPanel);
    }

    // =====================================================
    // 6. PAYMENTS & INVOICES
    // =====================================================

    private void showInvoices() {
        TableView<Invoice> table = createTable(invoices);
        table.getColumns().add(column("Invoice ID", i -> i.id));
        table.getColumns().add(column("Customer", i -> i.customer));
        table.getColumns().add(column("Amount", i -> "₹" + i.amount));
        table.getColumns().add(column("Payment Status", i -> i.status));

        pageContent.getChildren().addAll(heading("Payments & Invoice Management"),
                card("Total Invoices", String.valueOf(invoices.size()), "Generated invoices", "▧"), table,
                primaryButton("Generate Invoice", () -> {
                    invoices.add(new Invoice("INV" + (invoices.size() + 101), "New Customer", 250, "Pending"));
                    navigateTo("Payments & Invoices"); info("Invoice generated.");
                }));
    }

    // =====================================================
    // 7. STAFF & MAINTENANCE
    // =====================================================

    private void showStaffMaintenance() {
        pageContent.getChildren().add(toolbar("Parking Staff Management", primaryButton("+ Add Staff", this::addStaff)));
        TableView<Staff> staffTable = createTable(staffMembers);
        staffTable.getColumns().add(column("Staff ID", s -> s.id));
        staffTable.getColumns().add(column("Name", s -> s.name));
        staffTable.getColumns().add(column("Designation", s -> s.role));
        staffTable.getColumns().add(column("Phone", s -> s.phone));
        staffTable.getColumns().add(column("Status", s -> s.status));
        pageContent.getChildren().add(staffTable);

        pageContent.getChildren().add(toolbar("Maintenance Management", primaryButton("+ New Maintenance Task", this::addMaintenance)));
        TableView<Maintenance> maintenanceTable = createTable(maintenanceList);
        maintenanceTable.getColumns().add(column("Task ID", m -> m.id));
        maintenanceTable.getColumns().add(column("Facility", m -> m.location));
        maintenanceTable.getColumns().add(column("Equipment", m -> m.equipment));
        maintenanceTable.getColumns().add(column("Priority", m -> m.priority));
        maintenanceTable.getColumns().add(column("Status", m -> m.status));
        pageContent.getChildren().add(maintenanceTable);
    }

    private void addStaff() {
        TextField name = textField("Staff name");
        TextField phone = textField("Phone number");
        ComboBox<String> role = combo("Parking Supervisor", "Gate Operator", "Security Staff", "Billing Executive");
        VBox form = panel("Add New Staff Member");
        form.getChildren().addAll(formRow("Name", name), formRow("Phone", phone), formRow("Designation", role),
                primaryButton("Save Staff", () -> {
                    if (name.getText().isBlank() || phone.getText().isBlank()) { shakeNode(name); warning("Enter staff details."); return; }
                    staffMembers.add(new Staff("ST" + (staffMembers.size() + 101), name.getText(), role.getValue(), phone.getText(), "Active"));
                    info("Staff member added."); navigateTo("Staff & Maintenance");
                }));
        pageContent.getChildren().add(form);
    }

    private void addMaintenance() {
        TextField equipment = textField("Equipment name");
        ComboBox<String> location = combo(locations.stream().map(p -> p.name).toArray(String[]::new));
        ComboBox<String> priority = combo("High", "Medium", "Low");
        VBox form = panel("Create Maintenance Task");
        form.getChildren().addAll(formRow("Equipment", equipment), formRow("Facility", location), formRow("Priority", priority),
                primaryButton("Create Task", () -> {
                    if (equipment.getText().isBlank()) { shakeNode(equipment); warning("Enter equipment name."); return; }
                    maintenanceList.add(new Maintenance("MT" + (maintenanceList.size() + 101), location.getValue(), equipment.getText(), priority.getValue(), "Pending"));
                    navigateTo("Staff & Maintenance"); info("Maintenance task created.");
                }));
        pageContent.getChildren().add(form);
    }

    // =====================================================
    // 8. EV & EQUIPMENT (ANIMATED GLAMOROUS CARDS)
    // =====================================================

    private void showEVEquipment() {
        HBox stats = new HBox(15,
                card("Total EV Chargers", "12", "Configured charger units", "⚡"),
                card("Available Chargers", "8", "Ready for charging", "✓"),
                card("Charging Sessions", "24", "Sample daily sessions", "↻")
        );
        for (Node n : stats.getChildren()) HBox.setHgrow(n, Priority.ALWAYS);
        pageContent.getChildren().addAll(heading("EV Charging Management"), stats);

        for (ParkingLocation p : locations) {
            CheckBox ev = new CheckBox("EV Charging Available");
            ev.setSelected(p.evAvailable);
            ev.setStyle("-fx-text-fill: #111827; -fx-font-weight: bold; -fx-font-size: 13px;");
            VBox box = panel(p.name);
            addVioletHoverAnimation(box);
            box.getChildren().addAll(
                    muted("Configure EV charger availability"),
                    ev,
                    primaryButton("Save EV Configuration", () -> {
                        p.evAvailable = ev.isSelected();
                        info("EV configuration updated for " + p.name);
                    })
            );
            pageContent.getChildren().add(box);
        }

        pageContent.getChildren().add(heading("Equipment Notifications"));
        for (String message : new ArrayList<>(notifications)) {
            HBox alert = new HBox(12);
            alert.setPadding(new Insets(15));
            alert.setAlignment(Pos.CENTER_LEFT);
            alert.setStyle(
                    "-fx-background-color: linear-gradient(to right, #F5EEFF, #E4D5FA);" +
                    "-fx-background-radius:12;" +
                    "-fx-border-color:#A855F7;" +
                    "-fx-border-radius:12;" +
                    "-fx-border-width:1.2;"
            );
            Label text = new Label("⚠  " + message);
            text.setStyle("-fx-text-fill: #000000; -fx-font-family: 'Arial'; -fx-font-size: 13px; -fx-font-weight: bold;");
            Region space = new Region();
            HBox.setHgrow(space, Priority.ALWAYS);
            Button resolve = secondaryButton("Resolve", () -> { notifications.remove(message); navigateTo("EV & Equipment"); });
            alert.getChildren().addAll(text, space, resolve);
            pageContent.getChildren().add(alert);
        }

        pageContent.getChildren().add(primaryButton("Add Equipment Alert", () -> {
            TextInputDialog dialog = new TextInputDialog();
            dialog.setTitle("New Equipment Alert"); dialog.setHeaderText("Add an alert"); dialog.setContentText("Alert message:");
            dialog.showAndWait().ifPresent(value -> {
                if (!value.isBlank()) { notifications.add(value); navigateTo("EV & Equipment"); }
            });
        }));
    }

    // =====================================================
    // 9. CUSTOMERS & REVIEWS
    // =====================================================

    private void showCustomers() {
        pageContent.getChildren().addAll(
                card("Loyalty Members", "246", "Sample loyalty accounts", "♧"),
                card("Rewards Redeemed", "89", "Sample redeemed rewards", "★"),
                heading("Customer Reviews")
        );
        for (Review review : reviews) {
            VBox box = panel(review.customer);
            addVioletHoverAnimation(box);
            Label stars = new Label("★".repeat(review.rating));
            stars.setStyle("-fx-text-fill: " + ORANGE + "; -fx-font-family: 'Arial'; -fx-font-size: 19px; -fx-font-weight: bold;");
            Label comment = new Label(review.comment);
            comment.setStyle("-fx-text-fill: #000000; -fx-font-family: 'Arial'; -fx-font-size: 13px; -fx-font-weight: bold;");
            box.getChildren().addAll(muted(review.location), stars, comment,
                    secondaryButton("Reply to Review", () -> {
                        TextInputDialog dialog = new TextInputDialog();
                        dialog.setTitle("Customer Reply"); dialog.setHeaderText("Reply to " + review.customer); dialog.setContentText("Your reply:");
                        dialog.showAndWait().ifPresent(reply -> { if (!reply.isBlank()) info("Reply saved for this session."); });
                    }));
            pageContent.getChildren().add(box);
        }

        TextField company = textField("Company name");
        TextField contact = textField("Contact person");
        TextField spaces = textField("Required parking spaces");
        VBox corporate = panel("Corporate Parking Contracts");
        corporate.getChildren().addAll(formRow("Company", company), formRow("Contact", contact), formRow("Spaces", spaces),
                primaryButton("Create Contract", () -> {
                    if (company.getText().isBlank() || contact.getText().isBlank()) { shakeNode(company); warning("Enter company details."); return; }
                    info("Corporate contract created for this session.");
                }));
        pageContent.getChildren().add(corporate);
    }

    // =====================================================
    // 10. ANALYTICS & REPORTS (LARGE PIE + CLICK-TO-OPEN REPORTS)
    // =====================================================

    private void showAnalytics() {
        pageContent.getChildren().addAll(statCards(), heading("Occupancy Analytics"));

        PieChart pie = new PieChart();
        PieChart.Data occupiedData = new PieChart.Data("Occupied (" + getOccupiedSlots() + ")", getOccupiedSlots());
        PieChart.Data availableData = new PieChart.Data("Available (" + getAvailableSlots() + ")", getAvailableSlots());
        pie.getData().addAll(occupiedData, availableData);
        pie.setTitle("Overall Parking Occupancy (Live)");
        pie.setLegendSide(Side.RIGHT);
        pie.setLabelsVisible(true);
        pie.setMinHeight(460);
        pie.setPrefHeight(500);
        pie.setMaxWidth(Double.MAX_VALUE);
        pie.setAnimated(true);

        Platform.runLater(() -> {
            Node pieTitle = pie.lookup(".chart-title");
            if (pieTitle != null) {
                pieTitle.setStyle("-fx-text-fill: #000000; -fx-font-weight: bold; -fx-font-size: 16px;");
            }
        });

        ScaleTransition piePulse = new ScaleTransition(Duration.seconds(2.2), pie);
        piePulse.setFromX(0.98); piePulse.setFromY(0.98);
        piePulse.setToX(1.03); piePulse.setToY(1.03);
        piePulse.setAutoReverse(true);
        piePulse.setCycleCount(Animation.INDEFINITE);
        piePulse.setInterpolator(Interpolator.EASE_BOTH);
        piePulse.play();
        activeChartAnimations.add(piePulse);

        int baseOccupied = getOccupiedSlots();
        int baseAvailable = getAvailableSlots();
        Timeline pieWave = new Timeline(new KeyFrame(Duration.seconds(2.0), e -> {
            double shift = (Math.random() * 14) - 7;
            occupiedData.setPieValue(Math.max(10, baseOccupied + shift));
            availableData.setPieValue(Math.max(10, baseAvailable - shift));
        }));
        pieWave.setCycleCount(Animation.INDEFINITE);
        pieWave.play();
        activeChartAnimations.add(pieWave);

        VBox pieCard = panel("Occupancy Distribution");
        addVioletHoverAnimation(pieCard);
        pieCard.setAlignment(Pos.CENTER);
        pieCard.getChildren().add(pie);
        pageContent.getChildren().add(pieCard);

        CategoryAxis x = new CategoryAxis();
        NumberAxis y = new NumberAxis(0, 100, 10);
        y.setAutoRanging(false);
        x.setStyle("-fx-tick-label-fill: #111827; -fx-font-weight: bold;");
        y.setStyle("-fx-tick-label-fill: #111827; -fx-font-weight: bold;");

        LineChart<String, Number> peak = new LineChart<>(x, y);
        peak.setTitle("Peak-Hour Occupancy (Live)");
        peak.setPrefHeight(360);
        peak.setAnimated(true);

        Platform.runLater(() -> {
            Node lineTitle = peak.lookup(".chart-title");
            if (lineTitle != null) {
                lineTitle.setStyle("-fx-text-fill: #000000; -fx-font-weight: bold; -fx-font-size: 16px;");
            }
        });

        XYChart.Series<String, Number> series = new XYChart.Series<>();
        int[] baseValues = {20, 45, 75, 85, 70, 95, 55};
        String[] times = {"8 AM", "10 AM", "12 PM", "2 PM", "4 PM", "6 PM", "8 PM"};
        for (int i = 0; i < times.length; i++) {
            series.getData().add(new XYChart.Data<>(times[i], baseValues[i]));
        }
        peak.getData().add(series);

        final int[] tick = {0};
        Timeline lineWave = new Timeline(new KeyFrame(Duration.millis(900), e -> {
            tick[0]++;
            for (int i = 0; i < series.getData().size(); i++) {
                double offset = Math.sin((tick[0] + i) * 0.7) * 9;
                double nextVal = Math.max(8, Math.min(98, baseValues[i] + offset));
                series.getData().get(i).setYValue(nextVal);
            }
        }));
        lineWave.setCycleCount(Animation.INDEFINITE);
        lineWave.play();
        activeChartAnimations.add(lineWave);

        VBox lineCard = panel("Live Peak-Hour Occupancy Trend");
        addVioletHoverAnimation(lineCard);
        lineCard.getChildren().add(peak);
        pageContent.getChildren().add(lineCard);

        pageContent.getChildren().add(heading("Business Reports"));

        VBox reportViewer = panel("Report Viewer");
        addVioletHoverAnimation(reportViewer);
        reportViewer.setVisible(false);
        reportViewer.setManaged(false);

        Label reportTitleLbl = (Label) reportViewer.getChildren().get(0);
        TextArea reportArea = new TextArea();
        reportArea.setEditable(false);
        reportArea.setPrefHeight(260);
        reportArea.setStyle("-fx-control-inner-background:#FFFFFF;-fx-text-fill:#000000;-fx-font-family:'Consolas';-fx-font-size:13px;");

        final String[] currentReportName = {""};

        HBox reportActions = new HBox(12,
                primaryButton("Save Report File", () -> saveReportToFile(currentReportName[0], reportArea.getText())),
                secondaryButton("Close Report", () -> {
                    reportViewer.setVisible(false);
                    reportViewer.setManaged(false);
                })
        );

        reportViewer.getChildren().addAll(reportArea, reportActions);

        String[] reports = {
                "Parking Occupancy Report",
                "Revenue Report",
                "Booking Report",
                "Staff Report",
                "Maintenance Report",
                "Customer Review Report"
        };

        FlowPane reportButtons = new FlowPane(12, 12);
        for (String report : reports) {
            Button btn = secondaryButton("View " + report, () -> {
                currentReportName[0] = report;
                reportTitleLbl.setText(report);
                reportArea.setText(buildReportText(report));

                reportViewer.setVisible(true);
                reportViewer.setManaged(true);

                FadeTransition ft = new FadeTransition(Duration.millis(260), reportViewer);
                ft.setFromValue(0.2);
                ft.setToValue(1.0);
                ft.play();

                info("Opened " + report);
            });
            reportButtons.getChildren().add(btn);
        }

        pageContent.getChildren().addAll(reportButtons, reportViewer);
    }

    private void saveReportToFile(String reportName, String content) {
        if (reportName == null || reportName.isEmpty()) return;
        FileChooser chooser = new FileChooser();
        chooser.setTitle("Save " + reportName);
        chooser.setInitialFileName(reportName.replace(" ", "_") + "_" + LocalDate.now() + ".txt");
        chooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Text Report (*.txt)", "*.txt"),
                new FileChooser.ExtensionFilter("All Files (*.*)", "*.*")
        );
        File file = chooser.showSaveDialog(mainStage);
        if (file != null) {
            try {
                java.nio.file.Files.writeString(file.toPath(), content);
                info("Saved to " + file.getName());
            } catch (Exception ex) {
                warning("Could not save report: " + ex.getMessage());
            }
        }
    }

    private String buildReportText(String report) {
        StringBuilder sb = new StringBuilder();
        sb.append("====================================================\n");
        sb.append("  ").append(report.toUpperCase()).append("\n");
        sb.append("  Generated: ").append(LocalDate.now()).append("\n");
        sb.append("====================================================\n\n");

        switch (report) {
            case "Parking Occupancy Report":
                sb.append("Total Facilities : ").append(locations.size()).append("\n");
                sb.append("Total Slots      : ").append(getTotalSlots()).append("\n");
                sb.append("Occupied Slots   : ").append(getOccupiedSlots()).append("\n");
                sb.append("Available Slots  : ").append(getAvailableSlots()).append("\n\n");
                for (ParkingLocation p : locations) {
                    sb.append(String.format("- %-24s | Total: %3d | Occupied: %3d | Available: %3d | %s\n",
                            p.name, p.totalSlots, p.occupiedSlots, p.availableSlots, p.verification));
                }
                break;

            case "Revenue Report":
                sb.append("Total Revenue          : ₹").append(String.format("%.2f", totalRevenue)).append("\n");
                sb.append("Marketplace Commission : ").append(marketplaceCommission).append("%\n");
                sb.append("Net Earnings (est.)    : ₹").append(String.format("%.2f", totalRevenue * (1 - marketplaceCommission / 100.0))).append("\n\n");
                for (ParkingLocation p : locations) {
                    sb.append(String.format("- %-24s | Rate: ₹%.0f/hr | Active Vehicles: %d\n", p.name, p.price, p.occupiedSlots));
                }
                break;

            case "Booking Report":
                sb.append("Total Bookings : ").append(totalBookings).append("\n");
                sb.append("Today's Entries: ").append(totalEntries).append("\n");
                sb.append("Today's Exits  : ").append(totalExits).append("\n\n");
                for (Booking b : bookings) {
                    sb.append(String.format("- %s | %-15s | %-10s | ₹%.0f | %s\n", b.id, b.customer, b.vehicleNumber, b.amount, b.status));
                }
                break;

            case "Staff Report":
                sb.append("Total Staff Members: ").append(staffMembers.size()).append("\n\n");
                for (Staff s : staffMembers) {
                    sb.append(String.format("- %s | %-16s | %-18s | %s | %s\n", s.id, s.name, s.role, s.phone, s.status));
                }
                break;

            case "Maintenance Report":
                sb.append("Total Maintenance Tasks: ").append(maintenanceList.size()).append("\n\n");
                for (Maintenance m : maintenanceList) {
                    sb.append(String.format("- %s | %-22s | %-14s | %-6s | %s\n", m.id, m.location, m.equipment, m.priority, m.status));
                }
                break;

            case "Customer Review Report":
                sb.append("Total Reviews: ").append(reviews.size()).append("\n\n");
                for (Review r : reviews) {
                    sb.append(String.format("- %-15s | %-22s | %d/5 Stars\n  \"%s\"\n\n", r.customer, r.location, r.rating, r.comment));
                }
                break;

            default:
                sb.append("No data available.");
        }
        return sb.toString();
    }

    // =====================================================
    // 11. OWNER PROFILE
    // =====================================================

    private void showProfile() {
        VBox profile = panel("Owner Profile Information");
        HBox top = new HBox(20); top.setAlignment(Pos.CENTER_LEFT);
        ImageView photo = new ImageView(); photo.setFitWidth(115); photo.setFitHeight(115); photo.setPreserveRatio(false);
        if (profileImage != null) photo.setImage(profileImage);

        StackPane photoFrame = new StackPane();
        photoFrame.setPrefSize(120, 120); photoFrame.setMaxSize(120, 120);
        photoFrame.setStyle("-fx-background-color:" + PURPLE_LIGHT + ";-fx-background-radius:60;-fx-border-color:" + PURPLE + ";-fx-border-width:3;-fx-border-radius:60;");
        Label defaultAvatar = new Label("O");
        defaultAvatar.setStyle("-fx-text-fill: " + PURPLE_DARK + "; -fx-font-family: 'Arial'; -fx-font-size: 40px; -fx-font-weight: bold;");
        photoFrame.getChildren().add(profileImage != null ? photo : defaultAvatar);

        VBox photoDetails = new VBox(10);
        Label owner = new Label(ownerName);
        owner.setStyle("-fx-text-fill: #000000; -fx-font-family: 'Arial'; -fx-font-size: 19px; -fx-font-weight: bold;");
        photoDetails.getChildren().addAll(owner, muted("Parking Business Owner"), secondaryButton("Upload Profile Photo", this::uploadProfilePhoto));
        top.getChildren().addAll(photoFrame, photoDetails);

        TextField name = textField(ownerName);
        TextField email = textField(ownerEmail);
        TextField phone = textField(ownerPhone);
        TextField business = textField(businessName);
        TextField address = textField(ownerAddress);

        profile.getChildren().addAll(top, new Region(), heading("Personal Information"),
                formRow("Owner Name", name), formRow("Email Address", email), formRow("Mobile Number", phone),
                heading("Business Information"), formRow("Business Name", business), formRow("Business Address", address),
                primaryButton("Save Profile Changes", () -> {
                    if (name.getText().isBlank() || email.getText().isBlank()) { shakeNode(name); warning("Name and email are required."); return; }
                    if (!email.getText().contains("@")) { shakeNode(email); warning("Enter a valid email address."); return; }
                    ownerName = name.getText(); ownerEmail = email.getText(); ownerPhone = phone.getText();
                    businessName = business.getText(); ownerAddress = address.getText();
                    info("Owner profile updated successfully."); navigateTo("Owner Profile");
                }));
        pageContent.getChildren().add(profile);
    }

    private void uploadProfilePhoto() {
        FileChooser chooser = new FileChooser();
        chooser.setTitle("Choose Owner Profile Photo");
        chooser.getExtensionFilters().addAll(new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg"));
        File file = chooser.showOpenDialog(mainStage);
        if (file != null) {
            try {
                profileImage = new Image(file.toURI().toString());
                if (profileImage.isError()) { warning("Unable to load selected image."); profileImage = null; return; }
                navigateTo("Owner Profile");
            } catch (Exception ex) { warning("Unable to load profile image."); }
        }
    }

    // =====================================================
    // 12. SETTINGS
    // =====================================================

    private void showSettings() {
        VBox settings = panel("Notification Preferences");
        CheckBox booking = new CheckBox("Booking Notifications");
        CheckBox revenue = new CheckBox("Revenue Notifications");
        CheckBox equipment = new CheckBox("Equipment Failure Alerts");
        CheckBox staff = new CheckBox("Staff Activity Notifications");
        CheckBox email = new CheckBox("Email Notifications");
        CheckBox security = new CheckBox("Security Alerts");
        booking.setSelected(true); equipment.setSelected(true); security.setSelected(true);
        for (CheckBox check : Arrays.asList(booking, revenue, equipment, staff, email, security)) {
            check.setStyle("-fx-text-fill: #000000; -fx-font-family: 'Arial'; -fx-font-size: 13px; -fx-font-weight: bold;");
        }
        settings.getChildren().addAll(booking, revenue, equipment, staff, email, security,
                primaryButton("Save Preferences", () -> info("Notification preferences saved for this session.")));

        VBox emergency = panel("Emergency Closure");
        ComboBox<String> location = combo(locations.stream().map(p -> p.name).toArray(String[]::new));
        TextField reason = textField("Reason for emergency closure");
        emergency.getChildren().addAll(muted("Use this option only during a genuine emergency."),
                formRow("Facility", location), formRow("Reason", reason),
                primaryButton("Close Parking Facility", () -> {
                    if (reason.getText().isBlank()) { shakeNode(reason); warning("Enter a closure reason."); return; }
                    if (confirm("Confirm emergency closure?")) {
                        ParkingLocation p = findLocation(location.getValue());
                        if (p != null) { p.verification = "Emergency Closed"; p.availableSlots = 0; }
                        notifications.add("Emergency closure: " + location.getValue() + " - " + reason.getText());
                        info("Facility marked as emergency closed."); navigateTo("Settings");
                    }
                }));
        pageContent.getChildren().addAll(settings, emergency);
    }

    // =====================================================
    // UTILITIES & GLAMOROUS HOVER ANIMATION
    // =====================================================

    private ParkingLocation findLocation(String name) {
        for (ParkingLocation p : locations) {
            if (p.name.equals(name)) return p;
        }
        return null;
    }

    private void logout() {
        stopChartAnimations();
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("ParkPilot Logout");
        alert.setHeaderText("Are you sure you want to logout?");
        alert.setContentText("You will leave the Owner Dashboard.");
        alert.showAndWait().ifPresent(result -> { if (result == ButtonType.OK) mainStage.close(); });
    }

    private void addVioletHoverAnimation(Region card) {
        String normalStyle =
                "-fx-background-color: linear-gradient(to bottom right, #F5EEFF 0%, #E0CEFF 55%, #D5BCFF 100%);" +
                "-fx-background-radius: 18;" +
                "-fx-border-color: linear-gradient(to bottom right, #FFFFFF, #A855F7);" +
                "-fx-border-radius: 18;" +
                "-fx-border-width: 1.6;";

        DropShadow shadow = new DropShadow();
        shadow.setColor(Color.rgb(91, 33, 182, 0.20));
        shadow.setRadius(14);
        shadow.setOffsetY(5);
        card.setStyle(normalStyle);
        card.setEffect(shadow);

        Color startTop = Color.web("#F5EEFF"), endTop = Color.web("#E9D5FF");
        Color startBottom = Color.web("#D5BCFF"), endBottom = Color.web("#C084FC");
        Color startBorder = Color.web("#A855F7"), endBorder = Color.web("#6D28D9");
        Color startShadow = Color.rgb(91, 33, 182, 0.20), endShadow = Color.rgb(124, 58, 237, 0.48);

        DoubleProperty progress = new SimpleDoubleProperty(0);
        progress.addListener((obs, oldVal, newVal) -> {
            double t = newVal.doubleValue();
            card.setStyle(String.format(
                    "-fx-background-color: linear-gradient(to bottom right, %s 0%%, %s 100%%);" +
                    "-fx-background-radius: 18;" +
                    "-fx-border-color: %s;" +
                    "-fx-border-radius: 18;" +
                    "-fx-border-width: %.2f;",
                    toHex(startTop.interpolate(endTop, t)),
                    toHex(startBottom.interpolate(endBottom, t)),
                    toHex(startBorder.interpolate(endBorder, t)),
                    1.6 + (0.9 * t)
            ));
            shadow.setColor(startShadow.interpolate(endShadow, t));
            shadow.setRadius(14 + (14 * t));
            shadow.setOffsetY(5 + (5 * t));
        });

        card.setOnMouseEntered(e -> {
            card.setCursor(Cursor.HAND);
            new Timeline(new KeyFrame(Duration.millis(210),
                    new KeyValue(progress, 1, Interpolator.EASE_OUT),
                    new KeyValue(card.scaleXProperty(), 1.03, Interpolator.EASE_OUT),
                    new KeyValue(card.scaleYProperty(), 1.03, Interpolator.EASE_OUT),
                    new KeyValue(card.translateYProperty(), -5, Interpolator.EASE_OUT)
            )).play();
        });

        card.setOnMouseExited(e -> new Timeline(new KeyFrame(Duration.millis(210),
                new KeyValue(progress, 0, Interpolator.EASE_IN),
                new KeyValue(card.scaleXProperty(), 1.0, Interpolator.EASE_IN),
                new KeyValue(card.scaleYProperty(), 1.0, Interpolator.EASE_IN),
                new KeyValue(card.translateYProperty(), 0, Interpolator.EASE_IN)
        )).play());
    }

    private String toHex(Color c) {
        return String.format("#%02X%02X%02X",
                (int) Math.round(c.getRed() * 255),
                (int) Math.round(c.getGreen() * 255),
                (int) Math.round(c.getBlue() * 255));
    }

    // =====================================================
    // DATA MODELS
    // =====================================================

    private static class ParkingLocation {
        String id, name, address, verification;
        int totalSlots, occupiedSlots, availableSlots;
        double price;
        boolean evAvailable = false;

        ParkingLocation(String id, String name, String address, int totalSlots, int occupiedSlots, double price, String verification) {
            this.id = id; this.name = name; this.address = address;
            this.totalSlots = totalSlots; this.occupiedSlots = occupiedSlots;
            this.availableSlots = totalSlots - occupiedSlots;
            this.price = price; this.verification = verification;
        }
    }

    private static class Booking {
        String id, customer, vehicleNumber, location, vehicle, status, time;
        double amount;

        Booking(String id, String customer, String vehicleNumber, String location, String vehicle, double amount, String status, String time) {
            this.id = id; this.customer = customer; this.vehicleNumber = vehicleNumber;
            this.location = location; this.vehicle = vehicle; this.amount = amount;
            this.status = status; this.time = time;
        }
    }

    private static class Staff {
        String id, name, role, phone, status;

        Staff(String id, String name, String role, String phone, String status) {
            this.id = id; this.name = name; this.role = role; this.phone = phone; this.status = status;
        }
    }

    private static class Maintenance {
        String id, location, equipment, priority, status;

        Maintenance(String id, String location, String equipment, String priority, String status) {
            this.id = id; this.location = location; this.equipment = equipment; this.priority = priority; this.status = status;
        }
    }

    private static class Review {
        String customer, location, comment;
        int rating;

        Review(String customer, String location, int rating, String comment) {
            this.customer = customer; this.location = location; this.rating = rating; this.comment = comment;
        }
    }

    private static class QueueEntry {
        String id, customer, vehicle, type, status;

        QueueEntry(String id, String customer, String vehicle, String type, String status) {
            this.id = id; this.customer = customer; this.vehicle = vehicle; this.type = type; this.status = status;
        }
    }

    private static class Invoice {
        String id, customer, status;
        double amount;

        Invoice(String id, String customer, double amount, String status) {
            this.id = id; this.customer = customer; this.amount = amount; this.status = status;
        }
    }

    // =====================================================
    // MAIN
    // =====================================================

    public static void main(String[] args) {
        launch(args);
    }
}