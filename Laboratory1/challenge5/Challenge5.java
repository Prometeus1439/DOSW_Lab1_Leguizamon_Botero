import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

public class Challenge5 {
    public static void main(String[] args){
        List<Integer> positions = List.of(4, 9, 15, 7, 18, 21, 10, 5);

        BattleSets battle = new BattleSets(positions);
        HashSet<Integer> result = battle.tableArmyPositions();

        for (Integer pos : result) {    
            System.out.println(pos);
        }
    }
}

class BattleSets{

    private List<Integer> armyPositions;

    public BattleSets(List<Integer> armyPositions){
        this.armyPositions = armyPositions;
    }

    public HashSet<Integer> tableArmyPositions(){
        HashSet<Integer> result = armyPositions.stream()
            .filter(pos -> pos % 3 != 0)
            .collect(Collectors.toCollection(HashSet :: new));

        return result;
    }

}
