package ijse.ex_msg_ui;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

public class ServerController {

    @FXML
    private TextArea viewTextServer;

    @FXML
    private TextField sendTextServer;

    private ServerSocket serverSocket;

    private static List<ClientHandler> clients = new ArrayList<>();

    public void initialize() {
        new Thread(() -> {
            try {
                serverSocket = new ServerSocket(4000);

                Platform.runLater(() ->
                        viewTextServer.appendText("Server started...\n")
                );

                while (true) {
                    Socket socket = serverSocket.accept();

                    ClientHandler handler = new ClientHandler(socket);
                    clients.add(handler);
                    handler.start();

                    Platform.runLater(() ->
                            viewTextServer.appendText("Client connected\n")
                    );
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        }).start();
    }

    @FXML
    public void sendMessage() {
        String msg = "Server: " + sendTextServer.getText();
        broadcast(msg);
        sendTextServer.clear();
    }

    private static void broadcast(String message) {
        for (ClientHandler client : clients) {
            client.sendMessage(message);
        }
    }

    class ClientHandler extends Thread {
        private Socket socket;
        private DataInputStream in;
        private DataOutputStream out;

        public ClientHandler(Socket socket) {
            try {
                this.socket = socket;
                this.in = new DataInputStream(socket.getInputStream());
                this.out = new DataOutputStream(socket.getOutputStream());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        public void run() {
            try {
                String msg;
                while (true) {
                    msg = in.readUTF();

                    String finalMsg = msg;
                    Platform.runLater(() ->
                            viewTextServer.appendText(finalMsg + "\n")
                    );

                    broadcast(finalMsg);
                }
            } catch (Exception e) {
                clients.remove(this);
            }
        }

        public void sendMessage(String msg) {
            try {
                out.writeUTF(msg);
                out.flush();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}