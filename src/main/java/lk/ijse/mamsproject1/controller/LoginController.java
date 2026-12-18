package lk.ijse.mamsproject1.controller;

import lk.ijse.mamsproject1.app.Navigator;
import lk.ijse.mamsproject1.dao.LoginDAO;
import java.sql.SQLException;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginController extends BaseController {

    @FXML private TextField txtUsername;
    @FXML private PasswordField txtPassword;
    @FXML private Label lblMessage;

    private final LoginDAO dao = new LoginDAO();

    @FXML
    void onLogin(ActionEvent event) {
        String user = txtUsername.getText().trim();
        String pass = txtPassword.getText();
        if (user.isEmpty() || pass.isEmpty()) {
            lblMessage.setText("Enter username and password");
            return;
        }
        try {
            if (dao.login(user, pass)) {
                Navigator.goTo("Home.fxml");
            } else {
                lblMessage.setText("Invalid username or password");
            }
        } catch (SQLException ex) {
            lblMessage.setText("Database error: " + ex.getMessage());
        }
    }
}
