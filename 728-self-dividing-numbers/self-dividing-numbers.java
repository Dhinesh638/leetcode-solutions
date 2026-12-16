class Solution {
    public List<Integer> selfDividingNumbers(int left, int right) {

        ArrayList<Integer> arr=new ArrayList<>();
        for(int i=left;i<=right;i++)
        {
            if(i>0 && i<=9)
            {
                arr.add(i);
            }
            else
            {
                int div=i;
                int c=0;
                int d=0;
                while(div!=0)
                {

                    int digit=div%10;
                    div=div/10;
                    if(digit!=0)
                    {
                        if(i%digit==0)
                        {
                            continue;
                        }
                        else
                        {
                            d=1;
                            break;
                        }
                    }
                    else
                    {
                        c=1;
                        break;
                    }
                    
                }
                if(c==0 && d==0)
                {
                    arr.add(i);
                }
            }
        }
        return arr; 
    }
}