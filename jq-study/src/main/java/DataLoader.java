import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * 数据加载器类
 * 功能：从CSV文件中读取处理后的Iris数据集
 * 
 * 数据格式：每行包含5个数值
 * - 前4个：花萼长度、花萼宽度、花瓣长度、花瓣宽度（浮点数）
 * - 第5个：类别标签（整数：0-Iris-setosa, 1-Iris-versicolor, 2-Iris-virginica）
 */
public class DataLoader {
    
    /**
     * 从CSV文件加载数据
     * 
     * @param filePath CSV文件路径
     * @return 包含所有数据记录的二维数组列表
     *         每个double[]包含5个元素：[特征1, 特征2, 特征3, 特征4, 类别标签]
     * @throws IOException 当文件读取失败时抛出
     */
    public static List<double[]> loadData(String filePath) throws IOException {
        List<double[]> data = new ArrayList<>();
        
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            int lineNumber = 0;
            
            // 逐行读取文件
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                
                // 跳过空行
                if (line.trim().isEmpty()) {
                    continue;
                }
                
                try {
                    // 解析一行数据
                    double[] record = parseLine(line);
                    data.add(record);
                } catch (NumberFormatException e) {
                    System.err.println("警告：第" + lineNumber + "行数据格式错误，已跳过: " + line);
                }
            }
        }
        
        System.out.println("成功加载了 " + data.size() + " 条数据记录");
        return data;
    }
    
    /**
     * 解析单行CSV数据
     * 
     * @param line CSV格式的一行数据
     * @return 包含5个元素的double数组
     * @throws NumberFormatException 当数据转换失败时抛出
     */
    private static double[] parseLine(String line) throws NumberFormatException {
        // 按逗号分割
        String[] parts = line.split(",");
        
        // 验证数据格式（应该有5个字段）
        if (parts.length != 5) {
            throw new NumberFormatException("数据字段数量不正确，期望5个，实际" + parts.length + "个");
        }
        
        // 创建结果数组
        double[] record = new double[5];
        
        // 转换前4个特征值为double
        for (int i = 0; i < 4; i++) {
            record[i] = Double.parseDouble(parts[i].trim());
        }
        
        // 转换最后一个字段为整数（类别标签）
        record[4] = Integer.parseInt(parts[4].trim());
        
        return record;
    }
    
    /**
     * 获取数据集的特征矩阵（前4列）
     * 
     * @param data 完整数据集
     * @return 特征矩阵，每行是一个样本的4个特征
     */
    public static double[][] getFeatures(List<double[]> data) {
        double[][] features = new double[data.size()][4];
        
        for (int i = 0; i < data.size(); i++) {
            double[] record = data.get(i);
            // 复制前4个特征值
            System.arraycopy(record, 0, features[i], 0, 4);
        }
        
        return features;
    }
    
    /**
     * 获取数据集的标签向量（第5列）
     * 
     * @param data 完整数据集
     * @return 标签数组
     */
    public static int[] getLabels(List<double[]> data) {
        int[] labels = new int[data.size()];
        
        for (int i = 0; i < data.size(); i++) {
            // 获取第5个元素作为标签（索引4）
            labels[i] = (int) data.get(i)[4];
        }
        
        return labels;
    }
    
    /**
     * 打印数据集的基本信息
     * 
     * @param data 数据集
     */
    public static void printDatasetInfo(List<double[]> data) {
        if (data.isEmpty()) {
            System.out.println("数据集为空");
            return;
        }
        
        System.out.println("=== 数据集信息 ===");
        System.out.println("总记录数: " + data.size());
        System.out.println("特征维度: 4");
        System.out.println("类别数量: 3");
        
        // 统计各类别数量
        int[] classCounts = new int[3];
        for (double[] record : data) {
            int label = (int) record[4];
            if (label >= 0 && label < 3) {
                classCounts[label]++;
            }
        }
        
        System.out.println("类别分布:");
        String[] classNames = {"Iris-setosa", "Iris-versicolor", "Iris-virginica"};
        for (int i = 0; i < 3; i++) {
            System.out.println("  " + classNames[i] + " (" + i + "): " + classCounts[i] + " 条");
        }
        
        // 显示前几条样本数据
        System.out.println("\n前5条样本数据:");
        for (int i = 0; i < Math.min(5, data.size()); i++) {
            double[] record = data.get(i);
            System.out.printf("  样本%d: [%.1f, %.1f, %.1f, %.1f] -> 类别%d%n",
                i + 1, record[0], record[1], record[2], record[3], (int) record[4]);
        }
        System.out.println();
    }
}