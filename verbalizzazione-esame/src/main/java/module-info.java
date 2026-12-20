module verbalizzazione {
    requires javafx.controls;
    requires javafx.fxml;

    // FXMLLoader istanzia i controller grafici e ne riempie i campi @FXML (riflessione)
    opens verbalizzazione.view.gui to javafx.fxml;
    // Application.launch deve poter istanziare CoordinatorGUI
    exports verbalizzazione.view.gui to javafx.graphics;
}
