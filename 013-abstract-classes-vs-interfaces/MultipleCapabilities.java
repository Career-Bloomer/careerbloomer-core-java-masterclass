public class MultipleCapabilities {
    interface Printable { void print(); }

    interface Exportable { void export(); }

    static class Invoice implements Printable, Exportable {
        public void print() {
            System.out.println("Print invoice");
        }

        public void export() {
            System.out.println("Export invoice");
        }
    }

    public static void main(String[] args) {
        Invoice invoice = new Invoice();
        Printable printing = invoice;
        Exportable exporting = invoice;
        printing.print();
        exporting.export();
    }
}
