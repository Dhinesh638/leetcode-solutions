class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {

        int a=ransomNote.length();
        int b=magazine.length();
        HashMap<Character,Integer> arr=new HashMap<>();
        for(int i=0;i<b;i++)
        {
            char ch=magazine.charAt(i);
            arr.put(ch,arr.getOrDefault(ch,0)+1);
        }

        for(int i=0;i<a;i++)
        {
            char ch=ransomNote.charAt(i);
            if(arr.containsKey(ch))
            {
                if(arr.get(ch)>0)
                {
                    arr.put(ch,arr.get(ch)-1);
                }
                if(arr.get(ch)==0)
                {
                    arr.remove(ch);
                }
            }
            else
            {
                return false;
            }
        }

    return true;  
    }
}