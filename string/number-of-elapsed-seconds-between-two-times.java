class Solution {
    public int secondsBetweenTimes(String startTime, String endTime) {
        int sH = Integer.parseInt(startTime.substring(0,2))  * 60 * 60;
        int sM = Integer.parseInt(startTime.substring(3,5)) * 60;
        int sS = Integer.parseInt(startTime.substring(6,8)) * 1;
        int eH = Integer.parseInt(endTime.substring(0,2)) * 60 * 60;
        int eM = Integer.parseInt(endTime.substring(3,5)) * 60;
        int eS = Integer.parseInt(endTime.substring(6,8))* 1;

        int startTimeInSec = sH + sM + sS;
        int endingTimeInSec = eH + eM + eS;

        return endingTimeInSec - startTimeInSec;
    }
}