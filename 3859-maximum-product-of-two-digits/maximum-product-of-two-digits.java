class Solution {
    public int maxProduct(int n) {

        int c=0;
        int temp=n;
        while(temp!=0)
        {
            c++;
            temp=temp/10;

        }
        int[] arr=new int[c];
        for(int i=0;i<c;i++)
        {
            arr[i]=n%10;
            n=n/10;
        }
        Arrays.sort(arr);
        if(arr.length==1)
        {
            return arr[0];
        }
        else
        {
            return arr[c-1]*arr[c-2];
        }
        
        
    }
}