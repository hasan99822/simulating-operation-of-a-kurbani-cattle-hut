module com.example.simulatingoperationofakurbanicattlehut {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.simulatingoperationofakurbanicattlehut to javafx.fxml;
    exports com.example.simulatingoperationofakurbanicattlehut;
}