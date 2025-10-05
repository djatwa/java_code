package learning.dsaPractice;

//LeetCode 8
public class AtoiString {
    public static void main(String[] args) {
        String str = "-91283472332";
        System.out.println(getAtroi(str));

    }

    private static int getAtroi(String s) {
        s = s.trim();
        long ans = 0;
        if (s.length() == 0) {
            return 0;
        }
        boolean neg = false;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (i == 0) {
                if (ch == '-') {
                    neg = true;
                    continue;
                }
                if (ch == '+') {
                    neg = false;
                    continue;
                }
            }


            if (ch >= '0' && ch <= '9') {
                //on this way we can convert character digit to integer
                int digit = ch - '0';
                ans = ans * 10 + digit;
                if (neg) {
                    long check = -ans;
                    if (check < Integer.MIN_VALUE) {
                        return Integer.MIN_VALUE;
                    }
                }
                else {
                    if (ans > Integer.MAX_VALUE) {
                        return Integer.MAX_VALUE;
                    }

                }
            } else {
                break;
            }
        }


        if (neg) {
            ans = -ans;
        }
        return (int) ans;
    }
}
