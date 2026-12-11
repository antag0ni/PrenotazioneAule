package it.unisa.diem.ingsoft.prenotazioneaule;

import it.unisa.diem.ingsoft.prenotazioneaule.controller.PrenotazioneAuleController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.io.InputStream;
import java.util.Optional;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.image.Image;

/**
 * JavaFX App
 */
public class App extends Application {

    private static Scene scene;

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("PrenotazioneAule.fxml"));
        scene = new Scene(fxmlLoader.load(), 1280, 800);
        PrenotazioneAuleController controller = fxmlLoader.getController();
        stage.setTitle("PrenotazioneAule");
        
        // Carica e imposta l'icona dell'applicazione sullo Stage
        InputStream iconStream = App.class.getResourceAsStream("images/icon.png");
        if (iconStream != null) {
            stage.getIcons().add(new Image(iconStream));
        }

        stage.setScene(scene);

        stage.setOnCloseRequest(event -> {
            ButtonType salva = new ButtonType("Salva", ButtonBar.ButtonData.YES);
            ButtonType nonSalvare = new ButtonType("Non salvare", ButtonBar.ButtonData.NO);
            ButtonType annulla = new ButtonType("Annulla", ButtonBar.ButtonData.CANCEL_CLOSE);

            Alert conferma = new Alert(Alert.AlertType.CONFIRMATION);
            conferma.setTitle("Chiusura applicazione");
            conferma.setHeaderText("Vuoi salvare le modifiche prima di uscire?");
            conferma.getButtonTypes().setAll(salva, nonSalvare, annulla);

            Optional<ButtonType> scelta = conferma.showAndWait();

            if (scelta.isPresent() && scelta.get() == salva) {
                try {
                    controller.salvaArchivio();
                } catch (IOException ex) {
                    Alert errore = new Alert(Alert.AlertType.ERROR);
                    errore.setHeaderText(null);
                    errore.setContentText("Impossibile salvare l'archivio: " + ex.getMessage());
                    errore.showAndWait();
                    event.consume(); // salvataggio fallito: non chiudere
                }
            } else if (!scelta.isPresent() || scelta.get() == annulla) {
                event.consume(); // Annulla o chiusura della dialog: resta aperta
            }
            // "Non salvare": l'evento non viene consumato, la finestra si chiude

        });

        stage.show();
    }

    static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        return fxmlLoader.load();
    }

    public static void main(String[] args) {
        launch();
    }

}
