class Solution {
    public boolean canBeEqual(int[] target, int[] arr) {
        
        int a=target.length;
        HashMap<Integer,Integer> arr1=new HashMap<>();
        for(int i=0;i<a;i++)
        {
            arr1.put(target[i],arr1.getOrDefault(target[i],0)+1);
        }
        int c=0;
        for(int i=0;i<a;i++)
        {
            if(arr1.containsKey(arr[i]))
            {
                if(arr1.get(arr[i])>0)
                {
                    c++;
                    arr1.put(arr[i],arr1.get(arr[i])-1);
                }
            }
        }
        if(c==a)
        {
            return true;
        }
        else
        {
            return false;
        }
    }
}