package lk.ijse.mamsproject1.controller;

import lk.ijse.mamsproject1.dao.PaymentbillDAO;
import lk.ijse.mamsproject1.model.paymentbill;
import java.net.URL;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class paymentbillController extends BaseController implements Initializable {

    @FXML private TextField txtBillId;
    @FXML private TextField txtAppointmentId;
    @FXML private TextField txtTotalAmount;
    @FXML private TextField txtPaymentMethod;
    @FXML private TextField txtPaidAt;
    @FXML private DatePicker dpFrom;
    @FXML private DatePicker dpTo;
    @FXML private TableView<paymentbill> table;
    @FXML private TableColumn<paymentbill, Object> colBillId;
    @FXML private TableColumn<paymentbill, Object> colAppointmentId;
    @FXML private TableColumn<paymentbill, Object> colTotalAmount;
    @FXML private TableColumn<paymentbill, Object> colPaymentMethod;
    @FXML private TableColumn<paymentbill, Object> colPaidAt;

    private final PaymentbillDAO dao = new PaymentbillDAO();

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        colBillId.setCellValueFactory(new PropertyValueFactory<>("billId"));
        colAppointmentId.setCellValueFactory(new PropertyValueFactory<>("appointmentId"));
        colTotalAmount.setCellValueFactory(new PropertyValueFactory<>("totalAmount"));
        colPaymentMethod.setCellValueFactory(new PropertyValueFactory<>("paymentMethod"));
        colPaidAt.setCellValueFactory(new PropertyValueFactory<>("paidAt"));
        table.getSelectionModel().selectedItemProperty().addListener((obs, old, sel) -> {
            if (sel != null) {
                txtBillId.setText(String.valueOf(sel.getBillId()));
                txtAppointmentId.setText(String.valueOf(sel.getAppointmentId()));
                txtTotalAmount.setText(String.valueOf(sel.getTotalAmount()));
                txtPaymentMethod.setText(String.valueOf(sel.getPaymentMethod()));
                txtPaidAt.setText(String.valueOf(sel.getPaidAt()));
            }
        });
        txtBillId.setPromptText("auto");
        loadTable();
    }

    private void loadTable() {
        try {
            table.setItems(FXCollections.observableArrayList(dao.getAll()));
        } catch (SQLException ex) {
            error("Could not load data: " + ex.getMessage());
        }
    }

    private paymentbill readForm(boolean withId) {
        paymentbill o = new paymentbill();
        if (withId) {
            o.setBillId(toInt(req(txtBillId.getText(), "bill ID"), "bill ID"));
        }
        o.setAppointmentId(toInt(req(txtAppointmentId.getText(), "appointment ID"), "appointment ID"));
        o.setTotalAmount(toDouble(req(txtTotalAmount.getText(), "total ammount"), "total ammount"));
        o.setPaymentMethod(req(txtPaymentMethod.getText(), "payment method"));
        o.setPaidAt(req(txtPaidAt.getText(), "paid at"));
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
                error("No record found with that bill ID");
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
            int id = toInt(req(txtBillId.getText(), "bill ID"), "bill ID");
            if (!confirm("Delete this record?")) {
                return;
            }
            if (dao.delete(id)) {
                onReset(null);
                loadTable();
            } else {
                error("No record found with that bill ID");
            }
        } catch (IllegalArgumentException ex) {
            error(ex.getMessage());
        } catch (SQLException ex) {
            error("Delete failed (it may be used by other records): " + ex.getMessage());
        }
    }

    @FXML
    void onReset(ActionEvent event) {
        txtBillId.clear();
        txtAppointmentId.clear();
        txtTotalAmount.clear();
        txtPaymentMethod.clear();
        txtPaidAt.clear();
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

    /** Prints/previews the bill (invoice) for the bill selected in the table. */
    @FXML
    void onBill(ActionEvent event) {
        String idText = txtBillId.getText();
        if (idText == null || idText.trim().isEmpty()) {
            error("Select a bill in the table first");
            return;
        }
        try {
            Map<String, Object> params = new HashMap<>();
            params.put("BILL_ID", toInt(idText, "bill ID"));
            showReport("/lk/resources/reports/bill.jrxml", "Bill #" + idText.trim(), params);
        } catch (IllegalArgumentException ex) {
            error(ex.getMessage());
        }
    }

    /** Payment / income report for the chosen date range (leave the dates empty for everything). */
    @FXML
    void onReport(ActionEvent event) {
        LocalDate from = dpFrom.getValue();
        LocalDate to = dpTo.getValue();
        if (from != null && to != null && from.isAfter(to)) {
            error("The 'from' date must be on or before the 'to' date");
            return;
        }
        String period;
        if (from == null && to == null) {
            period = "All dates";
        } else if (to == null) {
            period = "From " + from;
        } else if (from == null) {
            period = "Up to " + to;
        } else {
            period = from + " to " + to;
        }
        Map<String, Object> params = new HashMap<>();
        params.put("DATE_FROM", from == null ? "1000-01-01" : from.toString());
        params.put("DATE_TO", to == null ? "9999-12-31" : to.toString());
        params.put("PERIOD", period);
        showReport("/lk/resources/reports/payment_report.jrxml", "Payment Report", params);
    }
}
