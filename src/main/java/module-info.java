module com.example.w11l1 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens com.example.w11l1 to javafx.fxml;
    exports com.example.w11l1;
}