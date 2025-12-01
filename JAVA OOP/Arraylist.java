import java.util.ArrayList;

public class Arraylist {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();

        list.add("Cricket");
        list.add("Hockey");
        list.add("Tekken");
        list.add("Chess");
        list.add("CS");

        // String sports = list.get(4);

        // list.set(1, "Basketball");

        // boolean isEmpty = list.isEmpty();

        // boolean hasMMA = list.contains("MMA");

        list.remove(2);

        System.out.println(list);
    }
}
