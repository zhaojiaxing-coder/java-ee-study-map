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
        Integer[][] arr1 = new Integer[2][2];
        arr1[0][0] = 4;
        arr1[0][1] = 3;
        arr1[1][0] = 2;
        arr1[1][1] = 4;
        for (Integer[] row : arr1) {
            Arrays.sort(row, (a, b) -> b - a);
        }
        for (Integer[] a : arr1) {
            System.out.print(Arrays.toString(a));
        }
    }
}

