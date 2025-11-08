import java.util.*;

public class MoveBrackets {

    public static int minMoves(String s, int idx, int balance, Map<String, Integer> memo) {
        // Base case: reached end of string
        if (idx == s.length()) {
            // If already regular, no moves needed
            return balance == 0 ? 0 : Integer.MAX_VALUE / 2;
        }

        String key = idx + "," + balance + "," + s;
        if (memo.containsKey(key))
            return memo.get(key);

        int ans = Integer.MAX_VALUE / 2;

        // Option 1: Do nothing, keep current bracket
        if (s.charAt(idx) == '(') {
            ans = Math.min(ans, minMoves(s, idx+1, balance+1, memo));
        } else {
            // ')'
            if (balance > 0) {
                ans = Math.min(ans, minMoves(s, idx+1, balance-1, memo));
            }
        }

        // Option 2: Move this bracket to the start
        // Only perform if idx > 0 (no need for idx == 0)
        if (idx > 0) {
            StringBuilder sb = new StringBuilder(s);
            char c = sb.charAt(idx);
            sb.deleteCharAt(idx);
            sb.insert(0, c);
            ans = Math.min(ans, 1 + minMoves(sb.toString(), idx, balance + (c == '(' ? 1 : -1), memo));
        }

        // Option 3: Move to the end
        if (idx < s.length() - 1) {
            StringBuilder sb = new StringBuilder(s);
            char c = sb.charAt(idx);
            sb.deleteCharAt(idx);
            sb.append(c);
            // Don't increase idx since character at idx is now different
            ans = Math.min(ans, 1 + minMoves(sb.toString(), idx, balance, memo));
        }

        memo.put(key, ans);
        return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            String s = sc.next();
            Map<String, Integer> memo = new HashMap<>();
            int result = minMoves(s, 0, 0, memo);
            System.out.println(result);
        }
        sc.close();
    }
}

