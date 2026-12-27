class Solution {
    public char findTheDifference(String s, String t) {

        // 1.hashmap

        // int a=s.length();
        // int b=t.length();
        // HashMap<Character,Integer> arr=new HashMap<>();
        // for(int i=0;i<b;i++)
        // {
        //     char ch=t.charAt(i);
        //     arr.put(ch,arr.getOrDefault(ch,0)+1);
        // }
        // for(int i=0;i<a;i++)
        // {
        //     char ch=s.charAt(i);
        //     if(arr.containsKey(ch))
        //     {
        //         arr.put(ch,arr.get(ch)-1);
        //         if(arr.getOrDefault(ch,0)==0)
        //         {
        //             arr.remove(ch);
        //         }
        //     }
        // }
        // char u=0;
        // for(char i:arr.keySet())
        // {
        //     u=i;
        // }
        // return u;

        // 2.count by ascii value

        int a=s.length();
        int b=t.length();
        int c=0;
        for(int i=0;i<b;i++)
        {
            char ch=t.charAt(i);
            c=c+ch;
        }
        for(int i=0;i<a;i++)
        {
            char ch=s.charAt(i);
            c=c-ch;
        }
        return (char)c;

    }
}