class Solution {
    public String multiply(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();

        int[] arr = new int[n + m];

        for (int i = n - 1; i >= 0; i--) {
            for (int j = m - 1; j >= 0; j--) {

                int a = s1.charAt(i) - '0';
                int b = s2.charAt(j) - '0';

                int mul = a * b + arr[i + j + 1];

                arr[i + j + 1] = mul % 10;
                arr[i + j] += mul / 10;
            }
        }

        StringBuilder ans = new StringBuilder();

        for (int digit : arr) {
            if (ans.length() == 0 && digit == 0) {
                continue;
            }
            ans.append(digit);
        }

        return ans.length() == 0 ? "0" : ans.toString();
    }
}