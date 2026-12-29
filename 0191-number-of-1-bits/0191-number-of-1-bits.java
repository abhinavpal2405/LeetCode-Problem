class Solution {
    public int hammingWeight(int n) {
        int count=0;
        while(n>0){
            int bits=n%2;
            if(bits==1){
                count++;
            }
            n /=2;
            
        }
        return count;
    }
}