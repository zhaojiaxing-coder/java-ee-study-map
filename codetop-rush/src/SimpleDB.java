
import java.io.*;
import java.util.*;
import java.util.regex.*;

public class SimpleDB {
    // 常量定义（同上，略）
    private static final String DATA_DIR = "data";
    private static final String METADATA_FILE = "metadata.properties";
    private Properties metadata;
    private Map<String, List<Map<String, Object>>> storage;

    // 主函数及初始化方法（同上，略）
    public static void main(String[] args) {
        SimpleDB db = new SimpleDB();
        db.init();
        db.commandLoop();
    }

    private void init() {
        metadata = new Properties();
        storage = new HashMap<>();
        loadMetadata();
        loadStorage();
    }

    // 加载/保存元数据、数据的方法（同上，略）
    private void loadMetadata() { /* 同上 */ }
    private void saveMetadata() { /* 同上 */ }
    private void loadStorage() { /* 同上 */ }
    private void saveStorage() { /* 同上 */ }
    private Object convertValue(String value, String type) { /* 同上 */ }
    private String formatValue(Object value, String type) { /* 同上 */ }


    // 命令行交互（增强查询支持）
    private void commandLoop() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.print("SimpleDB> ");
            String sql = scanner.nextLine().trim();
            if (sql.equalsIgnoreCase("EXIT")) break;

            try {
                // 新增：处理复杂SELECT查询（覆盖所有实验需求）
                if (sql.startsWith("SELECT ")) {
                    handleSelectQuery(sql); 
                } else if (sql.startsWith("CREATE TABLE")) {
                    createTable(sql);
                } else if (sql.startsWith("INSERT INTO")) {
                    insertData(sql);
                } 
                // 其他命令（ALTER/DELETE/UPDATE/DROP/SHOW TABLES）同上，略
                else {
                    System.out.println("Unsupported command: " + sql);
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        saveChanges();
        scanner.close();
    }

    private void saveChanges() { /* 同上 */ }


    // ======================== 核心查询功能实现 ========================

    /**
     * 处理复杂SELECT查询（支持投影、选择、多表连接）
     * 语法支持：
     * 1. SELECT 属性列表 FROM 表名 [WHERE 条件]
     * 2. SELECT 属性列表 FROM 表1,表2,... [WHERE 连接条件+选择条件]
     */
    private void handleSelectQuery(String sql) {
        // 步骤1：解析SQL，提取投影字段、表列表、条件表达式
        QueryParts parts = parseSelectSql(sql);

        // 步骤2：语义检查（表存在性、字段存在性、条件合法性）
        validateQuery(parts);

        // 步骤3：执行查询（连接→选择→投影）
        List<Map<String, Object>> result = executeQuery(parts);

        // 步骤4：输出结果
        printQueryResult(parts, result);
    }

    /**
     * 解析SELECT语句，拆分出投影字段、表列表、条件
     */
    private QueryParts parseSelectSql(String sql) {
        // 正则表达式：匹配SELECT [投影字段] FROM [表列表] [WHERE 条件]
        Pattern pattern = Pattern.compile(
            "SELECT\\s+(.+?)\\s+FROM\\s+(.+?)(\\s+WHERE\\s+(.+?))?;?",
            Pattern.CASE_INSENSITIVE | Pattern.DOTALL
        );
        Matcher matcher = pattern.matcher(sql);

        if (!matcher.find()) {
            throw new IllegalArgumentException("Invalid SELECT syntax (格式错误)");
        }

        // 1. 解析投影字段（支持*或逗号分隔的字段列表，如a.id,name）
        String projectionStr = matcher.group(1).trim();
        List<String> projections = new ArrayList<>();
        if (projectionStr.equals("*")) {
            projections.add("*"); // 特殊标记表示所有字段
        } else {
            for (String col : projectionStr.split(",")) {
                projections.add(col.trim());
            }
        }

        // 2. 解析表列表（如student,score）
        List<String> tables = new ArrayList<>();
        for (String table : matcher.group(2).trim().split(",")) {
            tables.add(table.trim());
        }

        // 3. 解析条件表达式（如id>10 AND student.id=score.sid）
        String whereStr = matcher.group(4);
        List<Condition> conditions = new ArrayList<>();
        if (whereStr != null && !whereStr.isEmpty()) {
            // 按AND拆分条件（支持多个条件组合）
            String[] condParts = whereStr.split("AND", -1);
            for (String cond : condParts) {
                conditions.add(parseCondition(cond.trim()));
            }
        }

        return new QueryParts(projections, tables, conditions);
    }

    /**
     * 解析单个条件（如a.id=18、student.id=score.sid、age>20）
     */
    private Condition parseCondition(String condStr) {
        // 正则：匹配"左操作数 操作符 右操作数"（支持=、<、>）
        Pattern pattern = Pattern.compile(
            "(\\w+\\.?\\w*)\\s*(=|<|>)\\s*(\\w+\\.?\\w*|'[^']*')",
            Pattern.CASE_INSENSITIVE
        );
        Matcher matcher = pattern.matcher(condStr);

        if (!matcher.find()) {
            throw new IllegalArgumentException("Invalid condition: " + condStr);
        }

        String left = matcher.group(1).trim();
        String op = matcher.group(2).trim();
        String right = matcher.group(3).trim();

        // 处理字符串常量（去除单引号）
        if (right.startsWith("'") && right.endsWith("'")) {
            right = right.substring(1, right.length() - 1);
        }

        return new Condition(left, op, right);
    }

    /**
     * 语义检查：验证表、字段存在性，条件合法性
     */
    private void validateQuery(QueryParts parts) {
        // 1. 验证所有表存在
        for (String table : parts.tables) {
            if (!metadata.containsKey(table)) {
                throw new IllegalArgumentException("表不存在: " + table);
            }
        }

        // 2. 验证投影字段存在（若不是*）
        if (!parts.projections.contains("*")) {
            for (String col : parts.projections) {
                validateColumnExists(col, parts.tables);
            }
        }

        // 3. 验证条件合法性（字段存在、类型匹配）
        for (Condition cond : parts.conditions) {
            // 左操作数必须是字段（如a.id或id）
            validateColumnExists(cond.left, parts.tables);
            // 右操作数如果是字段（不是常量），则必须存在
            if (!isConstant(cond.right)) {
                validateColumnExists(cond.right, parts.tables);
            }
            // 验证操作符合法
            if (!Arrays.asList("=", "<", ">").contains(cond.op)) {
                throw new IllegalArgumentException("不支持的操作符: " + cond.op);
            }
        }
    }

    // 辅助方法：验证字段是否存在于指定表中（支持表名.字段名格式）
    private void validateColumnExists(String col, List<String> tables) {
        String[] colParts = col.split("\\.");
        String tableName = null;
        String columnName = col;

        // 处理"表名.字段名"格式（如student.id）
        if (colParts.length == 2) {
            tableName = colParts[0];
            columnName = colParts[1];
            if (!tables.contains(tableName)) {
                throw new IllegalArgumentException("表不存在: " + tableName);
            }
        } else {
            // 未指定表名时，检查字段是否在某个表中（且不重复）
            List<String> possibleTables = new ArrayList<>();
            for (String t : tables) {
                if (hasColumn(t, columnName)) {
                    possibleTables.add(t);
                }
            }
            if (possibleTables.isEmpty()) {
                throw new IllegalArgumentException("字段不存在: " + col);
            }
            if (possibleTables.size() > 1) {
                throw new IllegalArgumentException("字段歧义（需指定表名）: " + col);
            }
            tableName = possibleTables.get(0);
        }

        // 验证表中确实存在该字段
        if (!hasColumn(tableName, columnName)) {
            throw new IllegalArgumentException("表" + tableName + "中不存在字段: " + columnName);
        }
    }

    // 辅助方法：判断表是否包含某个字段
    private boolean hasColumn(String table, String column) {
        String[] cols = metadata.getProperty(table).split(",");
        for (int i = 0; i < cols.length; i += 2) {
            if (cols[i].equals(column)) {
                return true;
            }
        }
        return false;
    }

    // 辅助方法：判断是否为常量（不是字段）
    private boolean isConstant(String value) {
        // 字段格式为"表名.字段名"或"字段名"，常量为数字或字符串
        return !value.matches("\\w+\\.?\\w*");
    }

    /**
     * 执行查询：连接→选择→投影
     */
    private List<Map<String, Object>> executeQuery(QueryParts parts) {
        // 步骤1：执行多表连接（若有多个表）
        List<Map<String, Object>> joinedData = executeJoin(parts.tables);

        // 步骤2：执行选择操作（按WHERE条件过滤）
        List<Map<String, Object>> selectedData = executeSelection(joinedData, parts.conditions);

        // 步骤3：执行投影操作（筛选指定字段）
        return executeProjection(selectedData, parts.projections, parts.tables);
    }

    /**
     * 执行多表连接（嵌套循环连接算法）
     * 例：表1和表2连接→结果与表3连接→最终得到多表连接结果
     */
    private List<Map<String, Object>> executeJoin(List<String> tables) {
        if (tables.size() == 0) {
            throw new IllegalArgumentException("至少指定一个表");
        }

        // 初始数据为第一个表的所有行（字段名格式：表名.字段名）
        List<Map<String, Object>> result = new ArrayList<>();
        String firstTable = tables.get(0);
        for (Map<String, Object> row : storage.get(firstTable)) {
            Map<String, Object> newRow = new HashMap<>();
            for (Map.Entry<String, Object> entry : row.entrySet()) {
                newRow.put(firstTable + "." + entry.getKey(), entry.getValue());
            }
            result.add(newRow);
        }

        // 依次与其他表连接（嵌套循环）
        for (int i = 1; i < tables.size(); i++) {
            String table = tables.get(i);
            List<Map<String, Object>> tableData = storage.get(table);
            List<Map<String, Object>> newResult = new ArrayList<>();

            // 嵌套循环：用当前结果与新表的每一行做笛卡尔积
            for (Map<String, Object> row1 : result) {
                for (Map<String, Object> row2 : tableData) {
                    // 合并两行（字段名带表前缀，避免冲突）
                    Map<String, Object> joinedRow = new HashMap<>(row1);
                    for (Map.Entry<String, Object> entry : row2.entrySet()) {
                        joinedRow.put(table + "." + entry.getKey(), entry.getValue());
                    }
                    newResult.add(joinedRow);
                }
            }
            result = newResult;
        }

        return result;
    }

    /**
     * 执行选择操作（按条件过滤行）
     */
    private List<Map<String, Object>> executeSelection(
            List<Map<String, Object>> data, List<Condition> conditions) {
        List<Map<String, Object>> result = new ArrayList<>();

        for (Map<String, Object> row : data) {
            boolean match = true;
            // 所有条件都满足才保留（AND逻辑）
            for (Condition cond : conditions) {
                if (!evaluateCondition(row, cond)) {
                    match = false;
                    break;
                }
            }
            if (match) {
                result.add(row);
            }
        }

        return result;
    }

    /**
     * 评估单个条件是否满足（如a.id=18、student.age>score.min）
     */
    private boolean evaluateCondition(Map<String, Object> row, Condition cond) {
        // 获取左操作数的值（必须是字段）
        Object leftVal = row.get(cond.left);
        if (leftVal == null) {
            throw new IllegalArgumentException("字段不存在: " + cond.left);
        }

        // 获取右操作数的值（可能是字段或常量）
        Object rightVal;
        if (isConstant(cond.right)) {
            // 右操作数是常量：转换为与左操作数相同的类型
            rightVal = convertConstant(cond.right, leftVal.getClass());
        } else {
            // 右操作数是字段
            rightVal = row.get(cond.right);
            if (rightVal == null) {
                throw new IllegalArgumentException("字段不存在: " + cond.right);
            }
        }

        // 按操作符比较
        if (leftVal instanceof Integer && rightVal instanceof Integer) {
            int l = (Integer) leftVal;
            int r = (Integer) rightVal;
            switch (cond.op) {
                case "=": return l == r;
                case "<": return l < r;
                case ">": return l > r;
            }
        } else if (leftVal instanceof String && rightVal instanceof String) {
            String l = (String) leftVal;
            String r = (String) rightVal;
            switch (cond.op) {
                case "=": return l.equals(r);
                case "<": return l.compareTo(r) < 0; // 字符串字典序
                case ">": return l.compareTo(r) > 0;
            }
        }

        // 类型不匹配（如INT与STRING比较）
        throw new IllegalArgumentException("类型不匹配: " + leftVal.getClass() + " " + cond.op + " " + rightVal.getClass());
    }

    // 辅助方法：将常量转换为目标类型（如"18"→Integer 18）
    private Object convertConstant(String value, Class<?> targetType) {
        if (targetType == Integer.class) {
            try {
                return Integer.parseInt(value);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("常量" + value + "不能转换为INT");
            }
        } else {
            return value; // 字符串直接返回
        }
    }

    /**
     * 执行投影操作（筛选指定字段）
     */
    private List<Map<String, Object>> executeProjection(
            List<Map<String, Object>> data, List<String> projections, List<String> tables) {
        List<Map<String, Object>> result = new ArrayList<>();

        // 如果投影是*，则保留所有字段（但去掉表名前缀，简化输出）
        if (projections.contains("*")) {
            for (Map<String, Object> row : data) {
                Map<String, Object> projectedRow = new HashMap<>();
                for (Map.Entry<String, Object> entry : row.entrySet()) {
                    // 去掉表名前缀（如student.id→id）
                    String colName = entry.getKey().split("\\.")[1];
                    projectedRow.put(colName, entry.getValue());
                }
                result.add(projectedRow);
            }
            return result;
        }

        // 按指定字段投影（支持表名.字段名或字段名）
        for (Map<String, Object> row : data) {
            Map<String, Object> projectedRow = new HashMap<>();
            for (String col : projections) {
                // 处理字段名（补全表名前缀，如id→student.id）
                String fullCol = getFullColumnName(col, tables);
                if (!row.containsKey(fullCol)) {
                    throw new IllegalArgumentException("投影字段不存在: " + col);
                }
                // 存储时用原始字段名（不带表名）
                projectedRow.put(col.split("\\.")[col.split("\\.").length - 1], row.get(fullCol));
            }
            result.add(projectedRow);
        }

        return result;
    }

    // 辅助方法：将字段名补全为"表名.字段名"格式
    private String getFullColumnName(String col, List<String> tables) {
        if (col.contains(".")) {
            return col; // 已指定表名，直接返回
        }
        // 未指定表名时，查找唯一表
        for (String table : tables) {
            if (hasColumn(table, col)) {
                return table + "." + col;
            }
        }
        throw new IllegalArgumentException("字段不存在: " + col);
    }

    /**
     * 打印查询结果
     */
    private void printQueryResult(QueryParts parts, List<Map<String, Object>> result) {
        if (result.isEmpty()) {
            System.out.println("查询结果为空");
            return;
        }

        // 打印表头（投影字段）
        List<String> headers = new ArrayList<>();
        if (parts.projections.contains("*")) {
            headers.addAll(result.get(0).keySet());
        } else {
            for (String col : parts.projections) {
                headers.add(col.split("\\.")[col.split("\\.").length - 1]);
            }
        }
        System.out.println(String.join("\t| ", headers));
        System.out.println("------------------------------------------------");

        // 打印每行数据
        for (Map<String, Object> row : result) {
            List<String> values = new ArrayList<>();
            for (String header : headers) {
                values.add(row.get(header).toString());
            }
            System.out.println(String.join("\t| ", values));
        }
        System.out.println("共 " + result.size() + " 条记录");
    }


    // ======================== 辅助类定义 ========================

    /**
     * 存储查询解析结果的辅助类
     */
    private static class QueryParts {
        List<String> projections; // 投影字段列表（如["id", "name"]或["*"]）
        List<String> tables;      // 表列表（如["student", "score"]）
        List<Condition> conditions; // 条件列表（如[id>10, student.id=score.sid]）

        public QueryParts(List<String> projections, List<String> tables, List<Condition> conditions) {
            this.projections = projections;
            this.tables = tables;
            this.conditions = conditions;
        }
    }

    /**
     * 存储单个条件的辅助类（如left op right）
     */
    private static class Condition {
        String left;  // 左操作数（字段）
        String op;    // 操作符（=、<、>）
        String right; // 右操作数（字段或常量）

        public Condition(String left, String op, String right) {
            this.left = left;
            this.op = op;
            this.right = right;
        }
    }


    // 其他方法（CREATE/INSERT/ALTER等，同上，略）
    private void createTable(String sql) { /* 同上 */ }
    private void insertData(String sql) { /* 同上 */ }
    private void alterTable(String sql) { /* 同上 */ }
    private void deleteData(String sql) { /* 同上 */ }
    private void updateData(String sql) { /* 同上 */ }
    private void dropTable(String sql) { /* 同上 */ }
    private void showAllTables() { /* 同上 */ }
}