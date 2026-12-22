class Solution 
{
    public boolean isAnagram(String s, String t) 
    {
        if (s.length() != t.length()) return false;

        char[] arr_1 = s.toCharArray();
        char[] arr_2 = t.toCharArray();

        Arrays.sort(arr_1);
        Arrays.sort(arr_2);
       
        return Arrays.equals(arr_1, arr_2);
    }
}
