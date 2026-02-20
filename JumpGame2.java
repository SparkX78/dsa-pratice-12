import java.util.*;

public class JumpGame2 {

    static int[] dp;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] nums = new int[n];

        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        // If only one element → already at destination
        if (n == 1) {
            System.out.println(0);
            return;
        }

        // If first element is 0 → can't move
        if (nums[0] == 0) {
            System.out.println(-1);
            return;
        }

        dp = new int[n];
        Arrays.fill(dp, -1);

        int ans = minJumps(nums, 0);

        if (ans == Integer.MAX_VALUE) {
            System.out.println(-1);
        } else {
            System.out.println(ans);
        }
    }

    private static int minJumps(int[] nums, int index) {

        // If reached or crossed last index
        if (index >= nums.length - 1) {
            return 0;
        }

        // If already computed
        if (dp[index] != -1) {
            return dp[index];
        }

        int minJump = Integer.MAX_VALUE;

        // Try all possible jumps from current index
        for (int jump = 1; jump <= nums[index]; jump++) {

            if (index + jump < nums.length) {

                int result = minJumps(nums, index + jump);

                if (result != Integer.MAX_VALUE) {
                    minJump = Math.min(minJump, result + 1);
                }
            }
        }

        dp[index] = minJump;
        return minJump;
    }
}