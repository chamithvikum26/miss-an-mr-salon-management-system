package lk.ijse.mamsproject1.controller;

import lk.ijse.mamsproject1.dao.BranchDAO;
import lk.ijse.mamsproject1.model.branch;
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

public class branchController extends BaseController implements Initializable {

    @FXML private TextField txtBranchId;
    @FXML private TextField txtName;
    @FXML private TextField txtLocation;
    @FXML private TextField txtPhone;
    @FXML private TableView<branch> table;
    @FXML private TableColumn<branch, Object> colBranchId;
    @FXML private TableColumn<branch, Object> colName;
    @FXML private TableColumn<branch, Object> colLocation;
    @FXML private TableColumn<branch, Object> colPhone;

    private final BranchDAO dao = new BranchDAO();

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        colBranchId.setCellValueFactory(new PropertyValueFactory<>("branchId"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colLocation.setCellValueFactory(new PropertyValueFactory<>("location"));
        colPhone.setCellValueFactory(new PropertyValueFactory<>("phone"));
        table.getSelectionModel().selectedItemProperty().addListener((obs, old, sel) -> {
            if (sel != null) {
                txtBranchId.setText(String.valueOf(sel.getBranchId()));
                txtName.setText(String.valueOf(sel.getName()));
                txtLocation.setText(String.valueOf(sel.getLocation()));
                txtPhone.setText(String.valueOf(sel.getPhone()));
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

    private branch readForm(boolean withId) {
        branch o = new branch();
        o.setBranchId(req(txtBranchId.getText(), "branch ID"));
        o.setName(req(txtName.getText(), "name"));
        o.setLocation(req(txtLocation.getText(), "location"));
        o.setPhone(req(txtPhone.getText(), "phone"));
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
                error("No record found with that branch ID");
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
            String id = req(txtBranchId.getText(), "branch ID");
            if (!confirm("Delete this record?")) {
                return;
            }
            if (dao.delete(id)) {
                onReset(null);
                loadTable();
            } else {
                error("No record found with that branch ID");
            }
        } catch (IllegalArgumentException ex) {
            error(ex.getMessage());
        } catch (SQLException ex) {
            error("Delete failed (it may be used by other records): " + ex.getMessage());
        }
    }

    @FXML
    void onReset(ActionEvent event) {
        txtBranchId.clear();
        txtName.clear();
        txtLocation.clear();
        txtPhone.clear();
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
