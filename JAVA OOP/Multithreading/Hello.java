public class Hello {
    public static void main(String[] args) {
        for (int i = 1; i <= 10; i++) {
            System.out.println("Hello");
        }
        World t1 = new World();
        Thread t2 = new Thread(t1);
        t2.start();
    }
}
