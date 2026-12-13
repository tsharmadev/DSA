class Solution {
    public String fractionToDecimal(int numerator, int denominator) {
        if (numerator == 0) {
            return "0";
        }

        StringBuilder out = new StringBuilder();
        boolean negative = (numerator < 0) ^ (denominator < 0);
        if (negative) {
            out.append('-');
        }

        long dividend = Math.abs((long) numerator);
        long divisor = Math.abs((long) denominator);

        out.append(dividend / divisor);
        long remainder = dividend % divisor;
        if (remainder == 0) {
            return out.toString();
        }

        out.append('.');
        Map<Long, Integer> seenAt = new HashMap<>();

        while (remainder != 0) {
            if (seenAt.containsKey(remainder)) {
                int startPos = seenAt.get(remainder);
                out.insert(startPos, '(');
                out.append(')');
                break;
            }

            seenAt.put(remainder, out.length());
            remainder *= 10;
            out.append(remainder / divisor);
            remainder %= divisor;
        }

        return out.toString();
    }
}