import java.util.HashMap;

public class Map {
    public static void main(String[] args) {
        HashMap <String,Integer> map = new HashMap<>();
        map.put("one", 1);
        map.put("two", 2);
        map.put("three", 3);
        map.remove("two");
        System.out.println(map.get("one"));
        System.out.println(map.containsKey("two"));
        System.out.println(map.containsKey("three"));
        System.out.println(map.containsValue(1));

        for(String k: map.keySet()){
            System.out.println("key: "+k+" value: "+map.get(k));
        }
    }
    
}
