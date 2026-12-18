package lk.ijse.mamsproject1.controller;

import lk.ijse.mamsproject1.dao.RoleDAO;
import lk.ijse.mamsproject1.model.role;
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

public class roleController extends BaseController implements Initializable {

    @FXML private TextField txtRoleId;
    @FXML private TextField txtRoleName;
    @FXML private TableView<role> table;
    @FXML private TableColumn<role, Object> colRoleId;
    @FXML private TableColumn<role, Object> colRoleName;

    private final RoleDAO dao = new RoleDAO();

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        colRoleId.setCellValueFactory(new PropertyValueFactory<>("roleId"));
        colRoleName.setCellValueFactory(new PropertyValueFactory<>("roleName"));
        table.getSelectionModel().selectedItemProperty().addListener((obs, old, sel) -> {
            if (sel != null) {
                txtRoleId.setText(String.valueOf(sel.getRoleId()));
                txtRoleName.setText(String.valueOf(sel.getRoleName()));
            }
        });
        loadTable();
    }

    private void loadTable() {
        try {
            table.setItems(FXCollections.observableArrayList(dao.getAll()));
        } catch (SQLException ex) {
            error("Could not load data: " + ex.getMessage());
        }
    }

    private role readForm(boolean withId) {
        role o = new role();
        o.setRoleId(req(txtRoleId.getText(), "role ID"));
        o.setRoleName(req(txtRoleName.getText(), "role name"));
        return o;
    }

    @FXML
    void onSave(ActionEvent event) {
        try {
            dao.save(readForm(true));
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
                error("No record found with that role ID");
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
            String id = req(txtRoleId.getText(), "role ID");
            if (!confirm("Delete this record?")) {
                return;
            }
            if (dao.delete(id)) {
                onReset(null);
                loadTable();
            } else {
                error("No record found with that role ID");
            }
        } catch (IllegalArgumentException ex) {
            error(ex.getMessage());
        } catch (SQLException ex) {
            error("Delete failed (it may be used by other records): " + ex.getMessage());
        }
    }

    @FXML
    void onReset(ActionEvent event) {
        txtRoleId.clear();
        txtRoleName.clear();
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