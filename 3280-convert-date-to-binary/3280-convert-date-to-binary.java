class Solution {

    private String binary(int n) {
        if (n == 0) return "0";
        StringBuilder sb = new StringBuilder();
        while (n > 0) {
            sb.append(n % 2);
            n /= 2;
        }
        return sb.reverse().toString();
    }

    public String convertDateToBinary(String date) {
        String[] s = date.split("-");
        return binary(Integer.parseInt(s[0])) + "-"
             + binary(Integer.parseInt(s[1])) + "-"
             + binary(Integer.parseInt(s[2]));
    }
}


















/*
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

*/