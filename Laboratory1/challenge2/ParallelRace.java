import java.util.List;

public class ParallelRace {
    public static void main(String[] args) {
    List<Integer> numbers = List.of(4, 9, 15, 7, 18, 21, 10, 5);
    LargestNumber largest = new LargestNumber(numbers);
    int maxValue = largest.getLargestNumber();

    CheckMaxValueMultipleOf2 check = new CheckMaxValueMultipleOf2(maxValue);
    boolean isMultiple = check.isMaxValueMultipleOf2();

    System.out.println("Max: " + maxValue);
    System.out.println("Is multiple of 2: " + isMultiple);
    }
}

class LargestNumber{

    private List<Integer> numberList;

    public LargestNumber(List<Integer> numberList){
        this.numberList = numberList;
    }

    public int getLargestNumber(){
        int largestNumber = numberList.stream()
            .max((a,b) -> Integer.compare(a, b)).get();

        return largestNumber;
    }

}

class CheckMaxValueMultipleOf2{
    private int largestNumber;

    public CheckMaxValueMultipleOf2(int largestNumber){
        this.largestNumber = largestNumber;
    }

    public boolean isMaxValueMultipleOf2(){
        return (largestNumber % 2 == 0) ? true : false;
    }
}

class Results{
    int maxNum;
    int minNum;
    int countElements;

    public Results(int maxNum, int minNum, int countElements){
        this.maxNum = maxNum;
        this.minNum = minNum;
        this.countElements = countElements;
    }

    public static Results combineResults(List<Integer> numbers){
        LargestNumber largestNumber = new LargestNumber(numbers);
        int maxNum = largestNumber.getLargestNumber();
        int minNum = 0;
        int countElements = 0;

        CheckMaxValueMultipleOf2 check = new CheckMaxValueMultipleOf2(maxNum);
        boolean isMaxMultipleOf2 = check.isMaxValueMultipleOf2();
        
        return new Results(maxNum, minNum, countElements, isMaxMultipleOf2);

    }

}