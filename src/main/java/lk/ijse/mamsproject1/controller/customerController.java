package lk.ijse.mamsproject1.controller;

import lk.ijse.mamsproject1.dao.CustomerDAO;
import lk.ijse.mamsproject1.model.customer;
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

public class customerController extends BaseController implements Initializable {

    @FXML private TextField txtCustomerId;
    @FXML private TextField txtName;
    @FXML private TextField txtPhone;
    @FXML private TextField txtGender;
    @FXML private TextField txtEmail;
    @FXML private TableView<customer> table;
    @FXML private TableColumn<customer, Object> colCustomerId;
    @FXML private TableColumn<customer, Object> colName;
    @FXML private TableColumn<customer, Object> colPhone;
    @FXML private TableColumn<customer, Object> colGender;
    @FXML private TableColumn<customer, Object> colEmail;

    private final CustomerDAO dao = new CustomerDAO();

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        colCustomerId.setCellValueFactory(new PropertyValueFactory<>("customerId"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colPhone.setCellValueFactory(new PropertyValueFactory<>("phone"));
        colGender.setCellValueFactory(new PropertyValueFactory<>("gender"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        table.getSelectionModel().selectedItemProperty().addListener((obs, old, sel) -> {
            if (sel != null) {
                txtCustomerId.setText(String.valueOf(sel.getCustomerId()));
                txtName.setText(String.valueOf(sel.getName()));
                txtPhone.setText(String.valueOf(sel.getPhone()));
                txtGender.setText(String.valueOf(sel.getGender()));
                txtEmail.setText(String.valueOf(sel.getEmail()));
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

    private customer readForm(boolean withId) {
        customer o = new customer();
        o.setCustomerId(req(txtCustomerId.getText(), "customer ID"));
        o.setName(req(txtName.getText(), "name"));
        o.setPhone(req(txtPhone.getText(), "phone"));
        o.setGender(req(txtGender.getText(), "gender"));
        o.setEmail(req(txtEmail.getText(), "email"));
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
                error("No record found with that customer ID");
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
            String id = req(txtCustomerId.getText(), "customer ID");
            if (!confirm("Delete this record?")) {
                return;
            }
            if (dao.delete(id)) {
                onReset(null);
                loadTable();
            } else {
                error("No record found with that customer ID");
            }
        } catch (IllegalArgumentException ex) {
            error(ex.getMessage());
        } catch (SQLException ex) {
            error("Delete failed (it may be used by other records): " + ex.getMessage());
        }
    }

    @FXML
    void onReset(ActionEvent event) {
        txtCustomerId.clear();
        txtName.clear();
        txtPhone.clear();
        txtGender.clear();
        txtEmail.clear();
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
