class Solution {
    public int countCharacters(String[] words, String chars) {
        Map<Character, Integer> map = new HashMap<>();

        for(char ch : chars.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        int ans = 0;

        for(String word : words) {

            Map<Character, Integer> temp = new HashMap<>(map);
            boolean flag = true;

            for(char ch : word.toCharArray()) {

                if(temp.getOrDefault(ch, 0) > 0) {
                    temp.put(ch, temp.get(ch) - 1);
                }
                else {
                    flag = false;
                    break;
                }
            }

            if(flag) {
                ans += word.length();
            }
        }

        return ans;

        
    }
}