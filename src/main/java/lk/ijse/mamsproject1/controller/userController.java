package lk.ijse.mamsproject1.controller;

import lk.ijse.mamsproject1.dao.UserDAO;
import lk.ijse.mamsproject1.model.user;
import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class userController extends BaseController implements Initializable {

    @FXML private TextField txtUserId;
    @FXML private TextField txtRoleId;
    @FXML private TextField txtBranchId;
    @FXML private TextField txtUsername;
    @FXML private TextField txtPasswordHash;
    @FXML private TableView<user> table;
    @FXML private TableColumn<user, Object> colUserId;
    @FXML private TableColumn<user, Object> colRoleId;
    @FXML private TableColumn<user, Object> colBranchId;
    @FXML private TableColumn<user, Object> colUsername;
    @FXML private TableColumn<user, Object> colPasswordHash;

    private final UserDAO dao = new UserDAO();

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        colUserId.setCellValueFactory(new PropertyValueFactory<>("userId"));
        colRoleId.setCellValueFactory(new PropertyValueFactory<>("roleId"));
        colBranchId.setCellValueFactory(new PropertyValueFactory<>("branchId"));
        colUsername.setCellValueFactory(new PropertyValueFactory<>("username"));
        colPasswordHash.setCellValueFactory(new PropertyValueFactory<>("passwordHash"));
        table.getSelectionModel().selectedItemProperty().addListener((obs, old, sel) -> {
            if (sel != null) {
                txtUserId.setText(String.valueOf(sel.getUserId()));
                txtRoleId.setText(String.valueOf(sel.getRoleId()));
                txtBranchId.setText(String.valueOf(sel.getBranchId()));
                txtUsername.setText(String.valueOf(sel.getUsername()));
                txtPasswordHash.setText(String.valueOf(sel.getPasswordHash()));
            }
        });
        txtUserId.setPromptText("auto");
        loadTable();
    }

    private void loadTable() {
        try {
            table.setItems(FXCollections.observableArrayList(dao.getAll()));
        } catch (SQLException ex) {
            error("Could not load data: " + ex.getMessage());
        }
    }

    private user readForm(boolean withId) {
        user o = new user();
        if (withId) {
            o.setUserId(toInt(req(txtUserId.getText(), "user ID"), "user ID"));
        }
        o.setRoleId(req(txtRoleId.getText(), "role ID"));
        o.setBranchId(req(txtBranchId.getText(), "branch ID"));
        o.setUsername(req(txtUsername.getText(), "user name"));
        o.setPasswordHash(req(txtPasswordHash.getText(), "password hash"));
        return o;
    }

    @FXML
    void onSave(ActionEvent event) {
        try {
            dao.save(readForm(false));
            info("Saved successfully");
            onReset(null);
            loadTable();
        } catch (IllegalArgumentException ex) {
            error(ex.getMessage());
        } catch (SQLException ex) {
            error("Save failed: " + ex.getMessage());
        }
    }

    @FXML
    void onUpdate(ActionEvent event) {
        try {
            if (dao.update(readForm(true))) {
                info("Updated successfully");
                onReset(null);
                loadTable();
            } else {
                error("No record found with that user ID");
            }
        } catch (IllegalArgumentException ex) {
            error(ex.getMessage());
        } catch (SQLException ex) {
            error("Update failed: " + ex.getMessage());
        }
    }

    @FXML
    void onDelete(ActionEvent event) {
        try {
            int id = toInt(req(txtUserId.getText(), "user ID"), "user ID");
            if (!confirm("Delete this record?")) {
                return;
            }
            if (dao.delete(id)) {
                onReset(null);
                loadTable();
            } else {
                error("No record found with that user ID");
            }
        } catch (IllegalArgumentException ex) {
            error(ex.getMessage());
        } catch (SQLException ex) {
            error("Delete failed (it may be used by other records): " + ex.getMessage());
        }
    }

    @FXML
    void onReset(ActionEvent event) {
        txtUserId.clear();
        txtRoleId.clear();
        txtBranchId.clear();
        txtUsername.clear();
        txtPasswordHash.clear();
        table.getSelectionModel().clearSelection();
    }

    @FXML
    void onPrint(ActionEvent event) {
        javafx.print.PrinterJob job = javafx.print.PrinterJob.createPrinterJob();
        if (job != null && job.showPrintDialog(table.getScene().getWindow())) {
            if (job.printPage(table)) {
                job.endJob();
            }
        }
    }
}