module lk.ijse.demo {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;
    requires javafx.graphics;
    requires javafx.base;


    opens lk.ijse.demo to javafx.fxml;
    exports lk.ijse.demo;
    exports lk.ijse.demo.Controller;
    opens lk.ijse.demo.Controller to javafx.fxml;
}

