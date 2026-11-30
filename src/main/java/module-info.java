module cl.duoc.examen {
    requires javafx.controls;
    requires javafx.fxml;
    requires com.google.gson;


    opens cl.duoc.examen to javafx.fxml;
    exports cl.duoc.examen;
}