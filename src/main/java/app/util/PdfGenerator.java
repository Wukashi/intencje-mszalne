package app.util;

import app.model.Day;
import app.model.Event;
import app.model.FormData;
import app.model.Announcement;
import com.itextpdf.kernel.font.PdfFont;
import com.itextpdf.kernel.font.PdfFontFactory;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.*;
import com.itextpdf.layout.properties.TextAlignment;
import com.itextpdf.layout.properties.UnitValue;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class PdfGenerator {

    public static void generatePdf(FormData data, String filePath) {
        try {
            File file = new File(filePath);
            file.getParentFile().mkdirs();

            PdfWriter writer = new PdfWriter(filePath);
            PdfDocument pdf = new PdfDocument(writer);
            Document document = new Document(pdf);
            document.setMargins(30, 30, 30, 30);

            PdfFont normalFont = PdfFontFactory.createFont("src/main/resources/fonts/NotoSans-Regular.ttf",
                    PdfFontFactory.EmbeddingStrategy.PREFER_EMBEDDED);
            PdfFont boldFont = PdfFontFactory.createFont("src/main/resources/fonts/NotoSans-Bold.ttf",
                    PdfFontFactory.EmbeddingStrategy.PREFER_EMBEDDED);

            LocalDate endDate = data.startDate.plusWeeks(data.weeks).minusDays(1);
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
            String dateRange = "Intencje " + data.startDate.format(formatter) + " - " + endDate.format(formatter);

            Paragraph header = new Paragraph(dateRange)
                    .setFont(boldFont)
                    .setFontSize(20)
                    .setTextAlignment(TextAlignment.CENTER)
                    .setMargin(0)
                    .setMultipliedLeading(1);

            document.add(header);
            document.add(new Paragraph(" ").setMargin(0).setMultipliedLeading(1));

            Table table = new Table(UnitValue.createPercentArray(new float[]{2, 3, 3}))
                    .useAllAvailableWidth()
                    .setMargin(0)
                    .setPadding(0);

            for (int i = 0; i < data.days.size(); i++) {
                Day day = data.days.get(i);

                String dayNameFormatted = day.dayName.substring(0, 1).toUpperCase() + day.dayName.substring(1);

                table.addCell(new Cell()
                        .add(new Paragraph(dayNameFormatted).setFont(boldFont).setMargin(0).setPadding(0).setMultipliedLeading(1))
                        .setPadding(0).setMargin(0).setWidth(80));

                table.addCell(new Cell()
                        .add(new Paragraph(day.date.toString()).setFont(normalFont).setMargin(0).setPadding(0).setMultipliedLeading(1))
                        .setPadding(0).setMargin(0).setWidth(60));

                table.addCell(new Cell()
                        .add(new Paragraph(day.holiday.isEmpty() ? "" : day.holiday).setFont(normalFont).setMargin(0).setPadding(0).setMultipliedLeading(1))
                        .setPadding(0).setMargin(0));

                for (Event event : day.events) {
                    table.addCell(new Cell()
                            .add(new Paragraph(event.hour).setFont(normalFont).setMargin(0).setPadding(0).setMultipliedLeading(1))
                            .setPadding(0).setMargin(0).setWidth(40));

                    table.addCell(new Cell(1, 2)
                            .add(new Paragraph(event.intention).setFont(normalFont).setMargin(0).setPadding(0).setMultipliedLeading(1))
                            .setPadding(0).setMargin(0));
                }

                if (i < data.days.size() - 1) {
                    float spacerHeight = day.dayName.equalsIgnoreCase("niedziela")
                            ? (float) data.weekSpacing
                            : (float) data.daySpacing;
                    table.addCell(new Cell(1, 3)
                            .add(new Paragraph(" ").setMargin(0).setPadding(0).setMultipliedLeading(1))
                            .setHeight(spacerHeight)
                            .setPadding(0)
                            .setMargin(0));
                }
            }

            document.add(table);

            Paragraph stopka = new Paragraph()
                    .setFontSize(10)
                    .setMargin(0)
                    .setMultipliedLeading(1)
                    .add(new Text("Konto parafialne: ").setFont(normalFont))
                    .add(new Text(data.account + "   ").setFont(boldFont))
                    .add(new Text("Numer telefonu: ").setFont(normalFont))
                    .add(new Text(data.phone).setFont(boldFont));

            document.showTextAligned(stopka, 36, 20, TextAlignment.LEFT);

            document.add(new AreaBreak());

            Paragraph secondHeader = new Paragraph(dateRange)
                    .setFont(boldFont)
                    .setFontSize(20)
                    .setTextAlignment(TextAlignment.CENTER)
                    .setMargin(0)
                    .setMultipliedLeading(1);
            document.add(secondHeader);
            document.add(new Paragraph(" ").setMargin(0).setMultipliedLeading(1));

            if (!data.announcements.isEmpty()) {
                document.add(new Paragraph("Ogłoszenia:").setFont(boldFont).setMargin(0).setMultipliedLeading(1));
                for (Announcement ann : data.announcements) {
                    document.add(new Paragraph(ann.text)
                            .setFont(normalFont)
                            .setFontSize(15)
                            .setMargin(0)
                            .setMarginTop(5)
                            .setFirstLineIndent(20)
                            .setMultipliedLeading(1.2f)
                    );
                }
            }

            document.showTextAligned(stopka, 36, 20, TextAlignment.LEFT);

            document.close();
            System.out.println("PDF wygenerowany: " + filePath);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
