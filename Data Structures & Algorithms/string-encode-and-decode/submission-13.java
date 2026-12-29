class Solution 
{
    public String encode(List<String> strs) 
    {
        StringBuilder encodedString = new StringBuilder();

        for (String str : strs)
        {
            encodedString.append(str.length()).append("#").append(str);
        }

        return encodedString.toString();
    }

    public List<String> decode(String str) 
    {
        List<String> decodedStrs = new ArrayList<>(201);
        
        int length;
        int start = 0;
        for (int i = 0; i < str.length(); i++)
        {
            if (str.charAt(i) == '#')
            {
                length = Integer.parseInt(str.substring(start, i));
            
                String decodedStr = str.substring(i + 1, length + i + 1);
                decodedStrs.add(decodedStr);
                start = length + i + 1;
                i = start - 1;
            }
        }
        return decodedStrs;
    }   
}