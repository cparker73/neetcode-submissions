class Solution 
{
    public List<List<String>> groupAnagrams(String[] strs) 
    {
        //TC: O(m * n) m = num of strings n = longest string.
        //SC: O(m)
        HashMap<String, List<String>> map = new HashMap<>();
        List<List<String>> anagrams;

        //Create an array that arranges character count of strings by frequency
        //Convert array into a String and pass it onto the map
        for (int i = 0; i < strs.length; i++)
        {

            //26 is the number of alphabet
            int[] frequency = new int[26];

            for(int j = 0; j < strs[i].length(); j++)
            {
                frequency[strs[i].charAt(j) - 'a']++; 
            }

            String key = Arrays.toString(frequency);
            
            //Create a new list if the key has no value
            //Add string to that new list
            map.computeIfAbsent(key, k -> new ArrayList<>()).add(strs[i]);
        }

        anagrams = new ArrayList<>(map.values());

        return anagrams;
    }
}
