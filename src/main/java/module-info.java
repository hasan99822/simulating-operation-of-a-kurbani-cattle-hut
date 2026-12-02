module com.example.simulatingoperationofakurbanicattlehut {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.simulatingoperationofakurbanicattlehut to javafx.fxml;
    opens com.example.simulatingoperationofakurbanicattlehut.controller to javafx.fxml;
    opens com.example.simulatingoperationofakurbanicattlehut.model to javafx.base;

    exports com.example.simulatingoperationofakurbanicattlehut;
}