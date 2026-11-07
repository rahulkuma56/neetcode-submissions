class Solution {
    public int reverse(int x) {
        System.out.println("input:: "+x+"\n Integer.MIN_VALUE::"+Integer.MIN_VALUE+"\nInteger.MAX_VALUE::"+Integer.MAX_VALUE);
        int op = 0;
        boolean f = false;
        if(x == 0){
            return 0;
        }

        while(x != 0){
            int m = x % 10;
            long sum = (long) op * 10 + m;
            //op = (op * 10) + m;
            if(sum < Integer.MIN_VALUE || sum > Integer.MAX_VALUE){
            return 0;
            }
            op = (int)sum;
            x = x/10; 
        }
        
        return op;
    

    }
}
