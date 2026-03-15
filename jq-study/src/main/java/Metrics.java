/**
 * 机器学习评估指标计算类
 * 
 * 实现常用的分类评估指标：
 * 1. Accuracy（准确率）- 整体分类正确的比例
 * 2. Precision（精确率）- 预测为正类中真正为正类的比例
 * 3. Recall（召回率）- 实际正类中被正确预测的比例
 * 
 * 指标计算公式说明：
 * 
 * Accuracy = (TP + TN) / (TP + TN + FP + FN)
 * 其中：TP=True Positive, TN=True Negative, FP=False Positive, FN=False Negative
 * 
 * Precision = TP / (TP + FP)
 * 衡量预测的准确性，关注"预测为正类的样本中有多少是真的正类"
 * 
 * Recall = TP / (TP + FN)  
 * 衡量检测的完整性，关注"真实的正类样本中有多少被找到了"
 * 
 * F1-Score = 2 * (Precision * Recall) / (Precision + Recall)
 * Precision和 Recall的调和平均数
 */
public class Metrics {
    
    /**
     * 计算准确率
     * 
     * 准确率 = 正确预测的样本数 / 总样本数
     * 
     * @param predictions 预测结果数组
     * @param actualLabels 实际标签数组
     * @return 准确率 (0.0 到 1.0之间)
     */
    public static double calculateAccuracy(int[] predictions, int[] actualLabels) {
        // 验证输入参数
        if (predictions.length != actualLabels.length) {
            throw new IllegalArgumentException("预测结果和实际标签长度不匹配");
        }
        
        if (predictions.length == 0) {
            throw new IllegalArgumentException("输入数组不能为空");
        }
        
        int correctPredictions = 0;
        int totalSamples = predictions.length;
        
        // 统计正确预测的数量
        for (int i = 0; i < totalSamples; i++) {
            if (predictions[i] == actualLabels[i]) {
                correctPredictions++;
            }
        }
        
        double accuracy = (double) correctPredictions / totalSamples;
        
        System.out.printf("准确率计算: %d/%d = %.4f (%.2f%%)%n", 
                         correctPredictions, totalSamples, accuracy, accuracy * 100);
        
        return accuracy;
    }
    
    /**
     * 计算多类别精确率
     * 
     * 对于每个类别：Precision = TP / (TP + FP)
     * 
     * @param predictions 预测结果数组
     * @param actualLabels 实际标签数组
     * @param numClasses 类别总数
     * @return 各类别的精确率数组
     */
    public static double[] calculatePrecision(int[] predictions, int[] actualLabels, int numClasses) {
        if (predictions.length != actualLabels.length) {
            throw new IllegalArgumentException("预测结果和实际标签长度不匹配");
        }
        
        // 初始化混淆矩阵
        // confusionMatrix[actual][predicted] 表示实际为actual类别但预测为predicted类别的样本数
        int[][] confusionMatrix = new int[numClasses][numClasses];
        
        // 构建混淆矩阵
        for (int i = 0; i < predictions.length; i++) {
            int actual = actualLabels[i];
            int predicted = predictions[i];
            
            // 验证标签有效性
            if (actual < 0 || actual >= numClasses || predicted < 0 || predicted >= numClasses) {
                throw new IllegalArgumentException("标签值超出有效范围 [0, " + (numClasses-1) + "]");
            }
            
            confusionMatrix[actual][predicted]++;
        }
        
        // 计算每个类别的精确率
        double[] precisions = new double[numClasses];
        
        for (int classId = 0; classId < numClasses; classId++) {
            // TP: 正确预测为该类别的样本数
            int truePositives = confusionMatrix[classId][classId];
            
            // FP: 错误预测为该类别的样本数（实际不是该类别但预测是该类别）
            int falsePositives = 0;
            for (int actualClass = 0; actualClass < numClasses; actualClass++) {
                if (actualClass != classId) {
                    falsePositives += confusionMatrix[actualClass][classId];
                }
            }
            
            // 精确率 = TP / (TP + FP)
            precisions[classId] = (truePositives + falsePositives == 0) ? 
                                 0.0 : (double) truePositives / (truePositives + falsePositives);
            
            System.out.printf("类别%d精确率: %d/(%d+%d) = %.4f%n", 
                             classId, truePositives, truePositives, falsePositives, precisions[classId]);
        }
        
        return precisions;
    }
    
    /**
     * 计算多类别召回率
     * 
     * 对于每个类别：Recall = TP / (TP + FN)
     * 
     * @param predictions 预测结果数组
     * @param actualLabels 实际标签数组
     * @param numClasses 类别总数
     * @return 各类别的召回率数组
     */
    public static double[] calculateRecall(int[] predictions, int[] actualLabels, int numClasses) {
        if (predictions.length != actualLabels.length) {
            throw new IllegalArgumentException("预测结果和实际标签长度不匹配");
        }
        
        // 初始化混淆矩阵
        int[][] confusionMatrix = new int[numClasses][numClasses];
        
        // 构建混淆矩阵
        for (int i = 0; i < predictions.length; i++) {
            int actual = actualLabels[i];
            int predicted = predictions[i];
            
            if (actual < 0 || actual >= numClasses || predicted < 0 || predicted >= numClasses) {
                throw new IllegalArgumentException("标签值超出有效范围 [0, " + (numClasses-1) + "]");
            }
            
            confusionMatrix[actual][predicted]++;
        }
        
        // 计算每个类别的召回率
        double[] recalls = new double[numClasses];
        
        for (int classId = 0; classId < numClasses; classId++) {
            // TP: 正确预测为该类别的样本数
            int truePositives = confusionMatrix[classId][classId];
            
            // FN: 错误预测为其他类别的样本数（实际是该类别但预测不是该类别）
            int falseNegatives = 0;
            for (int predictedClass = 0; predictedClass < numClasses; predictedClass++) {
                if (predictedClass != classId) {
                    falseNegatives += confusionMatrix[classId][predictedClass];
                }
            }
            
            // 召回率 = TP / (TP + FN)
            recalls[classId] = (truePositives + falseNegatives == 0) ? 
                              0.0 : (double) truePositives / (truePositives + falseNegatives);
            
            System.out.printf("类别%d召回率: %d/(%d+%d) = %.4f%n", 
                             classId, truePositives, truePositives, falseNegatives, recalls[classId]);
        }
        
        return recalls;
    }
    
    /**
     * 计算F1分数
     * 
     * F1 = 2 * (Precision * Recall) / (Precision + Recall)
     * 
     * @param precision 精确率
     * @param recall 召回率
     * @return F1分数
     */
    public static double calculateF1Score(double precision, double recall) {
        if (precision + recall == 0) {
            return 0.0;
        }
        
        double f1 = 2 * (precision * recall) / (precision + recall);
        System.out.printf("F1分数计算: 2*(%.4f*%.4f)/(%.4f+%.4f) = %.4f%n", 
                         precision, recall, precision, recall, f1);
        
        return f1;
    }
    
    /**
     * 打印详细的评估报告
     * 
     * @param predictions 预测结果
     * @param actualLabels 实际标签
     * @param classNames 类别名称数组
     */
    public static void printClassificationReport(int[] predictions, int[] actualLabels, String[] classNames) {
        if (predictions.length != actualLabels.length) {
            throw new IllegalArgumentException("预测结果和实际标签长度不匹配");
        }
        
        int numClasses = classNames.length;
        int totalSamples = predictions.length;
        
        System.out.println("=== 分类评估报告 ===");
        System.out.println("总样本数: " + totalSamples);
        System.out.println();
        
        // 计算各项指标
        double accuracy = calculateAccuracy(predictions, actualLabels);
        double[] precisions = calculatePrecision(predictions, actualLabels, numClasses);
        double[] recalls = calculateRecall(predictions, actualLabels, numClasses);
        
        // 打印详细表格
        System.out.printf("%-15s %-10s %-10s %-10s %-10s%n", 
                         "类别", "精确率", "召回率", "F1分数", "支持数");
        System.out.println("-".repeat(65));
        
        int[] support = new int[numClasses]; // 各类别的实际样本数
        
        // 统计各类别的实际样本数和支持数
        for (int label : actualLabels) {
            if (label >= 0 && label < numClasses) {
                support[label]++;
            }
        }
        
        // 打印各类别指标
        for (int i = 0; i < numClasses; i++) {
            double f1 = calculateF1Score(precisions[i], recalls[i]);
            System.out.printf("%-15s %-10.4f %-10.4f %-10.4f %-10d%n", 
                             classNames[i], precisions[i], recalls[i], f1, support[i]);
        }
        
        System.out.println("-".repeat(65));
        
        // 计算宏平均和微平均
        double macroPrecision = 0.0;
        double macroRecall = 0.0;
        double macroF1 = 0.0;
        
        for (int i = 0; i < numClasses; i++) {
            macroPrecision += precisions[i];
            macroRecall += recalls[i];
            macroF1 += calculateF1Score(precisions[i], recalls[i]);
        }
        
        macroPrecision /= numClasses;
        macroRecall /= numClasses;
        macroF1 /= numClasses;
        
        System.out.printf("%-15s %-10.4f %-10.4f %-10.4f %-10d%n", 
                         "宏平均", macroPrecision, macroRecall, macroF1, totalSamples);
        
        System.out.printf("%-15s %-10.4f %-10.4f %-10.4f %-10d%n", 
                         "准确率", accuracy, accuracy, accuracy, totalSamples);
        
        System.out.println();
        System.out.printf("整体准确率: %.4f (%.2f%%)%n", accuracy, accuracy * 100);
    }
    
    /**
     * 打印混淆矩阵
     * 
     * @param predictions 预测结果
     * @param actualLabels 实际标签
     * @param classNames 类别名称数组
     */
    public static void printConfusionMatrix(int[] predictions, int[] actualLabels, String[] classNames) {
        if (predictions.length != actualLabels.length) {
            throw new IllegalArgumentException("预测结果和实际标签长度不匹配");
        }
        
        int numClasses = classNames.length;
        int[][] confusionMatrix = new int[numClasses][numClasses];
        
        // 构建混淆矩阵
        for (int i = 0; i < predictions.length; i++) {
            int actual = actualLabels[i];
            int predicted = predictions[i];
            if (actual >= 0 && actual < numClasses && predicted >= 0 && predicted < numClasses) {
                confusionMatrix[actual][predicted]++;
            }
        }
        
        System.out.println("=== 混淆矩阵 ===");
        
        // 打印表头
        System.out.print("实际\\预测");
        for (String className : classNames) {
            System.out.printf("%8s", className.substring(Math.max(0, className.length()-6)));
        }
        System.out.println("  ← 预测类别");
        
        // 打印矩阵内容
        for (int i = 0; i < numClasses; i++) {
            System.out.printf("%8s", classNames[i].substring(Math.max(0, classNames[i].length()-6)));
            for (int j = 0; j < numClasses; j++) {
                System.out.printf("%8d", confusionMatrix[i][j]);
            }
            System.out.println();
        }
        
        System.out.println("↑ 实际类别");
        System.out.println();
    }
}