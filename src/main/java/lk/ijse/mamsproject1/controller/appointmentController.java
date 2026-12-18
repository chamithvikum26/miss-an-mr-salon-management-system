package lk.ijse.mamsproject1.controller;

import lk.ijse.mamsproject1.dao.AppointmentDAO;
import lk.ijse.mamsproject1.model.appointment;
import java.net.URL;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class appointmentController extends BaseController implements Initializable {

    @FXML private TextField txtAppointmentId;
    @FXML private TextField txtCustomerId;
    @FXML private TextField txtBranchId;
    @FXML private TextField txtEmployee;
    @FXML private TextField txtDate;
    @FXML private TextField txtTime;
    @FXML private TextField txtStatus;
    @FXML private TableView<appointment> table;
    @FXML private TableColumn<appointment, Object> colAppointmentId;
    @FXML private TableColumn<appointment, Object> colCustomerId;
    @FXML private TableColumn<appointment, Object> colBranchId;
    @FXML private TableColumn<appointment, Object> colEmployee;
    @FXML private TableColumn<appointment, Object> colDate;
    @FXML private TableColumn<appointment, Object> colTime;
    @FXML private TableColumn<appointment, Object> colStatus;

    private final AppointmentDAO dao = new AppointmentDAO();

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        colAppointmentId.setCellValueFactory(new PropertyValueFactory<>("appointmentId"));
        colCustomerId.setCellValueFactory(new PropertyValueFactory<>("customerId"));
        colBranchId.setCellValueFactory(new PropertyValueFactory<>("branchId"));
        colEmployee.setCellValueFactory(new PropertyValueFactory<>("employee"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("date"));
        colTime.setCellValueFactory(new PropertyValueFactory<>("time"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        table.getSelectionModel().selectedItemProperty().addListener((obs, old, sel) -> {
            if (sel != null) {
                txtAppointmentId.setText(String.valueOf(sel.getAppointmentId()));
                txtCustomerId.setText(String.valueOf(sel.getCustomerId()));
                txtBranchId.setText(String.valueOf(sel.getBranchId()));
                txtEmployee.setText(String.valueOf(sel.getEmployee()));
                txtDate.setText(String.valueOf(sel.getDate()));
                txtTime.setText(String.valueOf(sel.getTime()));
                txtStatus.setText(String.valueOf(sel.getStatus()));
            }
        });
        txtAppointmentId.setPromptText("auto");
        loadTable();
    }

    private void loadTable() {
        try {
            table.setItems(FXCollections.observableArrayList(dao.getAll()));
        } catch (SQLException ex) {
            error("Could not load data: " + ex.getMessage());
        }
    }

    private appointment readForm(boolean withId) {
        appointment o = new appointment();
        if (withId) {
            o.setAppointmentId(toInt(req(txtAppointmentId.getText(), "appointment ID"), "appointment ID"));
        }
        o.setCustomerId(req(txtCustomerId.getText(), "customer ID"));
        o.setBranchId(req(txtBranchId.getText(), "branch ID"));
        o.setEmployee(toInt(req(txtEmployee.getText(), "employee"), "employee"));
        o.setDate(req(txtDate.getText(), "date"));
        o.setTime(req(txtTime.getText(), "time"));
        o.setStatus(req(txtStatus.getText(), "status"));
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
                error("No record found with that appointment ID");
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
            int id = toInt(req(txtAppointmentId.getText(), "appointment ID"), "appointment ID");
            if (!confirm("Delete this record?")) {
                return;
            }
            if (dao.delete(id)) {
                onReset(null);
                loadTable();
            } else {
                error("No record found with that appointment ID");
            }
        } catch (IllegalArgumentException ex) {
            error(ex.getMessage());
        } catch (SQLException ex) {
            error("Delete failed (it may be used by other records): " + ex.getMessage());
        }
    }

    @FXML
    void onReset(ActionEvent event) {
        txtAppointmentId.clear();
        txtCustomerId.clear();
        txtBranchId.clear();
        txtEmployee.clear();
        txtDate.clear();
        txtTime.clear();
        txtStatus.clear();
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

    @FXML
    void onReport(ActionEvent event) {
        showReport("/lk/resources/reports/appointment_report.jrxml", "Appointment Report", new HashMap<>());
    }
}
