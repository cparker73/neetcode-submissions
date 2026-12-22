class Solution {
    public boolean isPalindrome(String s) 
    {
        s = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        char[] sArr = s.toCharArray();

        for (int i = 0; i < (sArr.length / 2); i++)
        {
            if (sArr[i] != sArr[sArr.length - 1 - i]) return false;
        }

        return true;    
    }
}
