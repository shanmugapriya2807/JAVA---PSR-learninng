public class RemoveLastWord {
    public static void main(String[] args) {
        String str = "Java is a powerful programming language";
        int i = str.length() - 1;
        // Remove last word
        while (i >= 0 && str.charAt(i) == ' ') {
            i--;
        }
        // Find the space before last word
        while (i >= 0 && str.charAt(i) != ' ') {
            i--;
        }
        String result = str.substring(0, i);

        System.out.println(result);
    }
}


