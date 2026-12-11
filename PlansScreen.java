import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class PlansScreen {

    public void show() {
        Stage stage = new Stage();

        VBox root = new VBox(0);
        root.setStyle("-fx-background-color: " + Main.BG_DARK + ";");

        // Accent bar
        Pane accentBar = new Pane();
        accentBar.setPrefHeight(3);
        accentBar.setStyle(
            "-fx-background-color: linear-gradient(to right, " + Main.ACCENT_RED + ", " + Main.ACCENT_ORANGE + ");"
        );

        // Header
        VBox header = new VBox(4);
        header.setPadding(new Insets(24, 32, 16, 32));
        Label icon = new Label("📋");
        icon.setStyle("-fx-font-size: 28px;");
        Label title = Main.screenTitle("Membership Plans");
        Label sub = new Label("Choose the plan that fits your goals");
        sub.setStyle("-fx-font-size: 13px; -fx-text-fill: " + Main.TEXT_MUTED + ";");
        header.getChildren().addAll(icon, title, sub);

        // Plans row
        HBox plansRow = new HBox(16);
        plansRow.setPadding(new Insets(24, 32, 32, 32));
        plansRow.setAlignment(Pos.CENTER);

        plansRow.getChildren().addAll(
            planCard("BASIC",   "499",  "#8888aa", new String[]{"1 visit/day", "Locker access", "Basic equipment"}),
            planCard("PREMIUM", "799",  Main.ACCENT_ORANGE, new String[]{"Unlimited visits", "Personal locker", "All equipment", "Group classes"}),
            planCard("VIP",     "999",  "#f0c040", new String[]{"Unlimited visits", "Private locker", "All equipment", "Group classes", "1 PT session/month", "Priority booking"})
        );

        root.getChildren().addAll(accentBar, header, plansRow);

        Scene scene = new Scene(root, 680, 450);
        stage.setTitle("Iron Peak — Plans");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }

    private VBox planCard(String name, String price, String color, String[] features) {
        VBox card = new VBox(12);
        card.setPrefWidth(180);
        card.setPadding(new Insets(24, 20, 24, 20));
        card.setStyle(
            "-fx-background-color: " + Main.BG_CARD + ";" +
            "-fx-border-color: " + color + ";" +
            "-fx-border-width: 1px;" +
            "-fx-border-radius: 14px;" +
            "-fx-background-radius: 14px;"
        );

        Label planName = new Label(name);
        planName.setStyle(
            "-fx-font-size: 11px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: " + color + ";" +
            "-fx-letter-spacing: 2px;"
        );

        HBox priceRow = new HBox(2);
        priceRow.setAlignment(Pos.BASELINE_LEFT);
        Label curr = new Label("EGP");
        curr.setStyle("-fx-font-size: 13px; -fx-text-fill: " + Main.TEXT_MUTED + ";");
        Label priceLabel = new Label(price);
        priceLabel.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-text-fill: " + Main.TEXT_PRIMARY + ";");
        Label per = new Label("/mo");
        per.setStyle("-fx-font-size: 12px; -fx-text-fill: " + Main.TEXT_MUTED + ";");
        priceRow.getChildren().addAll(curr, priceLabel, per);

        Pane sep = new Pane();
        sep.setPrefHeight(1);
        sep.setStyle("-fx-background-color: " + Main.BORDER_COLOR + ";");

        VBox featureList = new VBox(8);
        for (String f : features) {
            Label fl = new Label("✓  " + f);
            fl.setStyle("-fx-font-size: 12px; -fx-text-fill: " + Main.TEXT_PRIMARY + ";");
            featureList.getChildren().add(fl);
        }

        card.getChildren().addAll(planName, priceRow, sep, featureList);
        return card;
    }
}
