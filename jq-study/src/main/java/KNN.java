import java.util.*;

/**
 * K近邻(KNN)分类算法实现类
 * 
 * KNN算法原理：
 * 1. 计算待分类样本与训练集中所有样本的距离
 * 2. 找出距离最近的k个邻居
 * 3. 根据这k个邻居的类别进行投票决定预测类别
 * 
 * 距离度量：使用欧氏距离
 * 欧氏距离公式：d(x,y) = √[Σ(xi-yi)²]
 * 其中xi和yi分别是两个样本在第i个特征上的值
 */
public class KNN {
    
    private int k;  // K值，即考虑最近的邻居数量
    
    /**
     * 构造函数
     * 
     * @param k K近邻算法中的K值
     */
    public KNN(int k) {
        this.k = k;
        System.out.println("KNN分类器初始化，K=" + k);
    }
    
    /**
     * 对单个测试样本进行预测
     * 
     * @param testSample 测试样本的特征向量
     * @param trainFeatures 训练集特征矩阵
     * @param trainLabels 训练集标签向量
     * @return 预测的类别标签
     */
    public int predict(double[] testSample, double[][] trainFeatures, int[] trainLabels) {
        // 1. 计算测试样本与所有训练样本的距离
        int trainSize = trainFeatures.length;
        DistanceLabelPair[] distances = new DistanceLabelPair[trainSize];
        
        for (int i = 0; i < trainSize; i++) {
            double distance = calculateEuclideanDistance(testSample, trainFeatures[i]);
            distances[i] = new DistanceLabelPair(distance, trainLabels[i]);
        }
        
        // 2. 按距离升序排序
        Arrays.sort(distances, Comparator.comparingDouble(pair -> pair.distance));
        
        // 3. 选择最近的k个邻居
        Map<Integer, Integer> classVotes = new HashMap<>();
        int neighborsToConsider = Math.min(k, trainSize);
        
        for (int i = 0; i < neighborsToConsider; i++) {
            int label = distances[i].label;
            classVotes.put(label, classVotes.getOrDefault(label, 0) + 1);
        }
        
        // 4. 投票决定最终类别（选择得票最多的类别）
        int predictedClass = -1;
        int maxVotes = -1;
        
        for (Map.Entry<Integer, Integer> entry : classVotes.entrySet()) {
            if (entry.getValue() > maxVotes) {
                maxVotes = entry.getValue();
                predictedClass = entry.getKey();
            }
        }
        
        return predictedClass;
    }
    
    /**
     * 对多个测试样本进行批量预测
     * 
     * @param testFeatures 测试集特征矩阵
     * @param trainFeatures 训练集特征矩阵
     * @param trainLabels 训练集标签向量
     * @return 预测结果数组
     */
    public int[] predictBatch(double[][] testFeatures, double[][] trainFeatures, int[] trainLabels) {
        int testSize = testFeatures.length;
        int[] predictions = new int[testSize];
        
        System.out.println("正在进行KNN预测，测试样本数: " + testSize);
        
        for (int i = 0; i < testSize; i++) {
            predictions[i] = predict(testFeatures[i], trainFeatures, trainLabels);
            
            // 显示进度（每处理10个样本显示一次）
            if ((i + 1) % 10 == 0 || i == testSize - 1) {
                System.out.printf("已完成: %d/%d (%.1f%%)%n", 
                    i + 1, testSize, (double)(i + 1) / testSize * 100);
            }
        }
        
        return predictions;
    }
    
    /**
     * 计算两个样本之间的欧氏距离
     * <p>
     * 欧氏距离公式：d(x,y) = √[(x1-y1)² + (x2-y2)² + ... + (xn-yn)²]
     * 
     * @param sample1 第一个样本的特征向量
     * @param sample2 第二个样本的特征向量
     * @return 两个样本之间的欧氏距离
     */
    private double calculateEuclideanDistance(double[] sample1, double[] sample2) {
        // 验证两个样本的维度是否相同
        if (sample1.length != sample2.length) {
            throw new IllegalArgumentException(
                "样本维度不匹配: " + sample1.length + " vs " + sample2.length);
        }
        
        double sumSquaredDifferences = 0.0;
        
        // 计算各维度差值的平方和
        for (int i = 0; i < sample1.length; i++) {
            double difference = sample1[i] - sample2[i];
            sumSquaredDifferences += difference * difference;
        }
        
        // 开平方根得到欧氏距离
        return Math.sqrt(sumSquaredDifferences);
    }
    
    /**
     * 内部类：用于存储距离和对应标签的配对
     */
    private static class DistanceLabelPair {
        double distance;  // 样本间距离
        int label;        // 对应的类别标签
        
        DistanceLabelPair(double distance, int label) {
            this.distance = distance;
            this.label = label;
        }
    }
    
    /**
     * 获取当前K值
     * 
     * @return K值
     */
    public int getK() {
        return k;
    }
    
    /**
     * 设置新的K值
     * 
     * @param k 新的K值
     */
    public void setK(int k) {
        this.k = k;
        System.out.println("K值已更新为: " + k);
    }
}