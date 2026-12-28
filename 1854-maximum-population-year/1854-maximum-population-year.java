//use line sweep -> when have to get onverlaping max something

//use line sweep+sort when tc is high, eg- meeting room2, then sort.

class Solution {
    public int maximumPopulation(int[][] log) {
        int [] a= new int[2051];
        int max=0;
        int min=102;
        for(int[] l: log){
            a[l[0]]+=1;
            a[l[1]]-=1;
            min=Math.min(min,l[0]);
            max=Math.max(max,l[1]);
        }
        int c=0;
        int act=0;
        int ans=0;
        for(int i=min; i<=max; i++){
            act+=a[i];
            if(c<act){
                  c=Math.max(c,act);
                ans=i;
            }
          
        }

        return ans;
    }
}