public class KeywordPractice {
    static class Item {
        static int count;
        final int id;
        String name;

        Item(String name) {
            this.name = name;
            this.id = ++count;
        }

        final int id() { return id; }

        void show() {
            System.out.println(id() + ": " + name);
        }
    }

    static final class ExpressItem extends Item {
        ExpressItem(String name) { super(name); }

        @Override
        void show() {
            super.show();
            System.out.println("Express");
        }
    }

    public static void main(String[] args) {
        Item first = new Item("Pen");
        Item second = new ExpressItem("Book");
        first.show();
        second.show();
        System.out.println("Count: " + Item.count);
    }
}
