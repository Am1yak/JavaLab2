public class StringService {
    public static String changeByLength(String input,
                                        String placeholder,
                                        int length) {
        StringBuilder output = new StringBuilder();

        String[] words = input.split(" ");
        for (int i = 0; i < words.length; i++) {
            String word = words[i];
            int fullLength = word.length();
            String end = " ";
            if (word.contains(".")){
                fullLength--;
                end = ". ";
            } else if (word.contains(",")){
                fullLength--;
                end = ", ";
            }
            if (fullLength == length) {
                word = placeholder;
            } else {
                end = " ";
            }
            output.append(word);
            output.append(end);
        }
        return output.toString();
    }
}
