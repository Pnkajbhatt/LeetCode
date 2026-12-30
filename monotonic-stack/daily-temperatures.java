class Solution {
    public int[] dailyTemperatures(int[] temp) {
        Deque<Integer> s = new ArrayDeque<>();
        int[] answer = new int[temp.length];

        for(int i = temp.length-1; i >= 0; i--){
            while(!s.isEmpty() && temp[i] >= temp[s.peek()]){
                s.pop();
            }
            if(s.isEmpty()){
                answer[i] = 0;
            }else{
                answer[i] = s.peek() - i;
            }
            s.push(i);
        }
        return answer;
    }
}