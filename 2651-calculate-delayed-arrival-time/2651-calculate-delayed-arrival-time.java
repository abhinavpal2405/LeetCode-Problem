class Solution {
    public int findDelayedArrivalTime(int arrivalTime, int delayedTime) {
        int totalTime = arrivalTime + delayedTime;
        if(totalTime == 24){
            return 0;
        }else if(totalTime > 24){
            int repeatTime = totalTime %24;
            return repeatTime;
        }
        return totalTime;
    }
}