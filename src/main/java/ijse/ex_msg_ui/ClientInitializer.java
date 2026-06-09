package ijse.ex_msg_ui;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;

public class Client {
    @FXML
    private TextArea textArea;

    @FXML
    private TextField textField;

    Socket remortSocket;
    DataOutputStream dataOutputStream;
    String msg="";
    DataInputStream dataInputStream;

    @FXML
    void sendButton(ActionEvent event) throws IOException {
        dataOutputStream = new DataOutputStream(remortSocket.getOutputStream());
        dataOutputStream.writeUTF(textField.getText());
        dataOutputStream.flush();

    }
    public void initialize(){
        new Thread(()->{
            try {
                remortSocket = new Socket("127.0.0.1",4000);
                dataInputStream = new DataInputStream(remortSocket.getInputStream());
                while (true){
                    msg = dataInputStream.readUTF();
                    textArea.appendText("server: "+ msg +"\n");
                }

            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }).start();
    }
}
