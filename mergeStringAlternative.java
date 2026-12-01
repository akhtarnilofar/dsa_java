public class mergeStringAlternative {
    public static void main(String[] args) {
        String word1 = "abcd";
        String word2 = "Pj";

        StringBuilder result = new StringBuilder();
            for (int i = 0; i < Math.min(word1.length(), word2.length()); i++) {
                result.append(word1.charAt(i));
                result.append(word2.charAt(i));
                
            }
        // for (int i = word1.length(); i < word2.length(); i++) {
        //     result.append(word2.charAt(i));
        // }
        for (int i = Math.min(word1.length(), word2.length()); i < word1.length(); i++) {
            result.append(word1.charAt(i));
        }

        for (int i = Math.min(word1.length(), word2.length()); i < word2.length(); i++) {
            result.append(word2.charAt(i));
        }
        System.out.println(result);
    }
}
