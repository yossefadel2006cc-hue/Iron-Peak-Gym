import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class Main extends Application {

    public static final String BG_DARK       = "#0f0f13";
    public static final String BG_CARD       = "#1a1a24";
    public static final String BG_CARD2      = "#22222f";
    public static final String ACCENT_RED    = "#e8364a";
    public static final String ACCENT_ORANGE = "#ff6b35";
    public static final String TEXT_PRIMARY  = "#f0f0f5";
    public static final String TEXT_MUTED    = "#8888aa";
    public static final String BORDER_COLOR  = "#2e2e40";

    public static Button navButton(String text) {
        Button b = new Button(text);
        b.setPrefWidth(220);
        b.setPrefHeight(48);
        b.setStyle(
            "-fx-background-color: " + BG_CARD2 + ";" +
            "-fx-text-fill: " + TEXT_PRIMARY + ";" +
            "-fx-font-size: 14px;" +
            "-fx-font-weight: bold;" +
            "-fx-border-color: " + BORDER_COLOR + ";" +
            "-fx-border-width: 1px;" +
            "-fx-border-radius: 8px;" +
            "-fx-background-radius: 8px;" +
            "-fx-cursor: hand;"
        );
        b.setOnMouseEntered(e -> b.setStyle(
            "-fx-background-color: " + ACCENT_RED + ";" +
            "-fx-text-fill: white;" +
            "-fx-font-size: 14px;" +
            "-fx-font-weight: bold;" +
            "-fx-border-color: transparent;" +
            "-fx-border-radius: 8px;" +
            "-fx-background-radius: 8px;" +
            "-fx-cursor: hand;"
        ));
        b.setOnMouseExited(e -> b.setStyle(
            "-fx-background-color: " + BG_CARD2 + ";" +
            "-fx-text-fill: " + TEXT_PRIMARY + ";" +
            "-fx-font-size: 14px;" +
            "-fx-font-weight: bold;" +
            "-fx-border-color: " + BORDER_COLOR + ";" +
            "-fx-border-width: 1px;" +
            "-fx-border-radius: 8px;" +
            "-fx-background-radius: 8px;" +
            "-fx-cursor: hand;"
        ));
        DropShadow ds = new DropShadow(10, Color.web(ACCENT_RED, 0));
        b.setEffect(ds);
        return b;
    }

    public static Button primaryButton(String text) {
        Button b = new Button(text);
        b.setPrefWidth(200);
        b.setPrefHeight(44);
        b.setStyle(
            "-fx-background-color: linear-gradient(to right, " + ACCENT_RED + ", " + ACCENT_ORANGE + ");" +
            "-fx-text-fill: white;" +
            "-fx-font-size: 14px;" +
            "-fx-font-weight: bold;" +
            "-fx-border-radius: 8px;" +
            "-fx-background-radius: 8px;" +
            "-fx-cursor: hand;"
        );
        return b;
    }

    public static TextField styledField(String prompt) {
        TextField tf = new TextField();
        tf.setPromptText(prompt);
        tf.setPrefHeight(42);
        tf.setPrefWidth(280);
        tf.setStyle(
            "-fx-background-color: " + BG_DARK + ";" +
            "-fx-text-fill: " + TEXT_PRIMARY + ";" +
            "-fx-prompt-text-fill: " + TEXT_MUTED + ";" +
            "-fx-border-color: " + BORDER_COLOR + ";" +
            "-fx-border-width: 1px;" +
            "-fx-border-radius: 6px;" +
            "-fx-background-radius: 6px;" +
            "-fx-padding: 0 12px;" +
            "-fx-font-size: 14px;"
        );
        return tf;
    }

    public static PasswordField styledPassword(String prompt) {
        PasswordField pf = new PasswordField();
        pf.setPromptText(prompt);
        pf.setPrefHeight(42);
        pf.setPrefWidth(280);
        pf.setStyle(
            "-fx-background-color: " + BG_DARK + ";" +
            "-fx-text-fill: " + TEXT_PRIMARY + ";" +
            "-fx-prompt-text-fill: " + TEXT_MUTED + ";" +
            "-fx-border-color: " + BORDER_COLOR + ";" +
            "-fx-border-width: 1px;" +
            "-fx-border-radius: 6px;" +
            "-fx-background-radius: 6px;" +
            "-fx-padding: 0 12px;" +
            "-fx-font-size: 14px;"
        );
        return pf;
    }

    public static Label screenTitle(String text) {
        Label l = new Label(text);
        l.setStyle(
            "-fx-font-size: 22px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: " + TEXT_PRIMARY + ";"
        );
        return l;
    }

    public static Label fieldLabel(String text) {
        Label l = new Label(text);
        l.setStyle(
            "-fx-font-size: 11px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: " + TEXT_MUTED + ";" +
            "-fx-letter-spacing: 1px;"
        );
        return l;
    }

    public static VBox card(double spacing) {
        VBox card = new VBox(spacing);
        card.setStyle(
            "-fx-background-color: " + BG_CARD + ";" +
            "-fx-border-color: " + BORDER_COLOR + ";" +
            "-fx-border-width: 1px;" +
            "-fx-border-radius: 14px;" +
            "-fx-background-radius: 14px;"
        );
        card.setPadding(new Insets(32));
        DropShadow ds = new DropShadow(30, Color.web("#000000", 0.5));
        card.setEffect(ds);
        return card;
    }

    // Main Screen
    public void start(Stage primaryStage) {
        Gym.loadMembers();

        StackPane root = new StackPane();

        VBox bg = new VBox();
        bg.setStyle("-fx-background-color: linear-gradient(to bottom right, #0f0f13, #1a0a10, #0f0f13);");
        root.getChildren().add(bg);

        // Accent bar top
        HBox accentBar = new HBox();
        accentBar.setPrefHeight(4);
        accentBar.setStyle(
            "-fx-background-color: linear-gradient(to right, " + ACCENT_RED + ", " + ACCENT_ORANGE + ", transparent);"
        );

        VBox content = new VBox(0);
        content.setAlignment(Pos.TOP_LEFT);

        // Header
        HBox header = new HBox();
        header.setPadding(new Insets(28, 40, 20, 40));
        header.setAlignment(Pos.CENTER_LEFT);
        header.setSpacing(16);

        Label logoMark = new Label("⚡");
        logoMark.setStyle("-fx-font-size: 28px;");

        VBox titleBox = new VBox(2);
        Label title = new Label("IRON PEAK");
        title.setStyle(
            "-fx-font-size: 26px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: " + TEXT_PRIMARY + ";" +
            "-fx-letter-spacing: 3px;"
        );
        Label subtitle = new Label("GYM MANAGEMENT SYSTEM");
        subtitle.setStyle(
            "-fx-font-size: 10px;" +
            "-fx-text-fill: " + ACCENT_RED + ";" +
            "-fx-letter-spacing: 2px;"
        );
        titleBox.getChildren().addAll(title, subtitle);
        header.getChildren().addAll(logoMark, titleBox);

        Pane divider = new Pane();
        divider.setPrefHeight(1);
        divider.setStyle("-fx-background-color: " + BORDER_COLOR + ";");

        // Nav grid — 5 tiles, no "View Members" exposed to public
        GridPane nav = new GridPane();
        nav.setAlignment(Pos.CENTER);
        nav.setHgap(16);
        nav.setVgap(16);
        nav.setPadding(new Insets(40, 40, 40, 40));

        // Screens
        String[][] items = {
            {"🏋️", "Register Member",  "Add a new gym member"},
            {"📋", "Membership Plans", "View plan pricing"},
            {"💳", "Payment",          "Process a payment"},
            {"🔐", "Admin Login",      "Staff access portal"},
            {"💬", "Support/contact",      "Contact us "}
        };

        Runnable[] actions = {
            () -> new RegisterScreen().show(),
            () -> new PlansScreen().show(),
            () -> new PaymentScreen().show(),
            () -> new adminLoginScreen().show(),
            () -> new SupportScreen().show()
        };

        for (int i = 0; i < items.length; i++) {
            final int idx = i;
            VBox tile = new VBox(10);
            tile.setAlignment(Pos.CENTER_LEFT);
            tile.setPrefWidth(240);
            tile.setPrefHeight(100);
            tile.setPadding(new Insets(20, 24, 20, 24));
            tile.setStyle(
                "-fx-background-color: " + BG_CARD + ";" +
                "-fx-border-color: " + BORDER_COLOR + ";" +
                "-fx-border-width: 1px;" +
                "-fx-border-radius: 12px;" +
                "-fx-background-radius: 12px;" +
                "-fx-cursor: hand;"
            );

            Label icon = new Label(items[i][0]);
            icon.setStyle("-fx-font-size: 22px;");

            Label name = new Label(items[i][1]);
            name.setStyle(
                "-fx-font-size: 14px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: " + TEXT_PRIMARY + ";"
            );

            Label desc = new Label(items[i][2]);
            desc.setStyle("-fx-font-size: 11px; -fx-text-fill: " + TEXT_MUTED + ";");

            tile.getChildren().addAll(icon, name, desc);

            tile.setOnMouseEntered(e -> tile.setStyle(
                "-fx-background-color: " + BG_CARD2 + ";" +
                "-fx-border-color: " + ACCENT_RED + ";" +
                "-fx-border-width: 1px;" +
                "-fx-border-radius: 12px;" +
                "-fx-background-radius: 12px;" +
                "-fx-cursor: hand;"
            ));
            tile.setOnMouseExited(e -> tile.setStyle(
                "-fx-background-color: " + BG_CARD + ";" +
                "-fx-border-color: " + BORDER_COLOR + ";" +
                "-fx-border-width: 1px;" +
                "-fx-border-radius: 12px;" +
                "-fx-background-radius: 12px;" +
                "-fx-cursor: hand;"
            ));
            tile.setOnMouseClicked(e -> actions[idx].run());

            nav.add(tile, i % 3, i / 3);
        }

        content.getChildren().addAll(accentBar, header, divider, nav);
        root.getChildren().add(content);

        Scene scene = new Scene(root, 800, 500);
        primaryStage.setTitle("Gym System");
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
