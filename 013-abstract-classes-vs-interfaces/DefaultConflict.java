public class DefaultConflict {
    interface Left {
        default String label() { return "Left"; }
    }

    interface Right {
        default String label() { return "Right"; }
    }

    static class Combined implements Left, Right {
        @Override
        public String label() {
            return Left.super.label() + " + " + Right.super.label();
        }
    }

    public static void main(String[] args) {
        System.out.println(new Combined().label());
    }
}
