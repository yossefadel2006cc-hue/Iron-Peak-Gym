import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class MembersDashboard {

    public void show() {
        Stage stage = new Stage();

        VBox root = new VBox(0);
        root.setStyle("-fx-background-color: " + Main.BG_DARK + ";");

        // Top accent bar
        Pane accentBar = new Pane();
        accentBar.setPrefHeight(3);
        accentBar.setStyle(
            "-fx-background-color: linear-gradient(to right, " + Main.ACCENT_RED + ", " + Main.ACCENT_ORANGE + ");"
        );

        // Header
        HBox header = new HBox(14);
        header.setPadding(new Insets(22, 28, 16, 28));
        header.setAlignment(Pos.CENTER_LEFT);

        Label icon = new Label("🛡️");
        icon.setStyle("-fx-font-size: 28px;");

        VBox titleBox = new VBox(2);
        Label title = Main.screenTitle("Members");
        Label sub = new Label("Logged in as admin  •  " + Gym.members.size() + " members total");
        sub.setStyle("-fx-font-size: 12px; -fx-text-fill: " + Main.TEXT_MUTED + ";");
        titleBox.getChildren().addAll(title, sub);

        // Logout button pushed to the right
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        Button logoutBtn = new Button("Logout");
        logoutBtn.setStyle(
            "-fx-background-color: transparent;" +
            "-fx-text-fill: " + Main.ACCENT_RED + ";" +
            "-fx-border-color: " + Main.ACCENT_RED + ";" +
            "-fx-border-width: 1px;" +
            "-fx-border-radius: 6px;" +
            "-fx-background-radius: 6px;" +
            "-fx-font-size: 12px;" +
            "-fx-cursor: hand;" +
            "-fx-padding: 6 14 6 14;"
        );
        logoutBtn.setOnAction(e -> stage.close());

        header.getChildren().addAll(icon, titleBox, spacer, logoutBtn);

        Pane sep = new Pane();
        sep.setPrefHeight(1);
        sep.setStyle("-fx-background-color: " + Main.BORDER_COLOR + ";");

        // ── Plans summary row ──────────────────────────────────────────
        HBox plansBar = new HBox(0);
        plansBar.setPadding(new Insets(14, 28, 14, 28));
        plansBar.setStyle("-fx-background-color: " + Main.BG_CARD + ";");
        plansBar.setSpacing(0);

        plansBar.getChildren().addAll(
            planStat("BASIC",   countPlan("Basic"),   "#8888aa"),
            planDivider(),
            planStat("PREMIUM", countPlan("Premium"), Main.ACCENT_ORANGE),
            planDivider(),
            planStat("VIP",     countPlan("VIP"),     "#f0c040")
        );

        Pane sep2 = new Pane();
        sep2.setPrefHeight(1);
        sep2.setStyle("-fx-background-color: " + Main.BORDER_COLOR + ";");

        // ── Members table ──────────────────────────────────────────────
        HBox tableHead = new HBox();
        tableHead.setPadding(new Insets(10, 28, 10, 28));
        tableHead.setStyle("-fx-background-color: " + Main.BG_CARD + ";");

        tableHead.getChildren().addAll(
            colHeader("#",      40),
            colHeader("NAME",  200),
            colHeader("AGE",    60),
            colHeader("PLAN",  110),
            colHeader("STATUS",100)
        );

        Pane sep3 = new Pane();
        sep3.setPrefHeight(1);
        sep3.setStyle("-fx-background-color: " + Main.BORDER_COLOR + ";");

        VBox rows = new VBox(0);
        if (Gym.members.isEmpty()) {
            Label empty = new Label("No members registered yet.");
            empty.setStyle(
                "-fx-font-size: 14px; -fx-text-fill: " + Main.TEXT_MUTED + ";" +
                "-fx-padding: 40px;"
            );
            rows.setAlignment(Pos.CENTER);
            rows.getChildren().add(empty);
        } else {
            for (int i = 0; i < Gym.members.size(); i++) {
                Member m = Gym.members.get(i);
                HBox row = new HBox();
                row.setPadding(new Insets(13, 28, 13, 28));
                String bg = (i % 2 == 0) ? Main.BG_DARK : Main.BG_CARD;
                row.setStyle("-fx-background-color: " + bg + ";");

                Label num    = rowCell(String.valueOf(i + 1), 40);
                Label name   = rowCell(m.getName(), 200);
                Label age    = rowCell(String.valueOf(m.getAge()), 60);
                Label plan   = planBadge(m.getPlan());
                plan.setMinWidth(110);

                Label status = new Label("● Active");
                status.setStyle("-fx-font-size: 12px; -fx-text-fill: #44dd88; -fx-min-width: 100px;");

                row.getChildren().addAll(num, name, age, plan, status);

                final String bgF = bg;
                row.setOnMouseEntered(e -> row.setStyle("-fx-background-color: " + Main.BG_CARD2 + ";"));
                row.setOnMouseExited(e  -> row.setStyle("-fx-background-color: " + bgF + ";"));
                rows.getChildren().add(row);
            }
        }

        ScrollPane scroll = new ScrollPane(rows);
        scroll.setFitToWidth(true);
        scroll.setStyle(
            "-fx-background-color: transparent;" +
            "-fx-background: " + Main.BG_DARK + ";"
        );
        VBox.setVgrow(scroll, Priority.ALWAYS);

        root.getChildren().addAll(accentBar, header, sep, plansBar, sep2, tableHead, sep3, scroll);

        Scene scene = new Scene(root, 620, 500);
        stage.setTitle("Iron Peak — Admin Dashboard");
        stage.setScene(scene);
        stage.show();
    }

    // ── Helpers ────────────────────────────────────────────────────────

    private long countPlan(String plan) {
        return Gym.members.stream().filter(m -> m.getPlan().equals(plan)).count();
    }

    private VBox planStat(String label, long count, String color) {
        VBox box = new VBox(4);
        box.setAlignment(Pos.CENTER_LEFT);
        box.setPadding(new Insets(0, 32, 0, 0));

        Label num = new Label(String.valueOf(count));
        num.setStyle("-fx-font-size: 22px; -fx-font-weight: bold; -fx-text-fill: " + color + ";");

        Label lbl = new Label(label);
        lbl.setStyle("-fx-font-size: 10px; -fx-font-weight: bold; -fx-text-fill: " + Main.TEXT_MUTED + "; -fx-letter-spacing: 1px;");

        box.getChildren().addAll(num, lbl);
        return box;
    }

    private Pane planDivider() {
        Pane d = new Pane();
        d.setPrefWidth(1);
        d.setPrefHeight(40);
        d.setStyle("-fx-background-color: " + Main.BORDER_COLOR + ";");
        VBox wrap = new VBox(d);
        wrap.setAlignment(Pos.CENTER);
        wrap.setPadding(new Insets(0, 32, 0, 0));
        return d;
    }

    private Label colHeader(String text, double width) {
        Label l = new Label(text);
        l.setMinWidth(width);
        l.setStyle(
            "-fx-font-size: 10px; -fx-font-weight: bold;" +
            "-fx-text-fill: " + Main.TEXT_MUTED + "; -fx-letter-spacing: 1px;"
        );
        return l;
    }

    private Label rowCell(String text, double width) {
        Label l = new Label(text);
        l.setMinWidth(width);
        l.setStyle("-fx-font-size: 13px; -fx-text-fill: " + Main.TEXT_PRIMARY + ";");
        return l;
    }

    private Label planBadge(String plan) {
        Label l = new Label(plan);
        String color;
        switch (plan) {
            case "VIP":     color = "#f0c040";          break;
            case "Premium": color = Main.ACCENT_ORANGE; break;
            default:        color = Main.TEXT_MUTED;    break;
        }
        l.setStyle(
            "-fx-font-size: 11px; -fx-font-weight: bold;" +
            "-fx-text-fill: " + color + ";" +
            "-fx-border-color: " + color + ";" +
            "-fx-border-width: 1px; -fx-border-radius: 4px; -fx-background-radius: 4px;" +
            "-fx-padding: 2px 8px;"
        );
        return l;
    }
}
