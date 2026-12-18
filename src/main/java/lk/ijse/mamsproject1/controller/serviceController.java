package lk.ijse.mamsproject1.controller;

import lk.ijse.mamsproject1.dao.ServiceDAO;
import lk.ijse.mamsproject1.model.service;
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

public class serviceController extends BaseController implements Initializable {

    @FXML private TextField txtServiceId;
    @FXML private TextField txtCategoryId;
    @FXML private TextField txtName;
    @FXML private TextField txtPrice;
    @FXML private TextField txtDuration;
    @FXML private TableView<service> table;
    @FXML private TableColumn<service, Object> colServiceId;
    @FXML private TableColumn<service, Object> colCategoryId;
    @FXML private TableColumn<service, Object> colName;
    @FXML private TableColumn<service, Object> colPrice;
    @FXML private TableColumn<service, Object> colDuration;

    private final ServiceDAO dao = new ServiceDAO();

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        colServiceId.setCellValueFactory(new PropertyValueFactory<>("serviceId"));
        colCategoryId.setCellValueFactory(new PropertyValueFactory<>("categoryId"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colPrice.setCellValueFactory(new PropertyValueFactory<>("price"));
        colDuration.setCellValueFactory(new PropertyValueFactory<>("duration"));
        table.getSelectionModel().selectedItemProperty().addListener((obs, old, sel) -> {
            if (sel != null) {
                txtServiceId.setText(String.valueOf(sel.getServiceId()));
                txtCategoryId.setText(String.valueOf(sel.getCategoryId()));
                txtName.setText(String.valueOf(sel.getName()));
                txtPrice.setText(String.valueOf(sel.getPrice()));
                txtDuration.setText(String.valueOf(sel.getDuration()));
            }
        });
        txtServiceId.setPromptText("auto");
        loadTable();
    }

    private void loadTable() {
        try {
            table.setItems(FXCollections.observableArrayList(dao.getAll()));
        } catch (SQLException ex) {
            error("Could not load data: " + ex.getMessage());
        }
    }

    private service readForm(boolean withId) {
        service o = new service();
        if (withId) {
            o.setServiceId(toInt(req(txtServiceId.getText(), "service ID"), "service ID"));
        }
        o.setCategoryId(toInt(req(txtCategoryId.getText(), "category ID"), "category ID"));
        o.setName(req(txtName.getText(), "name"));
        o.setPrice(toDouble(req(txtPrice.getText(), "price"), "price"));
        o.setDuration(toInt(req(txtDuration.getText(), "duration"), "duration"));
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
                error("No record found with that service ID");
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
            int id = toInt(req(txtServiceId.getText(), "service ID"), "service ID");
            if (!confirm("Delete this record?")) {
                return;
            }
            if (dao.delete(id)) {
                onReset(null);
                loadTable();
            } else {
                error("No record found with that service ID");
            }
        } catch (IllegalArgumentException ex) {
            error(ex.getMessage());
        } catch (SQLException ex) {
            error("Delete failed (it may be used by other records): " + ex.getMessage());
        }
    }

    @FXML
    void onReset(ActionEvent event) {
        txtServiceId.clear();
        txtCategoryId.clear();
        txtName.clear();
        txtPrice.clear();
        txtDuration.clear();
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
