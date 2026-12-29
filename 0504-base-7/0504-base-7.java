class Solution {
    public String convertToBase7(int num) {
        String res ="";
        int n =num;
        if(num==0){
            return "0";
        }
        if(num<0){
            num =- num;
        }
        while(num>0){
            int bits = num%7;

            num /= 7;
            res = bits+ res;
        }
        if(n<0){
            return "-"+res;
        }
        return res;
    }
}