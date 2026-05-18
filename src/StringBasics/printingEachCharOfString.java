package StringBasics;

public class printingEachCharOfString {
    public static void main(String[] args) {
        String s = "Suman";
        for (int i = 0; i < s.length(); i++) {
            char s1 = s.charAt(i);
            System.out.println(s1);
        }
    }
}
