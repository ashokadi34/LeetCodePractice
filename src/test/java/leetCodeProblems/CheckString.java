package leetCodeProblems;

public class CheckString {

    public static boolean checkString(String s) {
        boolean seenB = false;

        for (char c : s.toCharArray()) {
            if (c == 'b') {
                seenB = true;
            } else if (seenB) {
                // Found an 'a' after at least one 'b'
                return false;
            }
        }

        return true;
    }

	//Local test cases
    public static void main(String[] args) {
        String s1 = "aaabbb";
        System.out.println(checkString(s1)); // Output: true

        String s2 = "abab";
        System.out.println(checkString(s2)); // Output: false

        String s3 = "bbb";
        System.out.println(checkString(s3)); // Output: true
    }
}