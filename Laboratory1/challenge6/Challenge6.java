import java.util.HashMap;
import java.util.Map;

public class Challenge6 {
    public static void main(String[] args){
        CommandMachine machine = new CommandMachine();

        machine.generateMachineMessage("GREET");
        machine.generateMachineMessage("FAREWELL");
        machine.generateMachineMessage("SING");
        machine.generateMachineMessage("DANCE");
    }
}

class CommandMachine{

    private Map<String, Runnable> commands;

    public CommandMachine(){
        commands = new HashMap<>();
        commands.put("GREET", () -> System.out.println("Greetings, traveler of time and code!"));
        commands.put("FAREWELL", () -> System.out.println("May the bits be with you until the next mission."));
        commands.put("SING", () -> System.out.println("01010101"));
        commands.put("DANCE", () -> System.out.println("Spinning in party mode."));
    }

    public void generateMachineMessage(String command){
        Runnable action = commands.get(command);
        action.run();
    }
}