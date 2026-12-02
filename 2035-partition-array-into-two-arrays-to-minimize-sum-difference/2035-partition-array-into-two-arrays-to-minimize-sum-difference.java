class Solution {
    public int minimumDifference(int[] nums) {
        int n = nums.length / 2;
        int total = 0;
        for (int i = 0; i < n * 2; i++) {
            total += nums[i];
        }
        int halfsum = total / 2;
        List<List<Integer>> left = subsetSum(nums, 0, n - 1);
        List<List<Integer>> right = subsetSum(nums, n, 2 * n - 1);
        for(int i=0; i<=n; i++){
            Collections.sort(right.get(i));
        }
        int min = Integer.MAX_VALUE;
        for (int i = 0; i <= n; i++) {
            for (int it : left.get(i)) {
                int tar = halfsum - it;
                int g = binarySearch(right.get(n - i), tar);
                min = Math.min(min, Math.abs(total - 2 * (it + g)));
            }
        }
        return min;
    }

     List<List<Integer>>  subsetSum(int num[], int l, int r) {
        List<List<Integer>> res = new ArrayList<>();
        int n = r-l+1;
        int t = 1 << n;
        for(int i=0; i<=n; i++){
             res.add(new ArrayList<>());
        }
        for (int i = 0; i < t; i++) {
           
            int bit = 0;
            int sum = 0;
            for (int j = 0; j < n; j++) {
                if ((i & (1 << j) )!=0) {
                    sum += num[j + l];
                    bit++;
                }
            }
            res.get(bit).add(sum);
        }
        return res;
    }

    int binarySearch(List<Integer> list, int t) {
        int ans = list.get(0);
        int l=0;
        int r=list.size()-1;
        while (l <= r) {
            int mid = l + (r - l) / 2;
            int val = list.get(mid);

            // Update ans if val is closer to t than our previous ans
            if (Math.abs(val - t) < Math.abs(ans - t)) {
                ans = val;
            }

            if (val <= t) {
                l = mid + 1;
            } else {
                // Fix 4: Move left when val > t
                r = mid - 1;
            }
        }
        return ans;
    }
}