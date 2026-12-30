class Solution {
    public List<String> addOperators(String num, int target) {
        List<String> result = new ArrayList<>();
        if (num == null || num.length() == 0) {
            return result;
        }
        backtrack(result, new StringBuilder(), num, target, 0, 0, 0);
        return result;
    }

    private void backtrack(List<String> result, StringBuilder path, String num, int target,
                           int index, long eval, long lastOperand) {
        if (index == num.length()) {
            if (eval == target) {
                result.add(path.toString());
            }
            return;
        }

        int len = path.length();
        for (int i = index; i < num.length(); i++) {
            if (i != index && num.charAt(index) == '0') {
                break;
            }

            long curr = Long.parseLong(num.substring(index, i + 1));

            if (index == 0) {
                path.append(curr);
                backtrack(result, path, num, target, i + 1, curr, curr);
                path.setLength(len);
            } else {
                path.append('+').append(curr);
                backtrack(result, path, num, target, i + 1, eval + curr, curr);
                path.setLength(len);

                path.append('-').append(curr);
                backtrack(result, path, num, target, i + 1, eval - curr, -curr);
                path.setLength(len);

                path.append('*').append(curr);
                backtrack(result, path, num, target, i + 1, eval - lastOperand + lastOperand * curr, lastOperand * curr);
                path.setLength(len);
            }
        }
    }
}