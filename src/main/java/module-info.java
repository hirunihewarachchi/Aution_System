module ijse.ex_msg_ui {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;

    opens ijse.ex_msg_ui to javafx.fxml;
    exports ijse.ex_msg_ui;
}