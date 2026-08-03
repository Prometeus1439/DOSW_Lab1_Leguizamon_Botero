import java.util.Collections;
import java.util.stream.Stream;

class Challenge3{
    public static void main(String[] args){
        String str = "Hoal";
       MessageModification msgRepeater = new MessageModification(str);
       msgRepeater.repeatMessage();
    }
}

class MessageModification{
   private String stringMessage;

   public MessageModification(String stringMessage){
        this.stringMessage = stringMessage;
   }

   public void repeatMessage(){
        StringBuilder builderStr = new StringBuilder();
        
        Collections.nCopies(3, stringMessage).stream()
            .forEach(m -> builderStr.append(m).append(" "));

        String result = builderStr.toString().trim();

        System.out.println(result);
   }

}