
package LogicalProgram;

public class ReverseWordInSentence {

    public String reverseWords(String s) {

        s = s.trim();

        String[] words = s.split("\\s+");

        String result = "";

        for (int i = words.length - 1; i >= 0; i--) {

            result = result + words[i];

            if (i > 0) {
                result = result + " ";
            }
        }

        return result;
    }

    public static void main(String[] args) {

        ReverseWordInSentence r = new ReverseWordInSentence();

        String output = r.reverseWords("Hello good evening");

        System.out.println(output);
    }
}
