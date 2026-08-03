public class StringReverser {

    public String reverse(String input) {
    return new StringBuilder(input).reverse().toString();
    }

    public String reverseManual(String input) {
        char[] chars = input.toCharArray();
        StringBuilder reversed = new StringBuilder();
        for (int i = chars.length - 1; i >= 0; i--) {
            reversed.append(chars[i]);
        }
        return reversed.toString();
    }

   
}
