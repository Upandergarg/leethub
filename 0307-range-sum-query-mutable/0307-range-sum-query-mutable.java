class NumArray {
    int st[];
    int n;
    int []oA;
    public NumArray(int[] nums) {
      n=nums.length;
        st= new int[4*n];
        oA=nums.clone();
        build(0,0,n-1,oA);
    }
    //my code
    void build(int node,int l,int r , int[] nums){
        if(l==r) {
            st[node]=nums[l];
            return ;
        }
int mid= l+ (r-l)/2;

        build(node*2+1,l, mid,nums);
        build(node*2+2,mid+1,r,nums);

        st[node]= st[node*2+1] +st[node*2+2];
    }

    public void update(int index, int val) {
        up(0,0,n-1,index,val);
    }
    //mycode
    void up(int node, int l, int r, int ind, int val){
        if(l==r){
            oA[ind]=val;
            st[node]=val;
            return;
        }
        int mid=l+ (r-l)/2;
        if(l<=ind && ind<=mid){
 up(node*2+1,l, mid,ind,val);
        }
        else up(node*2+2,mid+1,r,ind,val);

        st[node]= st[node*2+1] + st[node*2+2];

    }
    public int sumRange(int left, int right) {
        return sumt(0,0,n-1,left,right);
    }

    //my code
    int sumt(int node, int l, int r, int ls, int rs){
        //out of the scope
        if(ls>r || rs<l) return 0;

        //in the scope
        if(ls<=l && rs>=r) return st[node];


        //partially

        int mid= l+ (r-l)/2;

     return    sumt(node*2+1,l,mid,ls,rs) + sumt(node*2+2,mid+1,r,ls,rs);

    }
}

/**
 * Your NumArray object will be instantiated and called as such:
 * NumArray obj = new NumArray(nums);
 * obj.update(index,val);
 * int param_2 = obj.sumRange(left,right);
 */