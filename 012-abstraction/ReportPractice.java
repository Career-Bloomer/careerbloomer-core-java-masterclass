public class ReportPractice {
    interface Report {
        void generate();
    }

    static class Sales implements Report {
        public void generate() {
            System.out.println("Sales report");
        }
    }

    static class Stock implements Report {
        public void generate() {
            System.out.println("Stock report");
        }
    }

    public static void main(String[] args) {
        Report[] reports = {new Sales(), new Stock()};
        for (Report report : reports) {
            report.generate();
        }
    }
}
