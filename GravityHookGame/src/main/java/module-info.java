module GravityHook {
    requires javafx.fxml;
    requires javafx.graphics;
    requires javafx.controls;
    opens lab to javafx.fxml;
    exports lab;
    exports lab.Controllers;
    opens lab.Controllers to javafx.fxml;
    exports lab.Entity;
    opens lab.Entity to javafx.fxml;

}
