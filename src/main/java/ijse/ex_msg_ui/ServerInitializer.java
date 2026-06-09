package ijse.ex_msg_ui;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    @FXML
    private TextArea textArea;

    @FXML
    private TextField textField;

    Socket localSocket;
    DataOutputStream dataOutputStream;
    ServerSocket serverSocket;
    DataInputStream dataInputStream;
    String msg ="";

    @FXML
    void sendButton(ActionEvent event) throws IOException {
        dataOutputStream = new DataOutputStream(localSocket.getOutputStream());
        dataOutputStream.writeUTF(textField.getText());
        dataOutputStream.flush();
    }

    public void initialize(){
        new Thread(()->{
            try {
                serverSocket = new ServerSocket(4000);
                textArea.appendText("Server started\n");
                localSocket = serverSocket.accept();
                textArea.appendText("Client connected\n");
                dataInputStream = new DataInputStream(localSocket.getInputStream());
                msg =dataInputStream.readUTF();
                textArea.appendText("client:"+msg+"\n");

            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }).start();
    }
}
