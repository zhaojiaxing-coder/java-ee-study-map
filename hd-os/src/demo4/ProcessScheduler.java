package demo4;

import java.util.*;

class PCB {
    String name;         // 进程名称
    int arrivalTime;     // 到达时间
    int burstTime;       // 所需服务时间
    int runnedTime = 0;  // 已运行时间（仅用于RR）
    int finishedTime = 0;// 完成时间（用于计算周转时间）

    public PCB(String name, int arrivalTime, int burstTime) {
        this.name = name;
        this.arrivalTime = arrivalTime;
        this.burstTime = burstTime;
    }

    // 周转时间 = 完成时间 - 到达时间
    int getTurnaroundTime() {
        return finishedTime - arrivalTime;
    }

    // 带权周转时间 = 周转时间 / 服务时间
    double getWeightedTurnaroundTime() {
        return (double) getTurnaroundTime() / burstTime;
    }
}

public class ProcessScheduler {
    static Scanner scanner = new Scanner(System.in);
    static List<PCB> processes = new ArrayList<>();  // 所有进程列表
    static int timeSlice = 2; // 时间片长度（可调整）

    public static void main(String[] args) {
        inputProcesses(); // 输入进程信息

        System.out.println("选择调度算法：1.FCFS 2.SJF 3.RR");
        int choice = scanner.nextInt();

        // 根据用户选择执行不同的调度算法
        switch (choice) {
            case 1 -> fcfs();
            case 2 -> sjf();
            case 3 -> rr();
            default -> System.out.println("选择错误");
        }
    }

    // 输入进程的基本信息
    static void inputProcesses() {
        System.out.print("请输入进程数：");
        int n = scanner.nextInt();
        for (int i = 0; i < n; i++) {
            System.out.print("进程名：");
            String name = scanner.next();
            System.out.print("到达时间：");
            int at = scanner.nextInt();
            System.out.print("服务时间：");
            int bt = scanner.nextInt();
            processes.add(new PCB(name, at, bt));
        }
    }

    // 1. 先来先服务 FCFS
    static void fcfs() {
        // 按到达时间排序
        processes.sort(Comparator.comparingInt(p -> p.arrivalTime));
        int time = 0;
        for (PCB p : processes) {
            if (time < p.arrivalTime) time = p.arrivalTime;
            time += p.burstTime;
            p.finishedTime = time;
        }
        printResult("FCFS");
    }

    // 2. 短作业优先 SJF（非抢占）
    static void sjf() {
        List<PCB> ready = new ArrayList<>();
        int time = 0, finished = 0;
        while (finished < processes.size()) {
            // 收集到达的进程加入就绪队列
            for (PCB p : processes) {
                if (p.arrivalTime <= time && !ready.contains(p) && p.finishedTime == 0)
                    ready.add(p);
            }

            // 按服务时间升序排序
            ready.sort(Comparator.comparingInt(p -> p.burstTime));
            if (!ready.isEmpty()) {
                PCB p = ready.remove(0);
                time = Math.max(time, p.arrivalTime);
                time += p.burstTime;
                p.finishedTime = time;
                finished++;
            } else {
                time++; // 没有进程可调度，时间前进
            }
        }
        printResult("SJF");
    }

    // 3. 时间片轮转 RR
    static void rr() {
        Queue<PCB> queue = new LinkedList<>();
        int time = 0;
        List<PCB> remaining = new ArrayList<>(processes); // 用于判断是否有新进程到达

        while (!queue.isEmpty() || !remaining.isEmpty()) {
            // 检查是否有新进程到达，加入队列
            Iterator<PCB> it = remaining.iterator();
            while (it.hasNext()) {
                PCB p = it.next();
                if (p.arrivalTime <= time) {
                    queue.offer(p);
                    it.remove();
                }
            }

            if (queue.isEmpty()) {
                time++;
                continue;
            }

            PCB current = queue.poll(); // 当前运行进程
            int runTime = Math.min(timeSlice, current.burstTime - current.runnedTime);
            current.runnedTime += runTime;
            time += runTime;

            if (current.runnedTime == current.burstTime) {
                current.finishedTime = time; // 运行完毕
            } else {
                queue.offer(current); // 未完成则继续排队
            }
        }
        printResult("RR");
    }

    // 打印调度结果及平均值
    static void printResult(String title) {
        System.out.println("\n[" + title + "]调度结果：");
        double totalTurnaround = 0;
        double totalWeighted = 0;

        for (PCB p : processes) {
            int tat = p.getTurnaroundTime();
            double wtat = p.getWeightedTurnaroundTime();
            System.out.printf("进程 %s: 周转时间=%d, 带权周转时间=%.2f\n", p.name, tat, wtat);
            totalTurnaround += tat;
            totalWeighted += wtat;
        }

        int n = processes.size();
        System.out.printf("平均周转时间：%.2f\n", totalTurnaround / n);
        System.out.printf("平均带权周转时间：%.2f\n", totalWeighted / n);
    }
}
