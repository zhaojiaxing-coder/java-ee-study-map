import java.util.*;

/**
 * K折交叉验证实现类
 * <p>
 * K折交叉验证原理：
 * 1. 将数据集随机分成K个大小相等的子集（折）
 * 2. 对于每一折：
 *    - 将该折作为测试集
 *    - 将其余K-1折合并作为训练集
 *    - 在训练集上训练模型，在测试集上评估性能
 * 3. 计算K次评估结果的平均值作为最终性能指标
 * <p>
 * 优点：
 * - 充分利用数据，每个样本都会被用作训练和测试
 * - 减少模型评估的方差
 * - 结果更加可靠和稳定
 */
public class CrossValidation {
    
    private int kFold;  // K折数
    
    /**
     * 构造函数
     * 
     * @param kFold K折交叉验证的折数
     */
    public CrossValidation(int kFold) {
        this.kFold = kFold;
        System.out.println("K折交叉验证初始化，K=" + kFold);
    }
    
    /**
     * 执行K折交叉验证
     * 
     * @param features 特征矩阵
     * @param labels 标签数组
     * @param knn KNN分类器实例
     * @return 交叉验证结果，包含每次折叠的评估指标
     */
    public CrossValidationResult crossValidate(double[][] features, int[] labels, KNN knn) {
        int dataSize = features.length;
        
        // 验证数据一致性
        if (dataSize != labels.length) {
            throw new IllegalArgumentException("特征和标签数量不匹配");
        }
        
        if (dataSize < kFold) {
            throw new IllegalArgumentException("数据量不足以进行" + kFold + "折交叉验证");
        }
        
        System.out.println("=== 开始 " + kFold + " 折交叉验证 ===");
        System.out.println("数据总量: " + dataSize);
        System.out.println("每折大约: " + (dataSize / kFold) + " 个样本");
        System.out.println();
        
        // 存储每次折叠的结果
        List<FoldResult> foldResults = new ArrayList<>();
        
        // 创建数据索引并随机打乱（确保随机性）
        Integer[] indices = new Integer[dataSize];
        for (int i = 0; i < dataSize; i++) {
            indices[i] = i;
        }
        Collections.shuffle(Arrays.asList(indices), new Random(42)); // 固定种子保证结果可重现
        
        // 执行K折交叉验证
        for (int fold = 0; fold < kFold; fold++) {
            System.out.println("--- 第 " + (fold + 1) + " 折 ---");
            
            // 划分训练集和测试集
            DatasetSplit split = createTrainTestSplit(features, labels, indices, fold);
            
            // 使用KNN进行预测
            int[] predictions = knn.predictBatch(
                split.testFeatures, 
                split.trainFeatures, 
                split.trainLabels
            );
            
            // 计算评估指标
            FoldResult foldResult = evaluateFold(
                predictions, 
                split.testLabels, 
                fold + 1
            );
            
            foldResults.add(foldResult);
            System.out.println();
        }
        
        // 计算平均结果
        CrossValidationResult cvResult = calculateAverageResults(foldResults);
        
        // 显示总结
        printCrossValidationSummary(cvResult);
        
        return cvResult;
    }
    
    /**
     * 根据指定折创建训练集和测试集
     * 
     * @param features 原始特征矩阵
     * @param labels 原始标签数组
     * @param shuffledIndices 打乱后的索引数组
     * @param fold 当前折号（从0开始）
     * @return 包含训练集和测试集的数据划分对象
     */
    private DatasetSplit createTrainTestSplit(double[][] features, int[] labels, 
                                            Integer[] shuffledIndices, int fold) {
        int dataSize = features.length;
        int foldSize = dataSize / kFold;
        
        // 计算当前折的起始和结束位置
        int testStart = fold * foldSize;
        int testEnd = (fold == kFold - 1) ? dataSize : (fold + 1) * foldSize;
        int testSize = testEnd - testStart;
        int trainSize = dataSize - testSize;
        
        // 创建训练集和测试集
        double[][] trainFeatures = new double[trainSize][4];
        int[] trainLabels = new int[trainSize];
        double[][] testFeatures = new double[testSize][4];
        int[] testLabels = new int[testSize];
        
        int trainIndex = 0;
        int testIndex = 0;
        
        // 根据索引分配数据到训练集和测试集
        for (int i = 0; i < dataSize; i++) {
            int originalIndex = shuffledIndices[i];
            
            if (i >= testStart && i < testEnd) {
                // 测试集
                testFeatures[testIndex] = Arrays.copyOf(features[originalIndex], 4);
                testLabels[testIndex] = labels[originalIndex];
                testIndex++;
            } else {
                // 训练集
                trainFeatures[trainIndex] = Arrays.copyOf(features[originalIndex], 4);
                trainLabels[trainIndex] = labels[originalIndex];
                trainIndex++;
            }
        }
        
        return new DatasetSplit(trainFeatures, trainLabels, testFeatures, testLabels);
    }
    
    /**
     * 评估单次折叠的结果
     * 
     * @param predictions 预测结果
     * @param actualLabels 实际标签
     * @param foldNumber 折号
     * @return 折叠评估结果
     */
    private FoldResult evaluateFold(int[] predictions, int[] actualLabels, int foldNumber) {
        // 计算基本统计量
        int correct = 0;
        int total = predictions.length;
        
        // 混淆矩阵：confusionMatrix[actual][predicted]
        int[][] confusionMatrix = new int[3][3];
        
        for (int i = 0; i < total; i++) {
            int actual = actualLabels[i];
            int predicted = predictions[i];
            
            confusionMatrix[actual][predicted]++;
            
            if (actual == predicted) {
                correct++;
            }
        }
        
        // 计算各项指标
        double accuracy = (double) correct / total;
        
        // 为每个类别计算精确率和召回率
        double[] precisions = new double[3];
        double[] recalls = new double[3];
        
        for (int classId = 0; classId < 3; classId++) {
            // 精确率 = TP / (TP + FP)
            int tp = confusionMatrix[classId][classId];
            int fp = 0;
            for (int i = 0; i < 3; i++) {
                if (i != classId) {
                    fp += confusionMatrix[i][classId];
                }
            }
            precisions[classId] = (tp + fp == 0) ? 0.0 : (double) tp / (tp + fp);
            
            // 召回率 = TP / (TP + FN)
            int fn = 0;
            for (int j = 0; j < 3; j++) {
                if (j != classId) {
                    fn += confusionMatrix[classId][j];
                }
            }
            recalls[classId] = (tp + fn == 0) ? 0.0 : (double) tp / (tp + fn);
        }
        
        FoldResult result = new FoldResult(foldNumber, accuracy, precisions, recalls, confusionMatrix);
        result.printFoldResult();
        
        return result;
    }
    
    /**
     * 计算所有折叠的平均结果
     * 
     * @param foldResults 各折叠结果列表
     * @return 交叉验证总体结果
     */
    private CrossValidationResult calculateAverageResults(List<FoldResult> foldResults) {
        int numFolds = foldResults.size();
        
        double avgAccuracy = 0.0;
        double[] avgPrecisions = new double[3];
        double[] avgRecalls = new double[3];
        
        // 累加各折叠结果
        for (FoldResult foldResult : foldResults) {
            avgAccuracy += foldResult.accuracy;
            
            for (int i = 0; i < 3; i++) {
                avgPrecisions[i] += foldResult.precisions[i];
                avgRecalls[i] += foldResult.recalls[i];
            }
        }
        
        // 计算平均值
        avgAccuracy /= numFolds;
        for (int i = 0; i < 3; i++) {
            avgPrecisions[i] /= numFolds;
            avgRecalls[i] /= numFolds;
        }
        
        return new CrossValidationResult(avgAccuracy, avgPrecisions, avgRecalls, foldResults);
    }
    
    /**
     * 打印交叉验证总结
     * 
     * @param result 交叉验证结果
     */
    private void printCrossValidationSummary(CrossValidationResult result) {
        System.out.println("=== " + kFold + " 折交叉验证总结 ===");
        System.out.printf("平均准确率(Accuracy): %.4f (%.2f%%)%n", 
                         result.averageAccuracy, result.averageAccuracy * 100);
        
        String[] classNames = {"Iris-setosa", "Iris-versicolor", "Iris-virginica"};
        System.out.println("\n各类别平均指标:");
        for (int i = 0; i < 3; i++) {
            System.out.printf("  %s:%n", classNames[i]);
            System.out.printf("    平均精确率(Precision): %.4f (%.2f%%)%n", 
                            result.averagePrecisions[i], result.averagePrecisions[i] * 100);
            System.out.printf("    平均召回率(Recall): %.4f (%.2f%%)%n", 
                            result.averageRecalls[i], result.averageRecalls[i] * 100);
        }
    }
    
    // ===== 内部类定义 =====
    
    /**
     * 数据集划分结果
     */
    private static class DatasetSplit {
        double[][] trainFeatures;
        int[] trainLabels;
        double[][] testFeatures;
        int[] testLabels;
        
        DatasetSplit(double[][] trainFeatures, int[] trainLabels, 
                    double[][] testFeatures, int[] testLabels) {
            this.trainFeatures = trainFeatures;
            this.trainLabels = trainLabels;
            this.testFeatures = testFeatures;
            this.testLabels = testLabels;
        }
    }
    
    /**
     * 单次折叠的评估结果
     */
    public static class FoldResult {
        int foldNumber;
        double accuracy;
        double[] precisions;
        double[] recalls;
        int[][] confusionMatrix;
        
        FoldResult(int foldNumber, double accuracy, double[] precisions, 
                  double[] recalls, int[][] confusionMatrix) {
            this.foldNumber = foldNumber;
            this.accuracy = accuracy;
            this.precisions = precisions;
            this.recalls = recalls;
            this.confusionMatrix = confusionMatrix;
        }
        
        void printFoldResult() {
            System.out.printf("准确率: %.4f (%.2f%%)%n", accuracy, accuracy * 100);
            
            String[] classNames = {"setosa", "versicolor", "virginica"};
            for (int i = 0; i < 3; i++) {
                System.out.printf("  %s - 精确率: %.4f, 召回率: %.4f%n", 
                                classNames[i], precisions[i], recalls[i]);
            }
        }
    }
    
    /**
     * 交叉验证总体结果
     */
    public static class CrossValidationResult {
        public final double averageAccuracy;
        public final double[] averagePrecisions;
        public final double[] averageRecalls;
        public final List<FoldResult> foldDetails;
        
        CrossValidationResult(double averageAccuracy, double[] averagePrecisions, 
                             double[] averageRecalls, List<FoldResult> foldDetails) {
            this.averageAccuracy = averageAccuracy;
            this.averagePrecisions = averagePrecisions;
            this.averageRecalls = averageRecalls;
            this.foldDetails = foldDetails;
        }
    }
}