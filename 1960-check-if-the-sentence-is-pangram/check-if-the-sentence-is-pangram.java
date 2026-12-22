class Solution {
    public boolean checkIfPangram(String sentence) {
        
        int a=sentence.length();
        if(a>=26)
        {
            HashMap<Character,Integer> arr=new HashMap<>();
            for(int i=0;i<26;i++)
            {
                arr.put((char)('a'+i),0);
            }
            for(int i=0;i<a;i++)
            {
                char ch=sentence.charAt(i);
                arr.put(ch,arr.getOrDefault(ch,0)+1);
            }
            for(int i=0;i<26;i++)
            {
                if(arr.get((char)('a'+i))==0)
                {
                    return false;
                }
            }
            return true;
        }
        return false;
        // HashSet<Character> arr=new HashSet<>();
        // for(int i=0;i<a;i++)
        // {
        //     char ch=sentence.charAt(i);
        //     arr.add(ch);
        // }
        // int b=arr.size();
        // if(b==26)
        // {
        //     return true;
        // }
        // return false;
    }
}