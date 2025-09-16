class JdbcInvoiceRepository implements InvoiceRepository {
    private final String url;
    private final String user;
    private final String pass;

    public JdbcInvoiceRepository(String url, String user, String pass) {    
        this.url = url;
        this.user = user;
        this.pass = pass;
    }

    @Override
    public void save(Invoice invoice) throws Exception {
        try (java.sql.Connection conn = java.sql.DriverManager.getConnection(url, user, pass)) {
            var ps = conn.prepareStatement("INSERT INTO invoice(id,total) VALUES (?,?)");
            ps.setString(1, invoice.getId());
            ps.setDouble(2, invoice.getTotal());
            ps.executeUpdate();
        }
    }
}
