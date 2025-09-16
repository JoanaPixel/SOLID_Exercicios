class ReportData {
    public String title;
    public java.util.List<String> lines = new java.util.ArrayList<>();
}

class ReportService {
    byte[] generate(String format, ReportData data) {
        ReportRenderer renderer = ReportRendererFactory.getRenderer(format);
        return renderer.render(data);
    }
}

