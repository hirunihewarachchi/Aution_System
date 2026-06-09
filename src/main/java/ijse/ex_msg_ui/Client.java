package ijse.ex_msg_ui;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.Socket;

public class ClientController {
    @FXML
    private TextArea viewTextClient;

    @FXML
    private TextField sendTextClient;

    private Socket socket;
    private DataInputStream in;
    private DataOutputStream out;

    private String username = "User" + (int)(Math.random()*1000);

    public void initialize() {
        new Thread(() -> {
            try {
                socket = new Socket("127.0.0.1", 4000);

                in = new DataInputStream(socket.getInputStream());
                out = new DataOutputStream(socket.getOutputStream());

                while (true) {
                    String msg = in.readUTF();

                    Platform.runLater(() ->
                            viewTextClient.appendText(msg + "\n")
                    );
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        }).start();
    }

    @FXML
    public void sendMessage() {
        try {
            String msg = username + ": " + sendTextClient.getText();
            out.writeUTF(msg);
            out.flush();
            sendTextClient.clear();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
