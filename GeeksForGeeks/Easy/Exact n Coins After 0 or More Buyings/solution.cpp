class Solution {
    public boolean isPossible(int n) {
        // code here
        int amt= 100 - n;
        if (amt<0){
            return false;
        }
        for (int i=0 ; i*3<=amt ;i++) {
            if ((amt-i*3)%7==0){
                return true;
            }
        }
        return false;
    }
};