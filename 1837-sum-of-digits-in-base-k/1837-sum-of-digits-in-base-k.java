class Solution {
    public int sumBase(int n, int k) {
        int sum =0;
        while(n>0){
            int bits =n%k;
            sum +=bits;
            n /=k;
        }
        return sum;
        
    }
}