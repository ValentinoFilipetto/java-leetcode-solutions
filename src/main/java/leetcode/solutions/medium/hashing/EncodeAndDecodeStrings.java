package leetcode.solutions.medium.hashing;

import java.util.ArrayList;
import java.util.List;

/**
 * Pattern: Hashing + Two Pointers
 * Time complexity: O(n) for both encode and decode.
 * Space complexity: O(n) for both encode and decode.
 * 
 * Note: we may have the idea of encoding strings with `#` delimiter first, but this would not work because we may
 * have this input: ["0"], and encoded it will be "#10", which leads to an `index out of bounds` error.
 * This also shows why we need the `#` delimiter: to separate length of a string to any number the string may contain at the beginning.
 */

public class EncodeAndDecodeStrings {
    public String encode(List<String> strs) {
        StringBuilder res = new StringBuilder();
        for (String s : strs) res.append(s.length()).append('#').append(s);
        return res.toString();
    }

    public List<String> decode(String str) {
        List<String> res = new ArrayList<>();
        int r = 0;
        int l;

        while (r < str.length()) {
            StringBuilder lengthAsString = new StringBuilder();

            // Find length of next string.
            while (r < str.length() && (Character.isDigit(str.charAt(r)))) {
                lengthAsString.append(str.charAt(r));
                r++;
            }

            // Use length to add next string to result.
            int length = Integer.parseInt(lengthAsString.toString());
            // `+ 1` is needed because, at this point, `r` is on a "#" delimiter.
            l = r + 1;
            r = l + length;
            res.add(str.substring(l, r));
        }
        return res;
    }
}
