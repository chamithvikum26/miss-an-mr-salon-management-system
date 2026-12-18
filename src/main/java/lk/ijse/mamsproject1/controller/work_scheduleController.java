package lk.ijse.mamsproject1.controller;

import lk.ijse.mamsproject1.dao.Work_scheduleDAO;
import lk.ijse.mamsproject1.model.work_schedule;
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

public class work_scheduleController extends BaseController implements Initializable {

    @FXML private TextField txtScheduleId;
    @FXML private TextField txtEmployeeId;
    @FXML private TextField txtStartTime;
    @FXML private TextField txtEndTime;
    @FXML private TableView<work_schedule> table;
    @FXML private TableColumn<work_schedule, Object> colScheduleId;
    @FXML private TableColumn<work_schedule, Object> colEmployeeId;
    @FXML private TableColumn<work_schedule, Object> colStartTime;
    @FXML private TableColumn<work_schedule, Object> colEndTime;

    private final Work_scheduleDAO dao = new Work_scheduleDAO();

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        colScheduleId.setCellValueFactory(new PropertyValueFactory<>("scheduleId"));
        colEmployeeId.setCellValueFactory(new PropertyValueFactory<>("employeeId"));
        colStartTime.setCellValueFactory(new PropertyValueFactory<>("startTime"));
        colEndTime.setCellValueFactory(new PropertyValueFactory<>("endTime"));
        table.getSelectionModel().selectedItemProperty().addListener((obs, old, sel) -> {
            if (sel != null) {
                txtScheduleId.setText(String.valueOf(sel.getScheduleId()));
                txtEmployeeId.setText(String.valueOf(sel.getEmployeeId()));
                txtStartTime.setText(String.valueOf(sel.getStartTime()));
                txtEndTime.setText(String.valueOf(sel.getEndTime()));
            }
        });
        txtScheduleId.setPromptText("auto");
        loadTable();
    }

    private void loadTable() {
        try {
            table.setItems(FXCollections.observableArrayList(dao.getAll()));
        } catch (SQLException ex) {
            error("Could not load data: " + ex.getMessage());
        }
    }

    private work_schedule readForm(boolean withId) {
        work_schedule o = new work_schedule();
        if (withId) {
            o.setScheduleId(toInt(req(txtScheduleId.getText(), "schedule ID"), "schedule ID"));
        }
        o.setEmployeeId(toInt(req(txtEmployeeId.getText(), "employee ID"), "employee ID"));
        o.setStartTime(req(txtStartTime.getText(), "start time"));
        o.setEndTime(req(txtEndTime.getText(), "end time"));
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
                error("No record found with that schedule ID");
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
            int id = toInt(req(txtScheduleId.getText(), "schedule ID"), "schedule ID");
            if (!confirm("Delete this record?")) {
                return;
            }
            if (dao.delete(id)) {
                onReset(null);
                loadTable();
            } else {
                error("No record found with that schedule ID");
            }
        } catch (IllegalArgumentException ex) {
            error(ex.getMessage());
        } catch (SQLException ex) {
            error("Delete failed (it may be used by other records): " + ex.getMessage());
        }
    }

    @FXML
    void onReset(ActionEvent event) {
        txtScheduleId.clear();
        txtEmployeeId.clear();
        txtStartTime.clear();
        txtEndTime.clear();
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
