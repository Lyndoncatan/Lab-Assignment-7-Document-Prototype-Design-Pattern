public class ProcessedDocument {
    public static void main(String[] args) {
        DocumentRegistry registry = new DocumentRegistry();

        System.out.println();

        PdfDocument pdf = registry.createPdfDocument("annual_report_2024.pdf", "Acme Corp", 150);
        pdf.open();
        System.out.println(pdf);

        System.out.println();

        TextDocument text = registry.createTextDocument("meeting_notes.txt", "UTF-8", 250);
        text.open();
        System.out.println(text);

        System.out.println();

        SpreadsheetDocument spreadsheet = registry.createSpreadsheetDocument("sales_data_q1.xlsx", 1000, 20);
        spreadsheet.open();
        System.out.println(spreadsheet);

        System.out.println();

        PdfDocument clonedPdf = (PdfDocument) pdf.clone();
        clonedPdf.setFileName("summary_report.pdf");
        clonedPdf.setPageCount(30);
        clonedPdf.open();
    }
}
