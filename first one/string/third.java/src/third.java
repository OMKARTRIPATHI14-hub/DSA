public class third {
    public static void main(String[] args) {
        String a = "aba";
        int left = 0, right = a.length() - 1;
        while (left < right) {
            if (a.charAt(left) != a.charAt(right)) {
                System.out.println("not a palindrome");
                return;
            }
            left++;
            right--;

        }
        System.out.println("is a palindrome");
        System.out.println(a.substring(0, 3));

    }
}








