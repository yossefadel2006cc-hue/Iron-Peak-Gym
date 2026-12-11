import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class RegisterScreen {

    public void show() {
        Stage stage = new Stage();

        StackPane root = new StackPane();
        root.setStyle("-fx-background-color: " + Main.BG_DARK + ";");

        VBox card = Main.card(16);
        card.setAlignment(Pos.CENTER_LEFT);
        card.setMaxWidth(380);

        // Header
        Label icon = new Label("🏋️");
        icon.setStyle("-fx-font-size: 32px;");
        Label title = Main.screenTitle("Register Member");
        Label sub = new Label("Fill in the details below");
        sub.setStyle("-fx-font-size: 13px; -fx-text-fill: " + Main.TEXT_MUTED + ";");

        Pane sep = new Pane();
        sep.setPrefHeight(1);
        sep.setPrefWidth(300);
        sep.setStyle("-fx-background-color: " + Main.BORDER_COLOR + ";");

        TextField nameField = Main.styledField("Full name");
        TextField ageField = Main.styledField("Age");

        ComboBox<String> planBox = new ComboBox<>();
        planBox.getItems().addAll("Basic", "Premium", "VIP");
        planBox.setPromptText("Choose plan");
        planBox.setPrefHeight(42);
        planBox.setPrefWidth(300);
        planBox.setStyle(
            "-fx-background-color: " + Main.BG_DARK + ";" +
            "-fx-text-fill: " + Main.TEXT_PRIMARY + ";" +
            "-fx-border-color: " + Main.BORDER_COLOR + ";" +
            "-fx-border-radius: 6px;" +
            "-fx-background-radius: 6px;" +
            "-fx-font-size: 14px;"
        );

        VBox nf = new VBox(6, Main.fieldLabel("FULL NAME"), nameField);
        VBox af = new VBox(6, Main.fieldLabel("AGE"), ageField);
        VBox pb = new VBox(6, Main.fieldLabel("MEMBERSHIP PLAN"), planBox);

        Label feedback = new Label();
        feedback.setMinHeight(20);

        Button btn = Main.primaryButton("Save Member");
        btn.setPrefWidth(300);

        btn.setOnAction(e -> {
            try {
                String name = nameField.getText().trim();
                int age = Integer.parseInt(ageField.getText().trim());
                String plan = planBox.getValue();

                if (name.isEmpty() || plan == null) throw new Exception();
                if (age < 10 || age > 100) throw new NumberFormatException();

                Member m = new Member(name, age, plan);
                Gym.addMember(m);

                feedback.setText("✓  Member saved successfully");
                feedback.setStyle("-fx-font-size: 13px; -fx-text-fill: #44dd88;");
                nameField.clear();
                ageField.clear();
                planBox.setValue(null);
            } catch (NumberFormatException ex) {
                feedback.setText("✗  Enter a valid age (10–100)");
                feedback.setStyle("-fx-font-size: 13px; -fx-text-fill: " + Main.ACCENT_RED + ";");
            } catch (Exception ex) {
                feedback.setText("✗  Please fill all fields");
                feedback.setStyle("-fx-font-size: 13px; -fx-text-fill: " + Main.ACCENT_RED + ";");
            }
        });

        card.getChildren().addAll(icon, title, sub, sep, nf, af, pb, btn, feedback);

        StackPane.setAlignment(card, Pos.CENTER);
        root.getChildren().add(card);

        Scene scene = new Scene(root, 500, 520);
        stage.setTitle("Iron Peak — Register Member");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }
}
