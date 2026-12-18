package lk.resources.reports;

import java.io.IOException;
import java.io.InputStream;
import java.sql.SQLException;
import java.util.Map;
import javax.swing.SwingUtilities;
import lk.ijse.mamsproject1.db.DBConnection;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.view.JasperViewer;

/** Compiles a .jrxml from the classpath, fills it from MySQL and opens the Jasper viewer. */
public class ReportUtil {

    public static void show(String jrxmlPath, String title, Map<String, Object> params)
            throws JRException, SQLException {
        try (InputStream in = ReportUtil.class.getResourceAsStream(jrxmlPath)) {
            if (in == null) {
                throw new JRException("Report template not found: " + jrxmlPath);
            }
            JasperReport report = JasperCompileManager.compileReport(in);
            JasperPrint print = JasperFillManager.fillReport(
                    report, params, DBConnection.getInstance().getConnection());
            SwingUtilities.invokeLater(() -> {
                JasperViewer viewer = new JasperViewer(print, false); // false = don't exit the app on close
                viewer.setTitle(title);
                viewer.setVisible(true);
            });
        } catch (IOException e) {
            throw new JRException(e);
        }
    }
}
