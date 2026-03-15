module com.example.restaurantpos {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.example.restaurantpos to javafx.fxml;
    exports com.example.restaurantpos;
}