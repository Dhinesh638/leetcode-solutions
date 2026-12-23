class Solution {
    public boolean backspaceCompare(String s, String t) {
        
          int a=s.length();
          int b=t.length();
          StringBuilder arr=new StringBuilder();
          StringBuilder arr1=new StringBuilder();
          for(int i=0;i<a;i++)
          {
            char ch=s.charAt(i);
            if(ch!='#')
            {
                arr.append(ch);
            }
            else
            {
                if(arr.length()>0)
                {
                arr.deleteCharAt(arr.length()-1);
                }
            }
          }
          for(int i=0;i<b;i++)
          {
            char ch=t.charAt(i);
            if(ch!='#')
            {
                arr1.append(ch);
            }
            else
            {
                if(arr1.length()>0)
                {
                arr1.deleteCharAt(arr1.length()-1);
                }
            }
          }
          return arr.toString().equals(arr1.toString());
    }
}