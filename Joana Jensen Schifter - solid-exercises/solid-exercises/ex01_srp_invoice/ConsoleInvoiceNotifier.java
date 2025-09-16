class ConsoleInvoiceNotifier implements InvoiceNotifier {
    @Override
    public void notify(Invoice invoice) {
        System.out.println("Email sent to " + invoice.getCustomerEmail());
    }
}
