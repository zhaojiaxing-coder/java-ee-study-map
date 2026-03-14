#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Iris数据集预处理脚本
功能：读取原始iris.data文件，清洗数据并转换为数值格式，保存为clean_iris.csv
"""

import csv
import os

def load_raw_data(file_path):
    """
    加载原始数据文件
    
    参数:
        file_path: 原始数据文件路径
    
    返回:
        list: 包含所有数据行的列表
    """
    data = []
    with open(file_path, 'r', encoding='utf-8') as file:
        for line in file:
            # 去除首尾空白字符
            line = line.strip()
            # 跳过空行
            if line:
                data.append(line)
    return data

def preprocess_data(raw_data):
    """
    预处理数据：将类别字符串转换为数字标签
    
    类别映射：
    Iris-setosa -> 0
    Iris-versicolor -> 1  
    Iris-virginica -> 2
    
    参数:
        raw_data: 原始数据列表
    
    返回:
        list: 处理后的数据列表，每个元素是[float, float, float, float, int]
    """
    processed_data = []
    
    # 定义类别到数字的映射
    class_mapping = {
        'Iris-setosa': 0,
        'Iris-versicolor': 1,
        'Iris-virginica': 2
    }
    
    for line in raw_data:
        # 分割数据
        parts = line.split(',')
        
        # 确保数据格式正确（应该有5个部分）
        if len(parts) == 5:
            try:
                # 提取前4个特征值并转换为浮点数
                sepal_length = float(parts[0])
                sepal_width = float(parts[1])
                petal_length = float(parts[2])
                petal_width = float(parts[3])
                
                # 转换类别标签
                class_label = parts[4].strip()
                if class_label in class_mapping:
                    numeric_label = class_mapping[class_label]
                    
                    # 添加处理后的数据行
                    processed_data.append([
                        sepal_length,
                        sepal_width,
                        petal_length,
                        petal_width,
                        numeric_label
                    ])
            except ValueError:
                # 如果转换失败，跳过这一行
                print(f"警告：无法解析数据行: {line}")
                continue
    
    return processed_data

def save_processed_data(data, output_file):
    """
    保存处理后的数据到CSV文件
    
    参数:
        data: 处理后的数据列表
        output_file: 输出文件路径
    """
    with open(output_file, 'w', newline='', encoding='utf-8') as file:
        writer = csv.writer(file)
        # 写入数据行
        writer.writerows(data)
    
    print(f"数据已保存到: {output_file}")
    print(f"共处理了 {len(data)} 条记录")

def main():
    """
    主函数：执行完整的数据预处理流程
    """
    # 设置文件路径
    input_file = "../data/data1/iris.data"
    output_file = "../data/data1/clean_iris.csv"
    
    print("=== Iris数据集预处理 ===")
    print(f"输入文件: {input_file}")
    print(f"输出文件: {output_file}")
    print()
    
    # 检查输入文件是否存在
    if not os.path.exists(input_file):
        print(f"错误：找不到输入文件 {input_file}")
        return
    
    # 1. 加载原始数据
    print("1. 正在加载原始数据...")
    raw_data = load_raw_data(input_file)
    print(f"   加载了 {len(raw_data)} 行原始数据")
    
    # 2. 预处理数据
    print("2. 正在预处理数据...")
    processed_data = preprocess_data(raw_data)
    print(f"   处理后剩余 {len(processed_data)} 条有效记录")
    
    # 3. 保存处理后的数据
    print("3. 正在保存处理后的数据...")
    save_processed_data(processed_data, output_file)
    
    # 显示一些样本数据
    print("\n=== 样本数据预览 ===")
    print("前5条记录:")
    for i, record in enumerate(processed_data[:5]):
        print(f"  {i+1}: {record}")
    
    print("\n类别分布:")
    class_counts = {}
    for record in processed_data:
        label = int(record[4])
        class_counts[label] = class_counts.get(label, 0) + 1
    
    class_names = ['Iris-setosa', 'Iris-versicolor', 'Iris-virginica']
    for class_id, count in class_counts.items():
        print(f"  {class_names[class_id]} ({class_id}): {count} 条记录")
    
    print("\n预处理完成！")

if __name__ == "__main__":
    main()