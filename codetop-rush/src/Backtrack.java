import java.util.*;

/**
 * @author ZJX
 * @version 1.0
 * @descption 回溯算法
 * @since 2025/11/10 20:22
 */
public class Backtrack {
    List<List<Integer>> ret;
    Deque<Integer> path;
    boolean[] used; // 标记数组：记录元素是否已使用

    public List<List<Integer>> subsets(int[] nums) {
        ret = new LinkedList<>();
        path = new LinkedList<>();
        dfsSubsets(nums, 0);
        return ret;
    }

    public void dfsSubsets(int[] nums, int pos) {
        ret.add(new LinkedList<>(path));
        for (int i = pos; i < nums.length; i++) {
            path.add(nums[i]);
            dfsSubsets(nums, i + 1);
            path.removeLast();
        }
    }

    public List<List<Integer>> combine(int n, int k) {
        ret = new LinkedList<>();
        path = new LinkedList<>();
        dfsCombine(n, k, 1);
        return ret;
    }

    private void dfsCombine(int n, int k, int pos) {
        if (path.size() == k) {
            ret.add(new LinkedList<>(path));
            return;
        }
        for (int i = pos; i <= n - (k - path.size()) + 1; i++) {
            path.add(i);
            dfsCombine(n, k, i + 1);
            path.removeLast();
        }
    }

    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        ret = new LinkedList<>();
        path = new ArrayDeque<>();
        Arrays.sort(candidates);
        dfsCombinationSum(candidates, target, 0, 0);
        return ret;
    }

    private void dfsCombinationSum(int[] candidates, int target, int sum, int pos) {
        if (sum == target) {
            ret.add(new LinkedList<>(path));
            return;
        }
        for (int i = pos; i < candidates.length; i++) {
            int n = candidates[i];
            if (sum + n > target) {
                break; // 剪枝
            }
            path.add(n);
            sum += n;
            dfsCombinationSum(candidates, target, sum, i);
            path.removeLast();
            sum -= n;
        }
    }

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        ret = new LinkedList<>();
        path = new LinkedList<>();
        Arrays.sort(candidates);
        dfsCombinationSum2(candidates, target, 0, 0);
        return ret;
    }

    private void dfsCombinationSum2(int[] candidates, int target, int pos, int sum) {
        if (sum == target) {
            ret.add(new LinkedList<>(path));
            return;
        }
        for (int i = pos; i < candidates.length; i++) {
            int n = candidates[i];
            if (sum + n > target) {
                break;
            }
            if (i > pos && candidates[i] == candidates[i - 1]) {
                continue;
            }
            path.add(n);
            sum += n;
            dfsCombinationSum2(candidates, target, i + 1, sum);
            path.removeLast();
            sum -= n;
        }
    }

    public List<List<Integer>> permute(int[] nums) {
        ret = new LinkedList<>();
        path = new LinkedList<>();
        used = new boolean[nums.length];
        dfsPermute(nums);
        return ret;
    }

    private void dfsPermute(int[] nums) {
        int n = nums.length;
        if (path.size() == nums.length) {
            ret.add(new LinkedList<>(path));
            return;
        }
        for (int i = 0; i < n; i++) {
            if (used[i]) {
                continue;
            }
            path.add(nums[i]);
            used[i] = true;
            dfsPermute(nums);
            path.removeLast();
            used[i] = false;
        }
    }

    public List<List<Integer>> permuteUnique(int[] nums) {
        ret = new LinkedList<>();
        path = new LinkedList<>();
        used = new boolean[nums.length];
        Arrays.sort(nums);
        dfsPermuteUnique(nums);
        return ret;
    }

    private void dfsPermuteUnique(int[] nums) {
        if (path.size() == nums.length) {
            ret.add(new LinkedList<>(path));
            return;
        }
        for (int i = 0; i < nums.length; i++) {
            if (used[i]) {
                continue;
            }
            if (i > 0 && nums[i] == nums[i - 1] && !used[i - 1]) {
                continue;
            }
            used[i] = true;
            path.add(nums[i]);
            dfsPermuteUnique(nums);
            path.removeLast();
            used[i] = false;
        }
    }
}

