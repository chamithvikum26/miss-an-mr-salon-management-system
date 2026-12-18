package lk.ijse.mamsproject1.controller;

import lk.ijse.mamsproject1.app.Navigator;
import lk.resources.reports.ReportUtil;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;
import javafx.application.Platform;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;

public abstract class BaseController {

    /** Sidebar buttons. Each one passes its target view through userData in the FXML. */
    public void navigate(ActionEvent event) {
        Object src = event.getSource();
        if (src instanceof javafx.scene.Node node && node.getUserData() != null) {
            Navigator.goTo(node.getUserData().toString());
        }
    }

    /** Logout button in the page header: returns to the login screen. */
    @FXML
    public void onLogout(ActionEvent event) {
        Navigator.goTo("Login.fxml");
    }

    protected void info(String msg) {
        new Alert(Alert.AlertType.INFORMATION, msg).showAndWait();
    }

    protected void error(String msg) {
        new Alert(Alert.AlertType.ERROR, msg).showAndWait();
    }

    protected boolean confirm(String msg) {
        return new Alert(Alert.AlertType.CONFIRMATION, msg, ButtonType.YES, ButtonType.NO)
                .showAndWait().filter(b -> b == ButtonType.YES).isPresent();
    }

    protected static int toInt(String s, String field) {
        try {
            return Integer.parseInt(s.trim());
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException(field + " must be a whole number");
        }
    }

    protected static double toDouble(String s, String field) {
        try {
            return Double.parseDouble(s.trim());
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException(field + " must be a number");
        }
    }

    protected static String req(String s, String field) {
        if (s == null || s.trim().isEmpty()) {
            throw new IllegalArgumentException(field + " is required");
        }
        return s.trim();
    }

    /**
     * Opens a Jasper report in its own window. Compiling and filling can take a second or two,
     * so it runs off the JavaFX thread. GENERATED_ON is added to the parameters automatically.
     */
    protected void showReport(String jrxmlPath, String title, Map<String, Object> params) {
        params.putIfAbsent("GENERATED_ON",
                LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")));
        Thread t = new Thread(() -> {
            try {
                ReportUtil.show(jrxmlPath, title, params);
            } catch (Exception ex) {
                Platform.runLater(() -> error("Could not generate report: " + ex.getMessage()));
            }
        });
        t.setDaemon(true);
        t.start();
    }
}
