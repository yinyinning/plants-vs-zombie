module com.pvz.plantsvszombies {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.pvz.plantsvszombies to javafx.fxml;
    exports com.pvz.plantsvszombies;
}