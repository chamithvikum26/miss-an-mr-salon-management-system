package lk.ijse.mamsproject1.controller;

import lk.ijse.mamsproject1.dao.EmployeeDAO;
import lk.ijse.mamsproject1.model.employee;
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

public class employeeController extends BaseController implements Initializable {

    @FXML private TextField txtEmployeeId;
    @FXML private TextField txtBranchId;
    @FXML private TextField txtName;
    @FXML private TextField txtJobRole;
    @FXML private TextField txtPhone;
    @FXML private TextField txtDate;
    @FXML private TableView<employee> table;
    @FXML private TableColumn<employee, Object> colEmployeeId;
    @FXML private TableColumn<employee, Object> colBranchId;
    @FXML private TableColumn<employee, Object> colName;
    @FXML private TableColumn<employee, Object> colJobRole;
    @FXML private TableColumn<employee, Object> colPhone;
    @FXML private TableColumn<employee, Object> colDate;

    private final EmployeeDAO dao = new EmployeeDAO();

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        colEmployeeId.setCellValueFactory(new PropertyValueFactory<>("employeeId"));
        colBranchId.setCellValueFactory(new PropertyValueFactory<>("branchId"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colJobRole.setCellValueFactory(new PropertyValueFactory<>("jobRole"));
        colPhone.setCellValueFactory(new PropertyValueFactory<>("phone"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("date"));
        table.getSelectionModel().selectedItemProperty().addListener((obs, old, sel) -> {
            if (sel != null) {
                txtEmployeeId.setText(String.valueOf(sel.getEmployeeId()));
                txtBranchId.setText(String.valueOf(sel.getBranchId()));
                txtName.setText(String.valueOf(sel.getName()));
                txtJobRole.setText(String.valueOf(sel.getJobRole()));
                txtPhone.setText(String.valueOf(sel.getPhone()));
                txtDate.setText(String.valueOf(sel.getDate()));
            }
        });
        txtEmployeeId.setPromptText("auto");
        loadTable();
    }

    private void loadTable() {
        try {
            table.setItems(FXCollections.observableArrayList(dao.getAll()));
        } catch (SQLException ex) {
            error("Could not load data: " + ex.getMessage());
        }
    }

    private employee readForm(boolean withId) {
        employee o = new employee();
        if (withId) {
            o.setEmployeeId(toInt(req(txtEmployeeId.getText(), "employee ID"), "employee ID"));
        }
        o.setBranchId(req(txtBranchId.getText(), "branch ID"));
        o.setName(req(txtName.getText(), "name"));
        o.setJobRole(req(txtJobRole.getText(), "job role"));
        o.setPhone(req(txtPhone.getText(), "phone"));
        o.setDate(req(txtDate.getText(), "date"));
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
                error("No record found with that employee ID");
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
            int id = toInt(req(txtEmployeeId.getText(), "employee ID"), "employee ID");
            if (!confirm("Delete this record?")) {
                return;
            }
            if (dao.delete(id)) {
                onReset(null);
                loadTable();
            } else {
                error("No record found with that employee ID");
            }
        } catch (IllegalArgumentException ex) {
            error(ex.getMessage());
        } catch (SQLException ex) {
            error("Delete failed (it may be used by other records): " + ex.getMessage());
        }
    }

    @FXML
    void onReset(ActionEvent event) {
        txtEmployeeId.clear();
        txtBranchId.clear();
        txtName.clear();
        txtJobRole.clear();
        txtPhone.clear();
        txtDate.clear();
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
