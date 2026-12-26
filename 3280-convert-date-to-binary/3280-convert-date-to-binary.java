class Solution {
    public String convertDateToBinary(String date) {
        int n = date.length();
        int x = 0;
        String answer = "";
        for (int i = 0; i <= n; i++) {
            if (i == n || date.charAt(i) == '-') {
                String s = "";
                while (x != 0) {
                    if (x % 2 == 1) s = "1" + s;
                    else s = "0" + s;
                    x /= 2;
                }
                if (i != n) answer = answer + s + "-";
                else answer = answer + s;
            } else x = x * 10 + (date.charAt(i) - 48);
        }
        return answer;
    }
}