import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class PaymentScreen {

    public void show() {
        Stage stage = new Stage();

        StackPane root = new StackPane();
        root.setStyle("-fx-background-color: " + Main.BG_DARK + ";");

        VBox card = Main.card(16);
        card.setAlignment(Pos.CENTER_LEFT);
        card.setMaxWidth(380);

        Label icon = new Label("💳");
        icon.setStyle("-fx-font-size: 32px;");
        Label title = Main.screenTitle("Payment");
        Label sub = new Label("Process a membership payment");
        sub.setStyle("-fx-font-size: 13px; -fx-text-fill: " + Main.TEXT_MUTED + ";");

        Pane sep = new Pane();
        sep.setPrefHeight(1);
        sep.setPrefWidth(300);
        sep.setStyle("-fx-background-color: " + Main.BORDER_COLOR + ";");

        // Member name field
        TextField memberField = Main.styledField("Member name (optional)");
        VBox mf = new VBox(6, Main.fieldLabel("MEMBER"), memberField);

        // Plan selector
        ComboBox<String> planBox = new ComboBox<>();
        planBox.getItems().addAll("Basic — EGP 499", "Premium — EGP 799", "VIP — EGP 999");
        planBox.setPromptText("Select plan");
        planBox.setPrefHeight(42);
        planBox.setPrefWidth(300);
        planBox.setStyle(
            "-fx-background-color: " + Main.BG_DARK + ";" +
            "-fx-border-color: " + Main.BORDER_COLOR + ";" +
            "-fx-border-radius: 6px;" +
            "-fx-background-radius: 6px;" +
            "-fx-font-size: 14px;"
        );
        planBox.setOnAction(e -> {
            String v = planBox.getValue();
            if (v == null) return;
        });
        VBox pb = new VBox(6, Main.fieldLabel("PLAN"), planBox);

        // Amount field
        TextField amountField = Main.styledField("Enter amount (EGP)");
        VBox af = new VBox(6, Main.fieldLabel("AMOUNT"), amountField);

        Label feedback = new Label();
        feedback.setMinHeight(20);

        Button btn = Main.primaryButton("Process Payment");
        btn.setPrefWidth(300);

        btn.setOnAction(e -> {
            try {
                double amount = Double.parseDouble(amountField.getText().trim());
                if (amount <= 0) throw new Exception();

                feedback.setText("✓  Payment of EGP " + String.format("%.2f", amount) + " processed");
                feedback.setStyle("-fx-font-size: 13px; -fx-text-fill: #44dd88;");
                amountField.clear();
            } catch (Exception ex) {
                feedback.setText("✗  Enter a valid positive amount");
                feedback.setStyle("-fx-font-size: 13px; -fx-text-fill: " + Main.ACCENT_RED + ";");
            }
        });

        card.getChildren().addAll(icon, title, sub, sep, mf, pb, af, btn, feedback);

        StackPane.setAlignment(card, Pos.CENTER);
        root.getChildren().add(card);

        Scene scene = new Scene(root, 500, 520);
        stage.setTitle("Iron Peak — Payment");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }
}
