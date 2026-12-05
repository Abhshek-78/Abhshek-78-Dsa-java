class Solution {
    public int maxVowels(String s, int k) {
        int windowVowels = 0;

        for (int i = 0; i < k; i++) {
            if (isVowel(s.charAt(i))) {
                windowVowels++;
            }
        }

        int maxVowels = windowVowels;

        for (int i = k; i < s.length(); i++) {
            if (isVowel(s.charAt(i))) {
                windowVowels++;
            }
            if (isVowel(s.charAt(i - k))) {
                windowVowels--;
            }
            maxVowels = Math.max(maxVowels, windowVowels);
        }

        return maxVowels;
    }

    private boolean isVowel(char c) {
        return c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u';
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna