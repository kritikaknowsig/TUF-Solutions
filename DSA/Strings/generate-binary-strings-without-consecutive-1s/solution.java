import java.util.*;

class Solution {
    public List<String> generateBinaryStrings(int n) {

        // Create a list to store all valid binary strings
        List<String> ans = new ArrayList<>();

        // Start recursion with an empty string
        // false means the previous digit is not 1
        solve(n, "", false, ans);

        // Return the final list
        return ans;
    }

    public void solve(int n, String s, boolean lastOne,
                      List<String> ans) {

        // Base case: no more digits need to be added
        if (n == 0) {
            ans.add(s); // Store the completed string
            return;     // End this recursive call
        }

        // Always we can add 0
        // Reduce remaining length by 1
        // Pass false because the last digit is 0
        solve(n - 1, s + "0", false, ans);

        // Add 1 only if the previous digit was not 1
        if (!lastOne) {

            // Pass true because the last digit is now 1
            solve(n - 1, s + "1", true, ans);
        }
    }
}