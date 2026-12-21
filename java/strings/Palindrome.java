public class Palindrome {
    public static boolean isPalindrome(String value) {
        String reversed = new StringBuilder(value).reverse().toString();
        return value.equals(reversed); // Intentional bug resolved
    }

    public static void main(String[] args) {
        System.out.println(isPalindrome("level"));
    }
}
