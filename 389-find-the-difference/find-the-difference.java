class Solution {
    public char findTheDifference(String s, String t) {

        int a=s.length();
        int b=t.length();
        StringBuilder large;
        StringBuilder small;
        if(a>b)
        {
            large=new StringBuilder(s);
            small=new StringBuilder(t);
        }
        else
        {
            large=new StringBuilder(t);
            small=new StringBuilder(s);
        }
        HashMap<Character,Integer> arr2=new HashMap<>();
        for(int i=0;i<large.length();i++)
        {
            char ch=large.charAt(i);
            arr2.put(ch,arr2.getOrDefault(ch,0)+1);
        }
        for(int i=0;i<small.length();i++)
        {
            char ch=small.charAt(i);
            if(arr2.containsKey(ch))
            {
                arr2.put(ch,arr2.get(ch)-1);
                if(arr2.getOrDefault(ch,0)==0)
                {
                    arr2.remove(ch);
                }
            }
        }
        char u=0;
        for(char i:arr2.keySet())
        {
            u=i;
        }
        return u;
    }
}