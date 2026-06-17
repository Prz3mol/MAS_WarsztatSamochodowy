module org.example.maswarsztatsamochodowy {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.maswarsztatsamochodowy to javafx.fxml;
    exports org.example.maswarsztatsamochodowy;


    exports org.example.maswarsztatsamochodowy.Model;
    opens org.example.maswarsztatsamochodowy.Model to javafx.base;
    exports org.example.maswarsztatsamochodowy.Controller;
    opens org.example.maswarsztatsamochodowy.Controller to javafx.fxml;
    exports org.example.maswarsztatsamochodowy.Service;
    opens org.example.maswarsztatsamochodowy.Service to javafx.fxml;
}