package lk.ijse.mamsproject1.app;

import java.net.URL;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.Region;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class Navigator {

    private static Stage stage;
    private static Scene scene;

    public static void init(Stage primaryStage) {
        stage = primaryStage;
        // Header font (Poppins Bold) is bundled so it looks the same on every PC.
        try (java.io.InputStream in = Navigator.class.getResourceAsStream("/lk/resources/fonts/Poppins-Bold.ttf")) {
            if (in != null) {
                Font.loadFont(in, 12);
            }
        } catch (java.io.IOException ignored) {
            // falls back to Segoe UI via the stylesheet
        }
    }

    public static void goTo(String fxmlName) {
        try {
            URL url = Navigator.class.getResource("/lk/resources/view/" + fxmlName);
            if (url == null) {
                throw new java.io.IOException("View not found: " + fxmlName);
            }
            Parent root = FXMLLoader.load(url);

            // Link the stylesheet from code, so it works even if an FXML file has no stylesheets line.
            String cssName = "Login.fxml".equals(fxmlName) ? "Login.css" : "app.css";
            applyCss(root, cssName);

            // Reuse one Scene so the window keeps its size / maximized state between screens.
            if (scene == null) {
                scene = new Scene(root, 1100, 680);
                stage.setScene(scene);
            } else {
                scene.setRoot(root);
            }

            diagnose(root, fxmlName);
        } catch (Exception e) {
            System.err.println("FAILED TO LOAD VIEW: " + fxmlName);
            e.printStackTrace();
        }
    }

    private static void applyCss(Parent root, String cssName) {
        URL css = Navigator.class.getResource("/lk/resources/css/" + cssName);
        if (css == null) {
            System.err.println("[CSS] NOT FOUND: /lk/resources/css/" + cssName
                    + "  -> file is missing from target/classes. Put it in src/main/resources/lk/resources/css/ and Clean and Build.");
            return;
        }
        String path = css.toExternalForm();
        if (!root.getStylesheets().contains(path)) {
            root.getStylesheets().add(path);
        }
        System.out.println("[CSS] attached: " + path);
    }

    /** Prints whether the stylesheet really reached the nodes (look in the NetBeans Output panel). */
    private static void diagnose(Parent root, String fxmlName) {
        Platform.runLater(() -> {
            root.applyCss();
            Node save = root.lookup(".save");
            Node login = root.lookup(".login-btn");
            Node target = save != null ? save : login;
            if (target instanceof Region r) {
                boolean styled = r.getBackground() != null && !r.getBackground().getFills().isEmpty()
                        && r.getBackground().getFills().get(0).getFill().toString().contains("Gradient")
                        || (login != null && r.getBackground() != null);
                System.out.println("[CSS] " + fxmlName + " button background = " + r.getBackground());
                System.out.println("[CSS] " + fxmlName + (styled ? " -> STYLE APPLIED" : " -> STYLE NOT APPLIED"));
            } else {
                System.out.println("[CSS] " + fxmlName + " -> no .save/.login-btn button found to test");
            }
        });
    }
}