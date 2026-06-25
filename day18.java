public class day18 {
    public static int findMin(int[] nums) {
        int n = nums.length;
        int s = 0;
        int e = n - 1;
        int mini = Integer.MAX_VALUE;
        while (s <= e) {
            int mid = s + (e - s) / 2;

            // if array is already sorted
            if (nums[s] <= nums[e]) {
                mini = Math.min(mini, nums[s]);
                break;
            }
            if (nums[s] <= nums[mid]) {
                mini = Math.min(mini, nums[s]);
                s = mid + 1;
            } else {
                mini = Math.min(mini, nums[mid]);
                e = mid - 1;
            }
        }
        return mini;
    }
    
    public static int firstBadVersion(int n) {

        int ans = -1;
        int s = 1;
        int e = n;

        while (s <= e) {
            int mid = s + (e - s) / 2;

            if (isBadVersion(mid)) {
                ans = mid;
                e = mid - 1;
            } else {
                s = mid + 1;
            }
        }
        return ans;
    }
    
    public static int mySqrt(int x) {
        int s = 0;
        int e = x;

        long ans = 0;

        while (s <= e) {
            int mid = s + (e - s) / 2;

            if ((long) mid * mid <= x) {
                ans = mid;
                s = mid + 1;
            } else {
                e = mid - 1;
            }
        }

        return (int) ans;
    }
    
    public static int[] rearrangeArray(int[] nums) {
        int n = nums.length;

        int[] ans = new int[n];

        int posIndex = 0;
        int negIndex = 1;
        for (int i = 0; i < n; i++) {
            if (nums[i] < 0) {
                ans[negIndex] = nums[i];
                negIndex += 2;
            } else {
                ans[posIndex] = nums[i];
                posIndex += 2;
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        // NY-NZ

        // Find Minimum in Rotated Sorted Array(153)
        int[] nums = { 4, 5, 6, 7, 0, 1, 2 };
        System.out.println(findMin(nums));

        // First Bad Version(leetCode->278)
        int n = 5;
        System.out.println(firstBadVersion(n));


        // Sqrt(x) (leetCode-69)
        System.out.println(mySqrt(8));

        // NB-NC

        // Rearrange Array Elements by Sign(leetCode-2149)

        int[] nums1={3,1,-2,-5,2,-4};
        System.out.println();

        rearrangeArray(nums1);
    }
}
