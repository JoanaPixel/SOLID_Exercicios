class ReportRendererFactory {
    public static ReportRenderer getRenderer(String format) {
        return switch (format) {
            case "PDF" -> new PdfReportRenderer();
            case "CSV" -> new CsvReportRenderer();
            case "XLS" -> new XlsReportRenderer();
            default -> throw new IllegalArgumentException("Formato desconhecido: " + format);
        };
    }
}
