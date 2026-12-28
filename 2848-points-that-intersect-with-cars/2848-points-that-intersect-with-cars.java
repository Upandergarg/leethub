class Solution {
    public int numberOfPoints(List<List<Integer>> nums) {
        int [] a= new int[102];
        int max=0;
        int min=102;
        for(List<Integer> l: nums){
            a[l.get(0)]+=1;
            a[l.get(1)+1]-=1;
            min=Math.min(min,l.get(0));
            max=Math.max(max,l.get(1));
        }
        int c=0;
        int act=0;
        for(int i=min; i<=max; i++){
            act+=a[i];
            if(act==0) c++;
        }

        return max-min -c+1;
    }
}