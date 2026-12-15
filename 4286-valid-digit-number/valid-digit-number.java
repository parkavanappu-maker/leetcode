class Solution {
    public boolean validDigit(int n, int x) {

        String a = String.valueOf(n);
        String b = String.valueOf(x);

        if(a.contains(b) && !a.startsWith(b)){
            return true;
        } 
        return false;
    }
}