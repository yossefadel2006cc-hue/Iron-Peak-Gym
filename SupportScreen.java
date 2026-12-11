import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class SupportScreen {

    private TextArea messageArea;
    private Label statusLabel;

    public void show() {
        Stage stage = new Stage();

        // Title
        Label title = new Label("SUPPORT / CONTACT");
        title.setStyle(
                "-fx-font-size: 22px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: " + Main.TEXT_PRIMARY + ";"
        );

        Label gymName = new Label("IRON PEAK GYM");
        gymName.setStyle("-fx-text-fill: " + Main.ACCENT_RED + "; -fx-font-size: 14px; -fx-font-weight: bold;");

        Label phone = new Label("Phone: +20 127 626 2908");
        Label email = new Label("Email: Ironpeak@gmail.com");
        Label address = new Label("Address: Alexandria, Egypt");

        phone.setStyle("-fx-text-fill: " + Main.TEXT_MUTED + ";");
        email.setStyle("-fx-text-fill: " + Main.TEXT_MUTED + ";");
        address.setStyle("-fx-text-fill: " + Main.TEXT_MUTED + ";");

        // Message box
        messageArea = new TextArea();
        messageArea.setPromptText("Write your message here...");
        messageArea.setWrapText(true);
        messageArea.setPrefHeight(150);
        messageArea.setStyle(
                "-fx-control-inner-background: " + Main.BG_CARD2 + ";" +
                        "-fx-text-fill: " + Main.TEXT_PRIMARY + ";" +
                        "-fx-prompt-text-fill: " + Main.TEXT_MUTED + ";" +
                        "-fx-highlight-fill: " + Main.ACCENT_ORANGE + ";" +
                        "-fx-highlight-text-fill: white;" +
                        "-fx-border-color: " + Main.BORDER_COLOR + ";" +
                        "-fx-border-width: 1px;" +
                        "-fx-border-radius: 10px;" +
                        "-fx-background-radius: 10px;" +
                        "-fx-font-size: 14px;"
        );

        // Status label
        statusLabel = new Label();
        statusLabel.setStyle("-fx-font-size: 12px;");

        // Button
        Button sendBtn = Main.primaryButton("Send Message");

        sendBtn.setOnAction(e -> handleSend());

        VBox layout = new VBox(12);
        layout.setPadding(new Insets(25));
        layout.setAlignment(Pos.TOP_CENTER);
        layout.setStyle("-fx-background-color: " + Main.BG_DARK + ";");

        layout.getChildren().addAll(
                title,
                gymName,
                phone,
                email,
                address,
                messageArea,
                sendBtn,
                statusLabel
        );

        Scene scene = new Scene(layout, 420, 520);
        stage.setTitle("Support / Contact");
        stage.setScene(scene);
        stage.show();
    }

    private void handleSend() {
        String msg = messageArea.getText();

        if (msg == null || msg.trim().isEmpty()) {
            statusLabel.setText("Invalid message, Please write something before sending.");
            statusLabel.setStyle("-fx-text-fill: #ff4d4d; -fx-font-weight: bold;");
        } else {
            statusLabel.setText("Message sent successfully ");
            statusLabel.setStyle("-fx-text-fill: #00c853; -fx-font-weight: bold;");
            messageArea.clear();
        }
    }
}