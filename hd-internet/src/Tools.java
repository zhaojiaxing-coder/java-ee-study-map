public class Tools {
    // CRC校验核心方法：生成校验码（checkCode=null时）或验证数据（checkCode不为null时）
    public static String isRightData(String data, String generatorPolynomial, String checkCode) {
        // 生成校验码时，在数据后补（生成多项式长度-1）个0
        if (checkCode == null) {
            int appendLen = generatorPolynomial.length() - 1;
            StringBuilder dataBuilder = new StringBuilder(data);
            for (int i = 0; i < appendLen; i++) {
                dataBuilder.append("0");
            }
            data = dataBuilder.toString();
        } else {
            // 验证数据时，拼接数据和校验码
            data += checkCode;
        }

        int polyLen = generatorPolynomial.length();
        // 初始取与多项式等长的片段
        String remainder = data.substring(0, polyLen);
        // 剩余数据
        String remainingData = data.substring(polyLen);

        // 循环计算CRC余数
        while (!remainingData.isEmpty()) {
            // 与多项式异或，更新余数
            remainder = xor(remainder, generatorPolynomial);
            // 移除余数前导0（不影响结果）
            remainder = remainder.replaceFirst("^0+", "");
            // 从剩余数据中补位，使余数长度等于多项式长度
            while (remainder.length() < polyLen && !remainingData.isEmpty()) {
                remainder += remainingData.charAt(0);
                remainingData = remainingData.substring(1);
            }
        }

        // 最后一次异或（若余数长度等于多项式长度）
        if (remainder.length() == polyLen) {
            remainder = xor(remainder, generatorPolynomial);
            remainder = remainder.replaceFirst("^0+", "");
        }

        // 若余数为空，说明校验通过（生成校验码时返回余数作为校验码）
        return remainder.isEmpty() ? "" : remainder;
    }

    // 按位异或运算（两个二进制字符串）
    private static String xor(String a, String b) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < a.length(); i++) {
            // 异或：相同为0，不同为1
            result.append(a.charAt(i) != b.charAt(i) ? '1' : '0');
        }
        return result.toString();
    }
}