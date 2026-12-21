public class CoffeeMachineDemo {
    static class CoffeeMachine {
        public void brew() {
            heatWater();
            extractCoffee();
        }

        private void heatWater() {
            System.out.println("Heating water");
        }

        private void extractCoffee() {
            System.out.println("Coffee ready");
        }
    }

    public static void main(String[] args) {
        CoffeeMachine machine = new CoffeeMachine();
        machine.brew();
    }
}
