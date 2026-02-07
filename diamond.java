interface a {
    void show();
}

interface b {
    void show();
}

class diamond implements a, b {
    public void show() {
        System.out.println("diamond problem solved");
    }

    public static void main(String[] args) {
        new diamond().show();
    }
}

