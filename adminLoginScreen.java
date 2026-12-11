import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class adminLoginScreen {

    public void show() {
        Stage stage = new Stage();

        StackPane root = new StackPane();
        root.setStyle("-fx-background-color: " + Main.BG_DARK + ";");

        VBox card = Main.card(18);
        card.setAlignment(Pos.CENTER_LEFT);
        card.setMaxWidth(360);

        // Header
        Label icon = new Label("🔐");
        icon.setStyle("-fx-font-size: 32px;");

        Label title = Main.screenTitle("Admin Login");
        Label sub = new Label("Staff access only");
        sub.setStyle("-fx-font-size: 13px; -fx-text-fill: " + Main.TEXT_MUTED + ";");

        Pane sep = new Pane();
        sep.setPrefHeight(1);
        sep.setPrefWidth(280);
        sep.setStyle("-fx-background-color: " + Main.BORDER_COLOR + ";");

        // Fields
        TextField userField = Main.styledField("Enter username");
        PasswordField passField = Main.styledPassword("Enter password");

        VBox uf = new VBox(6, Main.fieldLabel("USERNAME"), userField);
        VBox pf = new VBox(6, Main.fieldLabel("PASSWORD"), passField);

        Label feedback = new Label();
        feedback.setStyle("-fx-font-size: 13px;");
        feedback.setMinHeight(20);

        Button btn = Main.primaryButton("Sign In →");
        btn.setPrefWidth(280);

        btn.setOnAction(e -> {
            if (userField.getText().equals("admin") && passField.getText().equals("123")) {
                feedback.setText("✓  Access granted");
                feedback.setStyle("-fx-font-size: 13px; -fx-text-fill: #44dd88;");
                stage.close();
                new MembersDashboard().show();
            } else {
                feedback.setText("✗  Invalid credentials");
                feedback.setStyle("-fx-font-size: 13px; -fx-text-fill: " + Main.ACCENT_RED + ";");
                passField.clear();
            }
        });

        card.getChildren().addAll(icon, title, sub, sep, uf, pf, btn, feedback);

        StackPane.setAlignment(card, Pos.CENTER);
        root.getChildren().add(card);

        Scene scene = new Scene(root, 460, 440);
        stage.setTitle("Iron Peak — Admin Login");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }
}
