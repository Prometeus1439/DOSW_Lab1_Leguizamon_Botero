import java.util.List;

class SmallestNumberAndNumberOfElements {

    private List<Integer> numberList;

    public SmallestNumberAndNumberOfElements(List<Integer> numberList) {
        this.numberList = numberList;
    }

    public int getSmallestNumber() {
        return numberList.stream()
            .min(Integer::compare)
            .get();
    }

    public long getNumberOfElements() {
        return numberList.stream().count();
    }
}
