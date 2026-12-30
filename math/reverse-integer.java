class Solution {
public int reverse(int x) {
    Long newNum = 0L; // Use long to handle potential overflow
    int sign = x < 0 ? -1 : 1;
    x = Math.abs(x);
    while(x != 0){
            long i = x % 10;
            newNum = newNum*10 + i;
            x = x/10;
    }
   if (newNum > Integer.MAX_VALUE || newNum < Integer.MIN_VALUE) {
    return 0;
}
    
    return (int) (sign * newNum);
}
}