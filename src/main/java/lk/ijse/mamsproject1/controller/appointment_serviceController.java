package lk.ijse.mamsproject1.controller;

import lk.ijse.mamsproject1.dao.Appointment_serviceDAO;
import lk.ijse.mamsproject1.model.appointment_service;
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

public class appointment_serviceController extends BaseController implements Initializable {

    @FXML private TextField txtAppointmentId;
    @FXML private TextField txtServiceId;
    @FXML private TableView<appointment_service> table;
    @FXML private TableColumn<appointment_service, Object> colAppointmentId;
    @FXML private TableColumn<appointment_service, Object> colServiceId;

    private final Appointment_serviceDAO dao = new Appointment_serviceDAO();

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        colAppointmentId.setCellValueFactory(new PropertyValueFactory<>("appointmentId"));
        colServiceId.setCellValueFactory(new PropertyValueFactory<>("serviceId"));
        table.getSelectionModel().selectedItemProperty().addListener((obs, old, sel) -> {
            if (sel != null) {
                txtAppointmentId.setText(String.valueOf(sel.getAppointmentId()));
                txtServiceId.setText(String.valueOf(sel.getServiceId()));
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

    private appointment_service readForm(boolean withId) {
        appointment_service o = new appointment_service();
        o.setAppointmentId(toInt(req(txtAppointmentId.getText(), "appointment ID"), "appointment ID"));
        o.setServiceId(toInt(req(txtServiceId.getText(), "service ID"), "service ID"));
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
        appointment_service selected = table.getSelectionModel().getSelectedItem();
        if (selected == null) {
            error("Select a row in the table first, then change its values and press update");
            return;
        }
        try {
            if (dao.update(selected, readForm(true))) {
                info("Updated successfully");
                onReset(null);
                loadTable();
            }
        } catch (IllegalArgumentException ex) {
            error(ex.getMessage());
        } catch (SQLException ex) {
            error("Update failed: " + ex.getMessage());
        }
    }

    @FXML
    void onDelete(ActionEvent event) {
        appointment_service selected = table.getSelectionModel().getSelectedItem();
        if (selected == null) {
            error("Select a row to delete");
            return;
        }
        if (!confirm("Delete the selected record?")) {
            return;
        }
        try {
            dao.delete(selected);
            onReset(null);
            loadTable();
        } catch (SQLException ex) {
            error("Delete failed: " + ex.getMessage());
        }
    }

    @FXML
    void onReset(ActionEvent event) {
        txtAppointmentId.clear();
        txtServiceId.clear();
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
