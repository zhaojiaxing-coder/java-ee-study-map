package demo3;

import java.util.*;

class Activity {
    int index;
    int start;
    int end;
    
    public Activity(int index, int start, int end) {
        this.index = index;
        this.start = start;
        this.end = end;
    }
}

public class ActivitySelection {
    public static void solveActivitySelection(int[] startTimes, int[] endTimes) {
        int n = startTimes.length;
        List<Activity> activities = new ArrayList<>();
        
        // 创建活动列表
        for (int i = 0; i < n; i++) {
            activities.add(new Activity(i + 1, startTimes[i], endTimes[i]));
        }
        
        // 按结束时间排序（题目假设已排序，这里仅为完整性保留）
        activities.sort(Comparator.comparingInt(a -> a.end));
        
        List<Activity> selected = new ArrayList<>();
        selected.add(activities.get(0));  // 第一个活动总是被选中
        int lastEndTime = activities.get(0).end;
        
        // 贪心选择
        for (int i = 1; i < n; i++) {
            if (activities.get(i).start >= lastEndTime) {
                selected.add(activities.get(i));
                lastEndTime = activities.get(i).end;
            }
        }
        
        // 输出结果
        System.out.println("活动安排解决方案：");
        System.out.println("活动编号\t开始时间\t结束时间");
        for (Activity act : selected) {
            System.out.printf("%d\t\t%d\t\t%d%n", act.index, act.start, act.end);
        }
        System.out.println("总活动数: " + selected.size());
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("请输入活动数量: ");
        int n = scanner.nextInt();
        
        int[] startTimes = new int[n];
        int[] endTimes = new int[n];
        
        System.out.println("请依次输入每个活动的开始时间:");
        for (int i = 0; i < n; i++) {
            startTimes[i] = scanner.nextInt();
        }
        
        System.out.println("请依次输入每个活动的结束时间:");
        for (int i = 0; i < n; i++) {
            endTimes[i] = scanner.nextInt();
        }
        
        solveActivitySelection(startTimes, endTimes);
        scanner.close();
    }
}