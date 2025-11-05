package appmuseum.controller;

import appmuseum.client.CollectionM;
import appmuseum.client.Species;
import appmuseum.services.CollectionMService;
import appmuseum.services.SpeciesService;
import appmuseum.util.AlertUtil;
import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXComboBox;
import com.jfoenix.controls.JFXTextArea;
import com.jfoenix.controls.JFXTextField;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.stage.Stage;

public class AddSpeciesInformationController implements Initializable {

    @FXML
    private JFXTextField tf_nameScientificSpecie;
    @FXML
    private JFXTextField tf_commonNameSpecie;
    @FXML
    private JFXTextField tf_weightSpecies;
    @FXML
    private JFXTextField tf_centurySpecies;
    @FXML
    private JFXTextArea ta_characteristicsSpecies;
    @FXML
    private JFXTextField tf_sizeSpecies;
    @FXML
    private JFXComboBox<CollectionM> cb_Collection;
    @FXML
    private JFXButton btn_saveSpeciesInformation;

    private Species speciesToEdit;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        loadCollections();
    }

    public void setSpeciesToEdit(Species species) {
        this.speciesToEdit = species;
        if (species != null) {
            tf_nameScientificSpecie.setText(species.getNamescientificspecie());
            tf_commonNameSpecie.setText(species.getNamecommonspecie());
            tf_centurySpecies.setText(species.getEraspecie());
            tf_weightSpecies.setText(species.getSpeciewight() != null ? species.getSpeciewight().toString() : "");
            tf_sizeSpecies.setText(species.getSpeciesize() != null ? species.getSpeciesize().toString() : "");
            ta_characteristicsSpecies.setText(species.getSpeciecharacteristic());
            cb_Collection.getSelectionModel().select(species.getCollectionid());
        }
    }

    @FXML
    private void saveSpeciesInformation(ActionEvent event) {
        try {
            String scientificName = tf_nameScientificSpecie.getText().trim();
            String commonName = tf_commonNameSpecie.getText().trim();
            String era = tf_centurySpecies.getText().trim();
            String weightText = tf_weightSpecies.getText().trim();
            Long weight = weightText.isEmpty() ? null : Long.parseLong(weightText);
            String sizeText = tf_sizeSpecies.getText().trim();
            Long size = sizeText.isEmpty() ? null : Long.parseLong(sizeText);
            String characteristics = ta_characteristicsSpecies.getText().trim();

            CollectionM selectedCollection = cb_Collection.getValue();
            if (selectedCollection == null) {
                AlertUtil.showError("ERROR", "Por favor seleccione una colección.");
                return;
            }
            if (scientificName.isEmpty() || commonName.isEmpty() || era.isEmpty()) {
                AlertUtil.showError("ERROR", "Por favor, complete todos los campos obligatorios.");
                return;
            }

            if (speciesToEdit == null) {
                Species species = new Species(scientificName, commonName, era, weight, size, characteristics);
                species.setCollectionid(selectedCollection);
                SpeciesService.addSpecies(species);
                AlertUtil.showInfo("", "Especie agregada correctamente.");
            } else {
                speciesToEdit.setNamescientificspecie(scientificName);
                speciesToEdit.setNamecommonspecie(commonName);
                speciesToEdit.setEraspecie(era);
                speciesToEdit.setSpeciewight(weight);
                speciesToEdit.setSpeciesize(size);
                speciesToEdit.setSpeciecharacteristic(characteristics);
                speciesToEdit.setCollectionid(selectedCollection);
                SpeciesService.updateSpecies(speciesToEdit);
                AlertUtil.showInfo("", "Especie actualizada correctamente.");
            }

            closeWindow();

        } catch (NumberFormatException e) {
            AlertUtil.showError("Error", "El peso y tamaño deben ser números válidos.");
        } catch (Exception e) {
            e.printStackTrace();
            AlertUtil.showError("Error", "Ocurrió un error al guardar la especie.");
        }
    }

    private void closeWindow() {
        Stage stage = (Stage) tf_nameScientificSpecie.getScene().getWindow();
        stage.close();
    }

    private void loadCollections() {
        try {
            List<CollectionM> collections = CollectionMService.getAllCollection();
            cb_Collection.getItems().setAll(collections);
        } catch (Exception e) {
            e.printStackTrace();
            AlertUtil.showError("Error", "No se pudieron cargar las colecciones.");
        }
    }

    private void clearFields() {
        tf_nameScientificSpecie.clear();
        tf_commonNameSpecie.clear();
        tf_weightSpecies.clear();
        tf_centurySpecies.clear();
        tf_sizeSpecies.clear();
        ta_characteristicsSpecies.clear();
        cb_Collection.getSelectionModel().clearSelection();
    }
}
