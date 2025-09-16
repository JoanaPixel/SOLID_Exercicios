public class MainReport {
    public static void main(String[] args) {
        ReportData data = new ReportData();
        data.title = "Relatório de Vendas";
        data.lines.add("Produto A, 10");
        data.lines.add("Produto B, 5");

        ReportService service = new ReportService();

        byte[] csvBytes = service.generate("CSV", data);
        System.out.println(new String(csvBytes));

        byte[] pdfBytes = service.generate("PDF", data);
        byte[] xlsBytes = service.generate("XLS", data);
    }
}
