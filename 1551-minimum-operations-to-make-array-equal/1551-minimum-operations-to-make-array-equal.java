class Solution {
    public int minOperations(int n) {
        int i=0;
        int j=n-1;
       int  ans=0;
        while(i<j){
int l= 2*i+1;
int r=2*j+1;
ans+=(r-l)/2;

i++;
j--;

        }
        return ans;
    }
}