import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class Main {

    // 预处理后的数据文件，默认直接读取 Python 脚本生成的 clean_iris.csv
    private static final String DATA_FILE = "data/data1/clean_iris.csv";

    // Iris 数据集固定有 4 个特征、3 个类别
    private static final int FEATURE_COUNT = 4;
    private static final int CLASS_COUNT = 3;

    // KNN 里的 K 值，以及交叉验证的折数
    private static final int K_NEIGHBORS = 3;
    private static final int K_FOLD = 5;

    // 仅用于输出时显示类别名称，便于课堂讲解
    private static final String[] CLASS_NAMES = {
            "Iris-setosa",
            "Iris-versicolor",
            "Iris-virginica"
    };

    public static void main(String[] args) {
        // 如果命令行传入了路径，就优先使用传入路径；否则使用默认数据文件
        String filePath = args.length > 0 ? args[0] : DATA_FILE;

        System.out.println("===========================================");
        System.out.println("         Iris KNN 分类实验");
        System.out.println("===========================================");
        System.out.println("数据文件: " + filePath);
        System.out.println("K 值: " + K_NEIGHBORS);
        System.out.println("交叉验证: " + K_FOLD + " 折");
        System.out.println();

        try {
            // 第 1 步：读取预处理后的 CSV 数据
            List<double[]> data = loadData(filePath);
            if (data.isEmpty()) {
                System.err.println("错误: 没有读取到任何有效数据。");
                return;
            }

            // 打印数据集基本信息，帮助理解输入数据长什么样
            printDataInfo(data);

            // 第 2 步：把“特征”和“标签”拆开，便于后面做训练和测试
            double[][] features = new double[data.size()][FEATURE_COUNT];
            int[] labels = new int[data.size()];
            splitFeaturesAndLabels(data, features, labels);

            // 第 3 步：使用 5 折交叉验证评估 KNN 分类效果
            runCrossValidation(features, labels);
        } catch (IOException e) {
            System.err.println("文件读取失败: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("程序运行失败: " + e.getMessage());
        }
    }

    /**
     * 读取 CSV 文件。
     * 每一行的数据格式为：
     * 特征1,特征2,特征3,特征4,类别标签
     */
    private static List<double[]> loadData(String filePath) throws IOException {
        List<double[]> data = new ArrayList<>();
        Path path = Path.of(filePath);

        try (BufferedReader reader = Files.newBufferedReader(path)) {
            String line;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null) {
                lineNumber++;
                line = line.trim();

                if (line.isEmpty()) {
                    continue;
                }

                String[] parts = line.split(",");
                if (parts.length != 5) {
                    System.err.println("警告: 第 " + lineNumber + " 行格式错误，已跳过。");
                    continue;
                }

                try {
                    double[] row = new double[5];

                    // 前 4 列是特征值
                    for (int i = 0; i < FEATURE_COUNT; i++) {
                        row[i] = Double.parseDouble(parts[i].trim());
                    }

                    // 第 5 列是类别标签
                    row[4] = Integer.parseInt(parts[4].trim());
                    data.add(row);
                } catch (NumberFormatException e) {
                    System.err.println("警告: 第 " + lineNumber + " 行无法解析，已跳过。");
                }
            }
        }

        return data;
    }

    /**
     * 打印数据集信息，方便确认数据有没有读对。
     */
    private static void printDataInfo(List<double[]> data) {
        int[] count = new int[CLASS_COUNT];
        for (double[] row : data) {
            int label = (int) row[4];
            if (label >= 0 && label < CLASS_COUNT) {
                count[label]++;
            }
        }

        System.out.println("数据集信息:");
        System.out.println("样本数: " + data.size());
        System.out.println("特征数: " + FEATURE_COUNT);
        System.out.println("类别数: " + CLASS_COUNT);
        System.out.println("类别分布:");
        for (int i = 0; i < CLASS_COUNT; i++) {
            System.out.println("  " + CLASS_NAMES[i] + ": " + count[i]);
        }

        System.out.println();
        System.out.println("前 5 条样本:");
        for (int i = 0; i < Math.min(5, data.size()); i++) {
            double[] row = data.get(i);
            System.out.printf("  [%.1f, %.1f, %.1f, %.1f] -> %d%n",
                    row[0], row[1], row[2], row[3], (int) row[4]);
        }
        System.out.println();
    }

    /**
     * 把每行数据拆成：
     * features: 只保存 4 个特征
     * labels:   只保存最后的类别标签
     */
    private static void splitFeaturesAndLabels(List<double[]> data, double[][] features, int[] labels) {
        for (int i = 0; i < data.size(); i++) {
            double[] row = data.get(i);
            System.arraycopy(row, 0, features[i], 0, FEATURE_COUNT);
            labels[i] = (int) row[4];
        }
    }

    /**
     * 5 折交叉验证主流程：
     * 1. 先打乱样本顺序
     * 2. 每次取 1 折当测试集，其余 4 折当训练集
     * 3. 用训练集做 KNN 预测
     * 4. 统计准确率、精确率、召回率
     * 5. 最后对 5 次结果求平均
     */
    private static void runCrossValidation(double[][] features, int[] labels) {
        if (features.length != labels.length) {
            throw new IllegalArgumentException("特征和标签数量不一致。");
        }
        if (features.length < K_FOLD) {
            throw new IllegalArgumentException("样本数量不足，无法进行 " + K_FOLD + " 折交叉验证。");
        }

        Integer[] index = new Integer[features.length];
        for (int i = 0; i < features.length; i++) {
            index[i] = i;
        }

        // 固定随机种子，保证每次运行划分结果一致，便于复现
        Collections.shuffle(Arrays.asList(index), new Random(42));

        double accuracySum = 0.0;
        double[] precisionSum = new double[CLASS_COUNT];
        double[] recallSum = new double[CLASS_COUNT];
        double[] foldAccuracy = new double[K_FOLD];

        System.out.println("开始进行 " + K_FOLD + " 折交叉验证:");
        System.out.println();

        for (int fold = 0; fold < K_FOLD; fold++) {
            int foldSize = features.length / K_FOLD;
            int testStart = fold * foldSize;
            int testEnd = (fold == K_FOLD - 1) ? features.length : (fold + 1) * foldSize;
            int testSize = testEnd - testStart;
            int trainSize = features.length - testSize;

            double[][] trainX = new double[trainSize][FEATURE_COUNT];
            int[] trainY = new int[trainSize];
            double[][] testX = new double[testSize][FEATURE_COUNT];
            int[] testY = new int[testSize];

            int trainIndex = 0;
            int testIndex = 0;

            // 当前折作为测试集，其余折作为训练集
            for (int i = 0; i < features.length; i++) {
                int originalIndex = index[i];
                if (i >= testStart && i < testEnd) {
                    testX[testIndex] = Arrays.copyOf(features[originalIndex], FEATURE_COUNT);
                    testY[testIndex] = labels[originalIndex];
                    testIndex++;
                } else {
                    trainX[trainIndex] = Arrays.copyOf(features[originalIndex], FEATURE_COUNT);
                    trainY[trainIndex] = labels[originalIndex];
                    trainIndex++;
                }
            }

            // 使用 KNN 对这一折的测试集逐个预测
            int[] prediction = predictBatch(testX, trainX, trainY);

            // 根据预测结果和真实标签计算评估指标
            int[][] confusion = buildConfusionMatrix(prediction, testY);
            double accuracy = calculateAccuracy(confusion, testY.length);
            double[] precision = calculatePrecision(confusion);
            double[] recall = calculateRecall(confusion);

            accuracySum += accuracy;
            foldAccuracy[fold] = accuracy;
            for (int i = 0; i < CLASS_COUNT; i++) {
                precisionSum[i] += precision[i];
                recallSum[i] += recall[i];
            }

            printFoldResult(fold + 1, accuracy, precision, recall);
        }

        // 对 5 折的结果求平均，作为最终结果
        double avgAccuracy = accuracySum / K_FOLD;
        double[] avgPrecision = new double[CLASS_COUNT];
        double[] avgRecall = new double[CLASS_COUNT];
        for (int i = 0; i < CLASS_COUNT; i++) {
            avgPrecision[i] = precisionSum[i] / K_FOLD;
            avgRecall[i] = recallSum[i] / K_FOLD;
        }

        printFinalResult(avgAccuracy, avgPrecision, avgRecall, foldAccuracy);
    }

    /**
     * 批量预测测试集。
     * 本质上就是对测试集中的每个样本都调用一次 predictOne。
     */
    private static int[] predictBatch(double[][] testX, double[][] trainX, int[] trainY) {
        int[] result = new int[testX.length];
        for (int i = 0; i < testX.length; i++) {
            result[i] = predictOne(testX[i], trainX, trainY);
        }
        return result;
    }

    /**
     * KNN 的核心预测逻辑：
     * 1. 计算测试样本到所有训练样本的距离
     * 2. 按距离从小到大排序
     * 3. 取最近的 K 个邻居投票
     * 4. 票数最多的类别就是预测结果
     */
    private static int predictOne(double[] sample, double[][] trainX, int[] trainY) {
        double[][] distanceAndLabel = new double[trainX.length][2];

        // 保存“距离 + 类别标签”
        for (int i = 0; i < trainX.length; i++) {
            distanceAndLabel[i][0] = euclideanDistance(sample, trainX[i]);
            distanceAndLabel[i][1] = trainY[i];
        }

        // 距离越小，说明两个样本越相似
        Arrays.sort(distanceAndLabel, Comparator.comparingDouble(item -> item[0]));

        Map<Integer, Integer> vote = new HashMap<>();
        int limit = Math.min(K_NEIGHBORS, trainX.length);

        // 统计最近 K 个邻居的投票情况
        for (int i = 0; i < limit; i++) {
            int label = (int) distanceAndLabel[i][1];
            vote.put(label, vote.getOrDefault(label, 0) + 1);
        }

        // 选择得票最多的类别作为最终预测类别
        int bestLabel = -1;
        int maxVote = -1;
        for (Map.Entry<Integer, Integer> entry : vote.entrySet()) {
            if (entry.getValue() > maxVote) {
                maxVote = entry.getValue();
                bestLabel = entry.getKey();
            }
        }

        return bestLabel;
    }

    /**
     * 欧氏距离公式：
     * sqrt((x1-y1)^2 + (x2-y2)^2 + ... + (xn-yn)^2)
     */
    private static double euclideanDistance(double[] a, double[] b) {
        double sum = 0.0;
        for (int i = 0; i < a.length; i++) {
            double diff = a[i] - b[i];
            sum += diff * diff;
        }
        return Math.sqrt(sum);
    }

    /**
     * 混淆矩阵：
     * confusion[真实类别][预测类别]
     * 例如 confusion[1][2] 表示：
     * 真实是 1 类，但被预测成 2 类的样本数
     */
    private static int[][] buildConfusionMatrix(int[] prediction, int[] actual) {
        int[][] confusion = new int[CLASS_COUNT][CLASS_COUNT];

        for (int i = 0; i < actual.length; i++) {
            confusion[actual[i]][prediction[i]]++;
        }

        return confusion;
    }

    /**
     * 准确率 = 预测正确的样本数 / 总样本数
     */
    private static double calculateAccuracy(int[][] confusion, int total) {
        int correct = 0;
        for (int i = 0; i < CLASS_COUNT; i++) {
            correct += confusion[i][i];
        }
        return (double) correct / total;
    }

    /**
     * 精确率 Precision：
     * 对某一类来说，预测成这一类的样本中，有多少是真的这一类
     * 公式：TP / (TP + FP)
     */
    private static double[] calculatePrecision(int[][] confusion) {
        double[] precision = new double[CLASS_COUNT];

        for (int cls = 0; cls < CLASS_COUNT; cls++) {
            int tp = confusion[cls][cls];
            int fp = 0;
            for (int row = 0; row < CLASS_COUNT; row++) {
                if (row != cls) {
                    fp += confusion[row][cls];
                }
            }
            precision[cls] = (tp + fp == 0) ? 0.0 : (double) tp / (tp + fp);
        }

        return precision;
    }

    /**
     * 召回率 Recall：
     * 对某一类来说，真实属于这一类的样本中，有多少被成功找出来了
     * 公式：TP / (TP + FN)
     */
    private static double[] calculateRecall(int[][] confusion) {
        double[] recall = new double[CLASS_COUNT];

        for (int cls = 0; cls < CLASS_COUNT; cls++) {
            int tp = confusion[cls][cls];
            int fn = 0;
            for (int col = 0; col < CLASS_COUNT; col++) {
                if (col != cls) {
                    fn += confusion[cls][col];
                }
            }
            recall[cls] = (tp + fn == 0) ? 0.0 : (double) tp / (tp + fn);
        }

        return recall;
    }

    /**
     * 打印单折结果，便于观察每一折的表现。
     */
    private static void printFoldResult(int fold, double accuracy, double[] precision, double[] recall) {
        System.out.println("第 " + fold + " 折结果:");
        System.out.printf("  准确率: %.4f (%.2f%%)%n", accuracy, accuracy * 100);
        for (int i = 0; i < CLASS_COUNT; i++) {
            System.out.printf("  %s -> 精确率: %.4f, 召回率: %.4f%n",
                    CLASS_NAMES[i], precision[i], recall[i]);
        }
        System.out.println();
    }

    /**
     * 打印最终平均结果。
     * 这里除了输出每个类别的平均精确率、召回率，
     * 还额外输出了宏平均指标，便于整体观察模型表现。
     */
    private static void printFinalResult(double avgAccuracy, double[] avgPrecision,
                                         double[] avgRecall, double[] foldAccuracy) {
        System.out.println("===========================================");
        System.out.println("              最终结果");
        System.out.println("===========================================");
        System.out.printf("平均准确率: %.4f (%.2f%%)%n", avgAccuracy, avgAccuracy * 100);
        System.out.println();
        System.out.println("各类别平均指标:");
        for (int i = 0; i < CLASS_COUNT; i++) {
            System.out.printf("  %s -> 精确率: %.4f, 召回率: %.4f%n",
                    CLASS_NAMES[i], avgPrecision[i], avgRecall[i]);
        }

        double macroPrecision = 0.0;
        double macroRecall = 0.0;
        for (int i = 0; i < CLASS_COUNT; i++) {
            macroPrecision += avgPrecision[i];
            macroRecall += avgRecall[i];
        }
        macroPrecision /= CLASS_COUNT;
        macroRecall /= CLASS_COUNT;

        System.out.println();
        System.out.printf("宏平均精确率: %.4f%n", macroPrecision);
        System.out.printf("宏平均召回率: %.4f%n", macroRecall);
        System.out.println();
        System.out.println("各折准确率:");
        for (int i = 0; i < foldAccuracy.length; i++) {
            System.out.printf("  第 %d 折: %.4f (%.2f%%)%n",
                    i + 1, foldAccuracy[i], foldAccuracy[i] * 100);
        }
    }
}
