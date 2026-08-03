import java.util.List;
import java.util.Map;
import java.util.HashMap;

public class Challenge4 {

    public static void main(String[] args){
        List<Map.Entry<String, Integer>> pairs = List.of(Map.entry("gold", 5), Map.entry("silver", 3), Map.entry("gold", 7), Map.entry("diamond", 10));
        TreasureMapHashMap treasureMap = new TreasureMapHashMap(pairs);
        Map<String, Integer> result = treasureMap.buildHashMap();   

        for (Map.Entry<String, Integer> entry : result.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }
    }

}

class TreasureMapHashMap {

    private List<Map.Entry<String, Integer>> pairs;

    public TreasureMapHashMap(List<Map.Entry<String, Integer>> pairs) {
        this.pairs = pairs;
    }

    public Map<String, Integer> buildHashMap() {
        Map<String, Integer> result = new HashMap<>();
        pairs.stream()
            .forEach(pair -> result.putIfAbsent(pair.getKey(), pair.getValue()));

        return result;
    }
}