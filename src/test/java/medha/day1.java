package medha;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

public class day1 {

    public static void main(String[] args) {
        ConcurrentHashMap<Integer, String> map = new ConcurrentHashMap<>();

        map.put(1, "Apple");
        map.put(2, "Mango");
        map.put(3, "Banana");
        map.put(4, "Grapes");
        map.put(5, "Pineapple");
        map.put(6, "Orange");
        map.put(7, "Strawberry");
        map.put(8, "Apple");
        System.out.println("ConcurrentHashMap: " + map);

        map.put(2, "Orange"); // Update value for key 2
        System.out.println("After updating key 2: " + map);

        map.remove(3); // Remove key 3
        System.out.println("After removing key 3: " + map);

        System.out.println("Iterating through ConcurrentHashMap:");
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            System.out.println(entry.getKey() + "  " + entry.getValue());
        }
    }
}
