package lk.ijse.mamsproject1.controller;

import lk.ijse.mamsproject1.dao.Service_categoryDAO;
import lk.ijse.mamsproject1.model.service_category;
import java.net.URL;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;
import javafx.application.Platform;
import lk.resources.reports.ReportUtil;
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

public class service_categoryController extends BaseController implements Initializable {

    @FXML private TextField txtCategoryId;
    @FXML private TextField txtName;
    @FXML private TableView<service_category> table;
    @FXML private TableColumn<service_category, Object> colCategoryId;
    @FXML private TableColumn<service_category, Object> colName;

    private final Service_categoryDAO dao = new Service_categoryDAO();

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        colCategoryId.setCellValueFactory(new PropertyValueFactory<>("categoryId"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        table.getSelectionModel().selectedItemProperty().addListener((obs, old, sel) -> {
            if (sel != null) {
                txtCategoryId.setText(String.valueOf(sel.getCategoryId()));
                txtName.setText(String.valueOf(sel.getName()));
            }
        });
        txtCategoryId.setPromptText("auto");
        loadTable();
    }

    private void loadTable() {
        try {
            table.setItems(FXCollections.observableArrayList(dao.getAll()));
        } catch (SQLException ex) {
            error("Could not load data: " + ex.getMessage());
        }
    }

    private service_category readForm(boolean withId) {
        service_category o = new service_category();
        if (withId) {
            o.setCategoryId(toInt(req(txtCategoryId.getText(), "category ID"), "category ID"));
        }
        o.setName(req(txtName.getText(), "name"));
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
                error("No record found with that category ID");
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
            int id = toInt(req(txtCategoryId.getText(), "category ID"), "category ID");
            if (!confirm("Delete this record?")) {
                return;
            }
            if (dao.delete(id)) {
                onReset(null);
                loadTable();
            } else {
                error("No record found with that category ID");
            }
        } catch (IllegalArgumentException ex) {
            error(ex.getMessage());
        } catch (SQLException ex) {
            error("Delete failed (it may be used by other records): " + ex.getMessage());
        }
    }

    @FXML
    void onReset(ActionEvent event) {
        txtCategoryId.clear();
        txtName.clear();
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
        Map<String, Object> params = new HashMap<>();
        params.put("GENERATED_ON",
                LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")));
        // Run off the JavaFX thread: compiling + filling the report can take a second or two.
        Thread t = new Thread(() -> {
            try {
                ReportUtil.show("/lk/resources/reports/service_category.jrxml",
                        "Service Category Report", params);
            } catch (Exception ex) {
                Platform.runLater(() -> error("Could not generate report: " + ex.getMessage()));
            }
        });
        t.setDaemon(true);
        t.start();
    }
}
