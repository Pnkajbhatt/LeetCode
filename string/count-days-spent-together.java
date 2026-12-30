class Solution {
    public int getNumber(String s){
        int [] days = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        int month = Integer.parseInt(s.substring(0,2));
        int date = Integer.parseInt(s.substring(3,5));


        for(int i = 0; i < month-1; i++){
            date+=days[i];
        }

        return date;
    }

    public int countDaysTogether(String arriveAlice, String leaveAlice, String arriveBob, String leaveBob) {
        int aa = getNumber(arriveAlice);
        int la = getNumber(leaveAlice);
        int ab = getNumber(arriveBob);
        int lb = getNumber(leaveBob);

        System.out.println(aa);
        System.out.println(la);
        System.out.println(ab);
        System.out.println(lb);

        int l = Math.max(aa,ab);
        int r = Math.min(la,lb);
        
        int res = r-l+1;
        return Math.max(0,res);
          
    }
}