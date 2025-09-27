import java.util.Arrays;

/**
 * @author ZJX
 * @version 1.0
 * @descption
 * @since 2025/9/27 11:49
 */
public class T {
    public boolean wiggleMaxLength(int[] nums) {
        if (nums.length < 2) {
            return true;  // 长度小于2，直接认为可以形成摆动序列
        }

        // 两个状态：up 表示上升，down 表示下降
        boolean up = false, down = false;

        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > nums[i - 1]) {
                // 如果当前元素大于前一个元素，说明是上升
                if (!up) {
                    up = true;
                    down = false; // 重置下降状态
                }
            } else if (nums[i] < nums[i - 1]) {
                // 如果当前元素小于前一个元素，说明是下降
                if (!down) {
                    down = true;
                    up = false;  // 重置上升状态
                }
            }
        }

        // 如果存在交替变化，返回 true，否则返回 false
        return up || down;
    }


    public static void main(String[] args) {
        int [] nums = {-1, -7, -4, -9, -2, -5};
        Arrays.sort(nums);
        for (int num : nums) {
            System.out.print(num);
        }
        T t = new T();
        System.out.println(t.wiggleMaxLength(nums));

        int[][] arr = {
                {3, 5},
                {1, 4},
                {2, 7}
        };

        // 按每行的第 0 个元素升序排序
        Arrays.sort(arr, (a, b) -> Integer.compare(a[0], b[0]));

        System.out.println(Arrays.deepToString(arr));
        // 输出 [[1, 4, 9], [2, 7, 8], [3, 5, 6]]
    }
}

