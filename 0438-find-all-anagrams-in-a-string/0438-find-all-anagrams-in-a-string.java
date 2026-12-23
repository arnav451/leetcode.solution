class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> ans = new ArrayList<>();

        if (p.length() > s.length()) return ans;

        int[] freq = new int[26];

        for (char ch : p.toCharArray()) {
            freq[ch - 'a']++;
        }

        int left = 0;

        for (int right = 0; right < s.length(); right++) {

            freq[s.charAt(right) - 'a']--;

            if (right - left + 1 > p.length()) {
                freq[s.charAt(left) - 'a']++;
                left++;
            }

            if (right - left + 1 == p.length()) {
                boolean flag = true;

                for (int i = 0; i < 26; i++) {
                    if (freq[i] != 0) {
                        flag = false;
                        break;
                    }
                }

                if (flag) {
                    ans.add(left);
                }
            }
        }

        return ans;
    }
}