//use line sweep -> when have to get onverlaping max something

//use line sweep+sort when tc is high, eg- meeting room2, then sort.

// • // use diff array (no sort) -> when coordinates are small (e.g., <= 10^5)
// • // use line sweep + sort -> when coordinates are huge (e.g., up to 10^9, like Meeting Rooms II) (It's based on coordinate size, not time complexity!)


class Solution {
    public boolean isCovered(int[][] log, int left, int right) {
         int [] a= new int[52];
        int max=0;
        int min=102;
        for(int[] l: log){
            a[l[0]]+=1;
            a[l[1]+1]-=1;
           
        }
        int c=0;
        int act=0;
        
        for(int i=1; i<=right; i++){
            act+=a[i];
            if(i>=left && act<=0){
                return false;
            }
          
        }

        return true;
    }
}