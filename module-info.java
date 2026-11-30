module ec.edu.espol.deberfx {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.base;

    opens ec.edu.espol.deberfx to javafx.fxml;
    exports ec.edu.espol.deberfx;
}
