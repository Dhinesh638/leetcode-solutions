class Solution {
    public boolean isAnagram(String s, String t) {

        // 1. brute force
        
        // int a=s.length();
        // int b=t.length();
        // StringBuilder a1=new StringBuilder(s);
        // StringBuilder b1=new StringBuilder(t);
        // int flag=0;
        // if(a!=b)
        // {
        //     return false;
        // }
        // else
        // {
        //     for(int i=0;i<a;i++)
        //     {
        //         char ch=a1.charAt(i);
        //         flag=0;
        //         for(int j=0;j<b1.length();j++)
        //         {
        //             char ch1=b1.charAt(j);
        //             if(ch==ch1)
        //             {
        //                 b1.deleteCharAt(j);
        //                 flag=1;
        //                 break;
        //             }
        //         }
        //         if(flag==0)
        // {
        //     return false;
        // }
        //     }
        // }
        // return true;

        // 2. hashmap

        // int a=s.length();
        // int b=t.length();
        // if(a!=b)
        // {
        //     return false;
        // }
        // else
        // {
        //     HashMap<Character,Integer> arr=new HashMap<>();
        //     for(int i=0;i<a;i++)
        //     {
        //         char ch=s.charAt(i);
        //         arr.put(ch,arr.getOrDefault(ch,0)+1);
        //     }
        //     for(int i=0;i<b;i++)
        //     {
        //         char ch=t.charAt(i);
        //         if(arr.getOrDefault(ch,0)>0)
        //         {
        //             arr.put(ch,arr.get(ch)-1);
        //             if(arr.get(ch)==0)
        //             {
        //                 arr.remove(ch);
        //             }
        //         }
        //         else
        //         {
        //             return false;
        //         }
        //     }
        // }
        // return true;

        int a=s.length();
        int b=t.length();
        if(a!=b)
        {
            return false;
        }
        else
        {
            int[] arr=new int[26];
            for(int i=0;i<a;i++)
            {
                char ch=s.charAt(i);
                arr[ch-'a']++;
            }
            for(int i=0;i<b;i++)
            {
                char ch=t.charAt(i);
                arr[ch-'a']--;
            }
            for(int i=0;i<26;i++)
            {
                if(arr[i]!=0)
                {
                    return false;
                }
            }
        }
        return true;
    }
}