package appmuseum.util;

import appmuseum.client.Cards;
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import com.itextpdf.text.pdf.draw.LineSeparator;

import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.SimpleDateFormat;
import java.util.Date;

public class PDFReportGenerator {

    private static final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");

    public static void generateCommissionReportPDF(Cards card, Date startDate, Date endDate, BigDecimal totalCommission, String outputPath) {
        Document document = new Document();

        try {
            PdfWriter.getInstance(document, new FileOutputStream(outputPath));
            document.open();

            Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 20, BaseColor.BLACK);
            Font subtitleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 14, BaseColor.DARK_GRAY);
            Font labelFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12, BaseColor.BLACK);
            Font valueFont = FontFactory.getFont(FontFactory.HELVETICA, 12, BaseColor.BLACK);

            Paragraph title = new Paragraph("REPORTE DE COMISIONES", titleFont);
            title.setAlignment(Element.ALIGN_CENTER);
            document.add(title);

            document.add(new Paragraph(" "));

            PdfPTable infoTable = new PdfPTable(2);
            infoTable.setWidthPercentage(60);
            infoTable.setSpacingBefore(10);
            infoTable.setSpacingAfter(20);
            infoTable.setHorizontalAlignment(Element.ALIGN_LEFT);
            infoTable.setWidths(new float[]{1f, 2f});

            addCell(infoTable, "Fecha inicio:", labelFont, BaseColor.LIGHT_GRAY);
            addCell(infoTable, dateFormat.format(startDate), valueFont, BaseColor.WHITE);

            addCell(infoTable, "Fecha fin:", labelFont, BaseColor.LIGHT_GRAY);
            addCell(infoTable, dateFormat.format(endDate), valueFont, BaseColor.WHITE);

            addCell(infoTable, "Tarjeta:", labelFont, BaseColor.LIGHT_GRAY);
            addCell(infoTable, card.getCardname(), valueFont, BaseColor.WHITE);

            document.add(infoTable);

            LineSeparator separator = new LineSeparator();
            separator.setOffset(-5f);
            separator.setLineWidth(1f);
            separator.setLineColor(BaseColor.GRAY);
            document.add(separator);

            document.add(new Paragraph(" "));

            PdfPTable commissionTable = new PdfPTable(2);
            commissionTable.setWidthPercentage(40);
            commissionTable.setHorizontalAlignment(Element.ALIGN_LEFT);
            commissionTable.setWidths(new float[]{2f, 1f});

            addCell(commissionTable, "Concepto", labelFont, BaseColor.GRAY);
            addCell(commissionTable, "Monto", labelFont, BaseColor.GRAY);

            addCell(commissionTable, "Comisión Total", valueFont, BaseColor.WHITE);
            addCell(commissionTable, "₡ " + totalCommission.setScale(2, RoundingMode.HALF_UP).toPlainString(), valueFont, BaseColor.WHITE);

            document.add(commissionTable);

            document.add(new Paragraph(" "));

            Paragraph thanks = new Paragraph("Gracias por su preferencia.", subtitleFont);
            thanks.setAlignment(Element.ALIGN_CENTER);
            document.add(thanks);

            document.close();

            System.out.println("PDF generado en: " + outputPath);

        } catch (DocumentException | IOException ex) {
            ex.printStackTrace();
        }
    }

    private static void addCell(PdfPTable table, String text, Font font, BaseColor bgColor) {
        PdfPCell cell = new PdfPCell(new Phrase(text, font));
        cell.setBackgroundColor(bgColor);
        cell.setPadding(8);
        cell.setBorderColor(BaseColor.GRAY);
        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
        table.addCell(cell);
    }
}
