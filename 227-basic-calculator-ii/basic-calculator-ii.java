class Solution {
    public int calculate(String s) {
        int result = 0;
        int lastTerm = 0;
        int currentNum = 0;
        char lastOp = '+';

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (Character.isDigit(ch)) {
                currentNum = currentNum * 10 + (ch - '0');
            }

            if ((!Character.isDigit(ch) && ch != ' ') || i == s.length() - 1) {
                if (lastOp == '+') {
                    result += lastTerm;
                    lastTerm = currentNum;
                } else if (lastOp == '-') {
                    result += lastTerm;
                    lastTerm = -currentNum;
                } else if (lastOp == '*') {
                    lastTerm = lastTerm * currentNum;
                } else if (lastOp == '/') {
                    lastTerm = lastTerm / currentNum;
                }

                lastOp = ch;
                currentNum = 0;
            }
        }

        return result + lastTerm;
    }
}