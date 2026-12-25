module pe.edu.upeu.controlgastos {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens pe.edu.upeu.controlgastos to javafx.fxml;
    exports pe.edu.upeu.controlgastos;
}