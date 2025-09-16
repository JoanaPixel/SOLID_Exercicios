class PdfReportRenderer implements ReportRenderer {
    public byte[] render(ReportData data) {
        System.out.println("Gerando PDF para: " + data.title);
        return new byte[0];
    }
}

class CsvReportRenderer implements ReportRenderer {
    public byte[] render(ReportData data) {
        return String.join("\n", data.lines).getBytes();
    }
}

class XlsReportRenderer implements ReportRenderer {
    public byte[] render(ReportData data) {
        System.out.println("Gerando XLS para: " + data.title);
        return new byte[0];
    }
}
