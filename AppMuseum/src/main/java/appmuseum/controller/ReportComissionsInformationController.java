package appmuseum.controller;

import appmuseum.client.Cards;
import appmuseum.client.Commissionreports;
import appmuseum.services.CardsService;
import appmuseum.services.ComissionreportsService;
import appmuseum.services.TicketService;
import appmuseum.util.AlertUtil;
import appmuseum.util.PDFReportGenerator;
import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXComboBox;
import io.github.palexdev.materialfx.controls.MFXDatePicker;
import java.io.File;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.stage.FileChooser;
import javafx.stage.Window;

public class ReportComissionsInformationController implements Initializable {

    @FXML
    private MFXDatePicker dp_dateStart;
    @FXML
    private MFXDatePicker dp_dateEnd;
    @FXML
    private JFXButton btn_generateReport;
    @FXML
    private JFXButton btn_saveReportAndPrint;
    @FXML
    private JFXComboBox<Cards> cb_cards;

    private final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
    @FXML
    private Label lbl_cardSelected;
    @FXML
    private Label lbl_commissionTotal;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        try {
            loadCardsComboBox();
        } catch (Exception ex) {
            Logger.getLogger(ReportComissionsInformationController.class.getName()).log(Level.SEVERE, null, ex);
        }

    }

    @FXML
    private void generateReport(ActionEvent event) {
        try {
            if (dp_dateStart.getDate() == null || dp_dateEnd.getDate() == null) {
                AlertUtil.showWarning("ERROR", "Por favor seleccione fecha inicio y fin");
                return;
            }

            SimpleDateFormat isoFormat = new SimpleDateFormat("yyyy-MM-dd");
            Date startDate = java.sql.Date.valueOf(dp_dateStart.getDate());
            Date endDate = java.sql.Date.valueOf(dp_dateEnd.getDate());

            Date parsedStart = isoFormat.parse(isoFormat.format(startDate));
            Date parsedEnd = isoFormat.parse(isoFormat.format(endDate));

            Cards selectedCard = cb_cards.getValue();
            if (selectedCard == null) {
                AlertUtil.showWarning("ERROR", "Por favor seleccione una tarjeta");
                return;
            }

            BigDecimal totalCommission = TicketService.getSumCommissionByDateAndCard(parsedStart, parsedEnd, selectedCard);
            if (totalCommission == null) {
                totalCommission = BigDecimal.ZERO;
            }

            lbl_cardSelected.setText("Tarjeta seleccionada: " + selectedCard.getCardname());
            lbl_commissionTotal.setText("Comisión total: ₡ " + totalCommission.setScale(2, RoundingMode.HALF_UP).toPlainString());

        } catch (Exception ex) {
            ex.printStackTrace();
            AlertUtil.showError("Error", "No se pudo generar el reporte.");
        }
    }

    private void loadCardsComboBox() throws Exception {
        CardsService service = new CardsService();
        List<Cards> cards = service.getAllCards();
        cb_cards.getItems().setAll(cards);
    }

    @FXML
    private void saveReportAndPrint(ActionEvent event) {
        Cards selectedCard = cb_cards.getValue();
        if (selectedCard == null || dp_dateStart.getDate() == null || dp_dateEnd.getDate() == null) {
            AlertUtil.showWarning("ERROR", "Por favor genere primero el reporte con fecha y tarjeta válidas.");
            return;
        }

        try {

            SimpleDateFormat isoFormat = new SimpleDateFormat("yyyy-MM-dd");
            Date startDate = java.sql.Date.valueOf(dp_dateStart.getDate());
            Date endDate = java.sql.Date.valueOf(dp_dateEnd.getDate());

            Date parsedStart = isoFormat.parse(isoFormat.format(startDate));
            Date parsedEnd = isoFormat.parse(isoFormat.format(endDate));

            BigDecimal totalCommission = TicketService.getSumCommissionByDateAndCard(parsedStart, parsedEnd, selectedCard);
            if (totalCommission == null) {
                totalCommission = BigDecimal.ZERO;
            }

            lbl_cardSelected.setText("Tarjeta seleccionada: " + selectedCard.getCardname());
            lbl_commissionTotal.setText("Comisión total: ₡ " + totalCommission.setScale(2, RoundingMode.HALF_UP).toPlainString());

            Commissionreports cr = new Commissionreports();
            cr.setCardid(selectedCard);
            cr.setDatestart(parsedStart);
            cr.setDatefinish(parsedEnd);
            cr.setCommisiontotalreport(totalCommission);

            ComissionreportsService.addCommissionReport(cr);

            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("Guardar reporte PDF");
            fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Archivo PDF", "*.pdf"));
            fileChooser.setInitialFileName("reporte_comision.pdf");

            Window stage = btn_saveReportAndPrint.getScene().getWindow();
            File file = fileChooser.showSaveDialog(stage);

            if (file != null) {
                String outputPath = file.getAbsolutePath();
                PDFReportGenerator.generateCommissionReportPDF(selectedCard, parsedStart, parsedEnd, totalCommission, outputPath);
                System.out.println("PDF generado en: " + outputPath);

                if (System.getProperty("os.name").toLowerCase().contains("windows")) {
                    Runtime.getRuntime().exec(new String[]{"rundll32", "url.dll,FileProtocolHandler", outputPath});
                }

                AlertUtil.showInfo("Éxito", "Reporte generado y guardado correctamente.");
            }

        } catch (Exception e) {
            e.printStackTrace();
            AlertUtil.showError("Error", "No se pudo generar o guardar el reporte. Verifique la conexión con el servidor.");
        }
    }

}
