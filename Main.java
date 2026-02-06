public class Main {


    /**
     * longest palindromic substring: Given a string, find the longest substring which is palindrome.
     *
     * Input: abac
     * output: aba
     *
     * Input: tacag
     * output:  aca
     *
     * Input: wegeeksskeegyuwe,
     * Output: "geeksskeeg"
     *
     *
     */

    public static void main(String[] args) {
        System.out.println(longestString("abac"));
        System.out.println(longestString("tacag"));
        System.out.println(longestString("wegeeksskeegyuwe"));
    }

    private static String longestString(String value) {

        String longest = "";

        for (int i = 0; i < value.length(); i++) {

            for (int j = i + 1; j <= value.length(); j++) {

                String sub = value.substring(i,j);

                if (isPalindrome(sub) && sub.length() > longest.length()) {
                    longest = sub;
                }
            }
        }

        return longest;
    }

    static boolean isPalindrome(String sub) {

        int left = 0;
        int right = sub.length() - 1;

        while (left < right) {

            if (sub.charAt(left) != sub.charAt(right)) return false;

            left++;
            right--;
        }

        return true;
    }
}
