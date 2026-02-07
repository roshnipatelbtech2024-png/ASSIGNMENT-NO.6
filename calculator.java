abstract class calculator {
    abstract void add(int a, int b);
}

class demo extends calculator {
    void add(int a, int b) {
        System.out.println(a + b);
    }

    public static void main(String[] args) {
        new demo().add(5, 3);
    }
}

