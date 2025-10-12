public class CRC {

    /**
     * CRC 校验核心方法
     * @param data 原始二进制数据
     * @param generator 生成多项式（如"1011"）
     * @param checkCode 校验码（null时生成校验码，非null时验证）
     * @return 校验结果（空字符串表示通过/生成的校验码）
     */
    public static String crcCheck(String data, String generator, String checkCode) {
        int polyLen = generator.length();  // 获取生成多项式的长度
        String processedData = data;  // 处理数据

        // 生成校验码时补0，验证时拼接校验码
        if (checkCode == null) {
            // 如果没有提供校验码（即生成校验码），在数据末尾添加零，长度为生成多项式长度-1
            processedData += "0".repeat(polyLen - 1);
        } else {
            // 如果提供了校验码，则直接拼接校验码进行验证
            processedData += checkCode;
        }

        // 计算 CRC 余数
        String remainder = calculateCRC(processedData, generator);

        // 返回结果：如果是生成校验码，返回余数；如果是验证，返回空表示通过，不为空表示错误
        return remainder.isEmpty() ? "" : remainder;  // 如果余数为空，表示校验通过
    }

    /**
     * 计算 CRC 校验余数
     * @param data 要处理的数据
     * @param generator 生成多项式
     * @return CRC 余数
     */
    private static String calculateCRC(String data, String generator) {
        int polyLen = generator.length();  // 获取生成多项式的长度
        String remainder = data.substring(0, polyLen);  // 初始余数：取数据的前 polyLen 位
        String remainingData = data.substring(polyLen);  // 剩余数据：去掉已取出的前 polyLen 位

        // 逐步与多项式进行异或运算
        while (!remainingData.isEmpty()) {
            // 执行异或运算：余数与生成多项式进行异或
            remainder = xor(remainder, generator);
            remainder = remainder.replaceFirst("^0+", "");  // 去除前导零

            // 将剩余数据添加到余数中，直到余数的长度等于多项式的长度
            while (remainder.length() < polyLen && !remainingData.isEmpty()) {
                remainder += remainingData.charAt(0);  // 逐个字符添加到余数
                remainingData = remainingData.substring(1);  // 更新剩余数据
            }
        }

        // 最后一次异或运算
        if (remainder.length() == polyLen) {
            remainder = xor(remainder, generator);  // 最后一轮异或
            remainder = remainder.replaceFirst("^0+", "");  // 去除前导零
        }

        return remainder;  // 返回最终的 CRC 余数
    }

    /**
     * 二进制字符串的异或运算
     * @param a 第一个二进制字符串
     * @param b 第二个二进制字符串
     * @return 异或后的结果
     */
    private static String xor(String a, String b) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < a.length(); i++) {
            // 如果两个字符不同，结果为 '1'，相同则为 '0'
            result.append(a.charAt(i) != b.charAt(i) ? '1' : '0');
        }
        return result.toString();  // 返回异或运算结果
    }
}
