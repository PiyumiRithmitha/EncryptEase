module com.app.crypto {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens com.app.crypto to javafx.fxml;
    exports com.app.crypto;
}