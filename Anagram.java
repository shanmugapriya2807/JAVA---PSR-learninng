
public class Anagram {
    public static void main(String[] args) {
        String str1 = "Dormitory";
        String str2 = "Dirty room";
       // str1 = str1.toLowerCase().replace(" ", "");
        //str2 = str2.toLowerCase().replace(" ", "");
        if (str1.length() != str2.length()) {
            System.out.println("Not Anagrams");
        }
        else {
            int count = 0;
            for (int i = 0; i < str1.length(); i++) {
                char ch = str1.charAt(i);
                for (int j = 0; j < str2.length(); j++) {
                    if (ch == str2.charAt(j)) {
                        count++;
                        str2 = str2.substring(0, j) +
                               str2.substring(j + 1);
                        break;
                    }
                }
            }

            if (count == str1.length()) {
                System.out.println("Both sentences are Anagrams");
            }
            else {
                System.out.println("Not Anagrams");
            }
        }
    }
}
