class Solution {
    public boolean canAliceWin(int n) {
        if(n<10)
        {
            return false;
        }

        int count = 0;


        

        for(int i=10;i>=1;i--)
        {
            if(n<i && count%2 != 0 )
            {
                return true;
            }
            if(n<i && count%2 == 0 )
            {
                return false;
            }
            n=n-i;
            count++;
        }

        return false;
        
    }
}