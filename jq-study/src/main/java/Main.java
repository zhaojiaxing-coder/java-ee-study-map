import java.io.IOException;
import java.util.List;

/**
 * KNN Iris分类器主程序
 * 
 * 程序流程：
 * 1. 读取预处理后的CSV数据文件
 * 2. 初始化KNN分类器（K=3）
 * 3. 执行5折交叉验证
 * 4. 计算并输出评估指标
 * 
 * 运行方法：
 * javac *.java
 * java Main
 */
public class Main {
    
    // 配置参数
    private static final String DATA_FILE_PATH = "D:\\Program Files\\Git_JavaEE_Code\\java-ee_-test_-code\\jq-study\\data\\data1\\clean_iris.csv";
    private static final int K_FOLD = 5;  // 5折交叉验证
    private static final int K_NEIGHBORS = 3;  // KNN中的K值
    
    public static void main(String[] args) {
        System.out.println("===========================================");
        System.out.println("     KNN Iris花卉分类实验");
        System.out.println("===========================================");
        System.out.println("配置参数:");
        System.out.println("  数据文件: " + DATA_FILE_PATH);
        System.out.println("  K折交叉验证: " + K_FOLD + "折");
        System.out.println("  KNN邻居数: " + K_NEIGHBORS);
        System.out.println("===========================================");
        System.out.println();
        
        try {
            // 步骤1: 加载数据
            System.out.println("步骤1: 加载数据...");
            List<double[]> rawData = DataLoader.loadData(DATA_FILE_PATH);
            
            if (rawData.isEmpty()) {
                System.err.println("错误：未加载到任何数据！");
                return;
            }
            
            // 显示数据集信息
            DataLoader.printDatasetInfo(rawData);
            
            // 步骤2: 分离特征和标签
            System.out.println("步骤2: 分离特征和标签...");
            double[][] features = DataLoader.getFeatures(rawData);
            int[] labels = DataLoader.getLabels(rawData);
            
            System.out.println("特征矩阵大小: " + features.length + " × " + features[0].length);
            System.out.println("标签数组大小: " + labels.length);
            System.out.println();
            
            // 步骤3: 初始化KNN分类器
            System.out.println("步骤3: 初始化KNN分类器...");
            KNN knn = new KNN(K_NEIGHBORS);
            System.out.println();
            
            // 步骤4: 执行K折交叉验证
            System.out.println("步骤4: 执行" + K_FOLD + "折交叉验证...");
            CrossValidation crossValidation = new CrossValidation(K_FOLD);
            CrossValidation.CrossValidationResult cvResult = 
                crossValidation.crossValidate(features, labels, knn);
            System.out.println();
            
            // 步骤5: 输出最终结果
            System.out.println("步骤5: 生成最终评估报告...");
            printFinalResults(cvResult);
            
        } catch (IOException e) {
            System.err.println("文件读取错误: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("程序执行出错: " + e.getMessage());
            e.printStackTrace();
        }
        
        System.out.println("===========================================");
        System.out.println("           实验完成！");
        System.out.println("===========================================");
    }
    
    /**
     * 打印最终的交叉验证结果
     * 
     * @param cvResult 交叉验证结果对象
     */
    private static void printFinalResults(CrossValidation.CrossValidationResult cvResult) {
        System.out.println("===========================================");
        System.out.println("         最终实验结果");
        System.out.println("===========================================");
        
        // 打印平均准确率
        System.out.printf("平均准确率 (Accuracy): %.4f (%.2f%%)%n", 
                         cvResult.averageAccuracy, cvResult.averageAccuracy * 100);
        System.out.println();
        
        // 打印各类别的详细指标
        String[] classNames = {"Iris-setosa", "Iris-versicolor", "Iris-virginica"};
        
        System.out.println("各类别平均性能指标:");
        System.out.println("-------------------------------------------");
        System.out.printf("%-15s %-12s %-12s%n", "类别", "精确率", "召回率");
        System.out.println("-------------------------------------------");
        
        for (int i = 0; i < 3; i++) {
            System.out.printf("%-15s %-12.4f %-12.4f%n", 
                             classNames[i], 
                             cvResult.averagePrecisions[i],
                             cvResult.averageRecalls[i]);
        }
        System.out.println("-------------------------------------------");
        
        // 计算宏平均
        double macroPrecision = (cvResult.averagePrecisions[0] + 
                               cvResult.averagePrecisions[1] + 
                               cvResult.averagePrecisions[2]) / 3.0;
        double macroRecall = (cvResult.averageRecalls[0] + 
                            cvResult.averageRecalls[1] + 
                            cvResult.averageRecalls[2]) / 3.0;
        
        System.out.printf("%-15s %-12.4f %-12.4f%n", "宏平均", macroPrecision, macroRecall);
        System.out.println();
        
        // 显示各折的详细结果
        System.out.println("各折详细结果:");
        System.out.println("-------------------------------------------");
        for (CrossValidation.FoldResult fold : cvResult.foldDetails) {
            System.out.printf("第%d折 - 准确率: %.4f (%.2f%%)%n", 
                             fold.foldNumber, fold.accuracy, fold.accuracy * 100);
        }
        System.out.println("-------------------------------------------");
        System.out.println();
        
        // 性能分析
        analyzePerformance(cvResult);
    }
    
    /**
     * 分析模型性能
     * 
     * @param cvResult 交叉验证结果
     */
    private static void analyzePerformance(CrossValidation.CrossValidationResult cvResult) {
        System.out.println("性能分析:");
        System.out.println("-------------------------------------------");
        
        double accuracy = cvResult.averageAccuracy;
        
        if (accuracy >= 0.95) {
            System.out.println("🌟 优秀性能：准确率 ≥ 95%");
        } else if (accuracy >= 0.90) {
            System.out.println("✅ 良好性能：准确率 ≥ 90%");
        } else if (accuracy >= 0.80) {
            System.out.println("⚠️  一般性能：准确率 ≥ 80%");
        } else {
            System.out.println("❌ 性能有待提升：准确率 < 80%");
        }
        
        // 分析各类别表现
        String[] classNames = {"Iris-setosa", "Iris-versicolor", "Iris-virginica"};
        System.out.println();
        System.out.println("各类别表现分析:");
        
        for (int i = 0; i < 3; i++) {
            double precision = cvResult.averagePrecisions[i];
            double recall = cvResult.averageRecalls[i];
            
            System.out.printf("%s: ", classNames[i]);
            
            if (precision >= 0.9 && recall >= 0.9) {
                System.out.println("表现优秀 ✓");
            } else if (precision >= 0.8 && recall >= 0.8) {
                System.out.println("表现良好 ✓");
            } else {
                System.out.println("需要改进 ✗");
                if (precision < 0.8) {
                    System.out.printf("  - 精确率偏低(%.2f%%)，可能存在误报问题%n", precision * 100);
                }
                if (recall < 0.8) {
                    System.out.printf("  - 召回率偏低(%.2f%%)，可能存在漏报问题%n", recall * 100);
                }
            }
        }
        
        System.out.println();
        System.out.println("💡 改进建议:");
        System.out.println("1. 尝试不同的K值（如K=1, 5, 7）观察性能变化");
        System.out.println("2. 考虑对特征进行标准化处理");
        System.out.println("3. 增加更多的交叉验证折数");
        System.out.println("4. 尝试其他距离度量方法");
        System.out.println("-------------------------------------------");
    }
}