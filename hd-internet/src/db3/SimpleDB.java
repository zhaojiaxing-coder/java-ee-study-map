package db3;

import java.io.*;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 轻量级文件型数据库：文件持久化数据，内存维护表结构和缓存，支持CREATE/INSERT/ALTER/DELETE/UPDATE/DROP/SELECT/SHOW TABLES
 * 存储方式：元数据(metadata.properties)、表数据(data目录下.dat文件，每行一条记录)
 */
public class SimpleDB {
    private static final String DATA_DIR = "data"; // 表数据存储目录
    private static final String METADATA_FILE = "metadata.properties"; // 元数据文件（表结构）
    private Properties metadata; // 内存缓存表结构：key=表名，value=列名+类型（如"id,INT,name,STRING"）
    private Map<String, List<Map<String, Object>>> storage; // 内存缓存表数据：key=表名，value=行列表（每行Map<列名,值>）


    public static void main(String[] args) {
        SimpleDB db = new SimpleDB();
        db.init();
        db.commandLoop();
    }

    /**
     * 初始化：创建内存容器，加载元数据和表数据到内存
     */
    private void init() {
        metadata = new Properties();
        storage = new HashMap<>();
        loadMetadata();
        loadStorage();
    }

    /**
     * 加载元数据：从磁盘文件读取表结构到内存（首次运行文件不存在则容器为空）
     */
    private void loadMetadata() {
        File metaFile = new File(METADATA_FILE);
        if (metaFile.exists()) {
            try (InputStream input = new FileInputStream(metaFile)) {
                metadata.load(input);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    /**
     * 保存元数据：将内存表结构写入磁盘（结构变更后调用）
     */
    private void saveMetadata() {
        try (OutputStream output = new FileOutputStream(METADATA_FILE)) {
            metadata.store(output, null);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * 加载表数据：根据元数据读取data目录下.dat文件到内存
     */
    private void loadStorage() {
        File dataDir = new File(DATA_DIR);
        if (!dataDir.exists()) {
            dataDir.mkdir();
        }

        for (String tableName : metadata.stringPropertyNames()) {
            storage.put(tableName, new ArrayList<>());
            File tableFile = new File(dataDir, tableName + ".dat");

            if (tableFile.exists()) {
                try (Scanner scanner = new Scanner(tableFile)) {
                    while (scanner.hasNextLine()) {
                        String line = scanner.nextLine();
                        if (line.trim().isEmpty()) continue;

                        String[] values = line.split(",");
                        Map<String, Object> row = new HashMap<>();
                        String[] columns = metadata.getProperty(tableName).split(",");
                        int expectedColCount = columns.length / 2;

                        if (values.length != expectedColCount) {
                            throw new RuntimeException(
                                    "表[" + tableName + "]数据格式错误：预期" + expectedColCount + "字段，实际" + values.length + "字段（行：" + line + "）"
                            );
                        }

                        for (int i = 0; i < columns.length; i += 2) {
                            String columnName = columns[i];
                            String columnType = columns[i + 1];
                            String rawValue = values[i / 2].trim().replaceAll("^'|'$", "");
                            row.put(columnName, convertValue(rawValue, columnType));
                        }
                        storage.get(tableName).add(row);
                    }
                } catch (FileNotFoundException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /**
     * 保存表数据：将内存表数据写入.dat文件（数据变更后调用）
     */
    private void saveStorage() {
        File dataDir = new File(DATA_DIR);
        for (String tableName : storage.keySet()) {
            File tableFile = new File(dataDir, tableName + ".dat");
            try (PrintWriter writer = new PrintWriter(tableFile)) {
                for (Map<String, Object> row : storage.get(tableName)) {
                    List<String> values = new ArrayList<>();
                    String[] columns = metadata.getProperty(tableName).split(",");

                    for (int i = 0; i < columns.length; i += 2) {
                        String columnName = columns[i];
                        Object value = row.get(columnName);
                        String columnType = columns[i + 1];
                        values.add(formatValue(value, columnType));
                    }
                    writer.println(String.join(",", values));
                }
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            }
        }
    }

    /**
     * 工具：将字符串值转换为指定类型（INT→Integer，其他→String）
     */
    private Object convertValue(String value, String type) {
        if ("INT".equalsIgnoreCase(type)) {
            try {
                return Integer.parseInt(value);
            } catch (NumberFormatException e) {
                throw new RuntimeException("INT类型值非法：" + value);
            }
        } else {
            return value;
        }
    }

    /**
     * 工具：格式化内存值为文件存储格式（INT无引号，STRING带单引号）
     */
    private String formatValue(Object value, String type) {
        if (value instanceof Integer && "INT".equalsIgnoreCase(type)) {
            return value.toString();
        } else {
            return "'" + value.toString().replace("'", "''") + "'";
        }
    }

    /**
     * 命令行交互循环：接收并执行SQL命令
     */
    private void commandLoop() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.print("SimpleDB> ");
            String sql = scanner.nextLine().trim();

            if (sql.equalsIgnoreCase("EXIT")) {
                break;
            }

            try {
                if (sql.startsWith("CREATE TABLE")) {
                    createTable(sql);
                } else if (sql.startsWith("INSERT INTO")) {
                    insertData(sql);
                } else if (sql.startsWith("ALTER TABLE")) {
                    alterTable(sql);
                } else if (sql.startsWith("DELETE FROM")) {
                    deleteData(sql);
                } else if (sql.startsWith("UPDATE")) {
                    updateData(sql);
                } else if (sql.startsWith("DROP TABLE")) {
                    dropTable(sql);
                } else if (sql.startsWith("SELECT * FROM")) {
                    displayTable(sql);
                } else if (sql.trim().replaceAll(";", "").equalsIgnoreCase("SHOW TABLES")) {
                    showAllTables();
                } else {
                    System.out.println("不支持的命令:  " + sql);
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        saveChanges();
        scanner.close();
    }

    /**
     * 保存所有变更：持久化元数据和表数据
     */
    private void saveChanges() {
        saveMetadata();
        saveStorage();
    }

    // ======================== 核心SQL操作实现 ========================

    /**
     * 处理CREATE TABLE：创建表并持久化结构
     */
    // 1. 定义正则表达式，匹配"CREATE TABLE 表名 (列1 类型1, 列2 类型2...)"
    // 分组1：表名（\w+匹配字母/数字/下划线）；分组2：括号内的列定义（.+?非贪婪匹配）
    private void createTable(String sql) {
        Pattern pattern = Pattern.compile(
                "CREATE TABLE (\\w+) \\((.+?)\\)",
                Pattern.CASE_INSENSITIVE
        );
        Matcher matcher = pattern.matcher(sql);

        if (matcher.find()) {
            String tableName = matcher.group(1);
            String columnsDef = matcher.group(2);

            if (metadata.containsKey(tableName)) {
                throw new IllegalArgumentException("表已存在: " + tableName);
            }

            String[] columns = columnsDef.split(",");
            StringBuilder metaBuilder = new StringBuilder();

            for (int i = 0; i < columns.length; i++) {
                String col = columns[i].trim();
                String[] parts = col.split("\\s+");

                if (parts.length < 2) {
                    throw new IllegalArgumentException("非法列定义: " + col);
                }

                metaBuilder.append(parts[0]).append(",").append(parts[1]);
                if (i != columns.length - 1) {
                    metaBuilder.append(",");
                }
            }

            metadata.setProperty(tableName, metaBuilder.toString());
            storage.put(tableName, new ArrayList<>());
            saveMetadata();
            System.out.println("表创建成功: " + tableName);
        } else {
            throw new IllegalArgumentException("CREATE TABLE语法错误");
        }
    }

    /**
     * 处理INSERT INTO：插入记录并持久化
     */
    // 分组1：表名；分组2：列名列表；分组3：值列表
    private void insertData(String sql) {
        Pattern pattern = Pattern.compile(
                "INSERT INTO (\\w+)\\s*\\(([^)]+)\\)\\s*VALUES\\s*\\(([^)]+)\\)",
                Pattern.CASE_INSENSITIVE
        );
        Matcher matcher = pattern.matcher(sql);

        if (matcher.find()) {
            String tableName = matcher.group(1);
            String[] columns = matcher.group(2).split(",");
            String[] values = matcher.group(3).split(",");

            if (!metadata.containsKey(tableName)) {
                throw new IllegalArgumentException("表不存在: " + tableName);
            }

            String[] columnDefs = metadata.getProperty(tableName).split(",");
            int expectedColCount = columnDefs.length / 2;
            if (columns.length != expectedColCount) {
                throw new IllegalArgumentException("列数不匹配：预期" + expectedColCount + "，实际" + columns.length);
            }

            Map<String, Object> row = new HashMap<>();
            for (int i = 0; i < columns.length; i++) {
                String colName = columns[i].trim();
                String colType = columnDefs[i * 2 + 1].trim();
                String val = values[i].trim().replaceAll("^'|'$", "");
                row.put(colName, convertValue(val, colType));
            }

            storage.get(tableName).add(row);
            saveStorage();
            System.out.println("数据插入成功: " + tableName);
        } else {
            throw new IllegalArgumentException("INSERT语法错误");
        }
    }

    /**
     * 处理ALTER TABLE：为表添加新列（仅支持添加）
     */
    private void alterTable(String sql) {
        Pattern pattern = Pattern.compile(
                "ALTER TABLE (\\w+) ADD (\\w+) (\\w+)",
                Pattern.CASE_INSENSITIVE
        );
        Matcher matcher = pattern.matcher(sql);

        if (matcher.find()) {
            String tableName = matcher.group(1);
            String colName = matcher.group(2);
            String colType = matcher.group(3);

            if (!metadata.containsKey(tableName)) {
                throw new IllegalArgumentException("表不存在: " + tableName);
            }

            String oldMeta = metadata.getProperty(tableName);
            String newMeta = oldMeta + "," + colName + "," + colType;
            metadata.setProperty(tableName, newMeta);
            saveMetadata();

            List<Map<String, Object>> tableData = storage.get(tableName);
            for (Map<String, Object> row : tableData) {
                row.put(colName, "INT".equalsIgnoreCase(colType) ? 0 : "DEFAULT");
            }

            saveStorage();
            System.out.println("列添加成功: " + tableName);
        } else {
            throw new IllegalArgumentException("ALTER TABLE语法错误");
        }
    }

    /**
     * 处理DELETE FROM：删除符合条件的记录（支持WHERE或删除所有）
     */
    // 分组1：表名；分组3：WHERE条件（可选，可能为null）
    private void deleteData(String sql) {
        Pattern pattern = Pattern.compile(
                "DELETE FROM (\\w+)( WHERE (.+))?",
                Pattern.CASE_INSENSITIVE
        );
        Matcher matcher = pattern.matcher(sql);

        if (matcher.find()) {
            String tableName = matcher.group(1);
            String condition = matcher.group(3);

            if (!metadata.containsKey(tableName)) {
                throw new IllegalArgumentException("表不存在: " + tableName);
            }

            List<Map<String, Object>> tableData = storage.get(tableName);
            if (condition == null) {
                tableData.clear();
            } else {
                Pattern condPattern = Pattern.compile(
                        "(\\w+)\\s*(=|<|>)\\s*(\\w+)",
                        Pattern.CASE_INSENSITIVE
                );
                Matcher condMatcher = condPattern.matcher(condition);

                if (!condMatcher.find()) {
                    throw new IllegalArgumentException("非法条件: " + condition);
                }

                String colName = condMatcher.group(1);
                String operator = condMatcher.group(2);
                String condVal = condMatcher.group(3).replaceAll("^'|'$", "");

                List<Map<String, Object>> newData = new ArrayList<>();
                for (Map<String, Object> row : tableData) {
                    Object rowVal = row.get(colName);
                    boolean match = false;

                    if (rowVal instanceof Integer) {
                        int rowInt = (Integer) rowVal;
                        int condInt = Integer.parseInt(condVal);
                        switch (operator) {
                            case "=":
                                match = (rowInt == condInt);
                                break;
                            case "<":
                                match = (rowInt < condInt);
                                break;
                            case ">":
                                match = (rowInt > condInt);
                                break;
                        }
                    } else {
                        String rowStr = (String) rowVal;
                        match = switch (operator) {
                            case "=" -> rowStr.equals(condVal);
                            case "<" -> rowStr.compareTo(condVal) < 0;
                            case ">" -> rowStr.compareTo(condVal) > 0;
                            default -> false;
                        };
                    }

                    if (!match) {
                        newData.add(row);
                    }
                }
                storage.put(tableName, newData);
            }

            saveStorage();
            System.out.println("数据删除成功: " + tableName);
        } else {
            throw new IllegalArgumentException("DELETE语法错误");
        }
    }

    /**
     * 处理UPDATE：更新符合条件的记录（支持WHERE或更新所有）
     */
    private void updateData(String sql) {
        Pattern pattern = Pattern.compile(
                "UPDATE\\s+(\\w+)\\s+SET\\s+(\\w+)\\s*=\\s*(\\d+|'[^']*')(?:\\s+WHERE\\s+(.+))?;?",
                Pattern.CASE_INSENSITIVE
        );
        Matcher matcher = pattern.matcher(sql);

        if (matcher.find()) {
            String tableName = matcher.group(1).trim();
            String colName = matcher.group(2).trim();
            String rawNewValue = matcher.group(3);
            if (rawNewValue == null || rawNewValue.trim().isEmpty()) {
                throw new IllegalArgumentException("更新失败：新值不能为空");
            }
            String newValue = rawNewValue.trim().replaceAll("^'|'$", "");
            String condition = matcher.group(4);
            if (condition != null) {
                condition = condition.trim().replaceAll(";$", "");
                if (condition.isEmpty()) {
                    throw new IllegalArgumentException("更新失败：WHERE子句缺少条件");
                }
            }

            if (!metadata.containsKey(tableName)) {
                throw new IllegalArgumentException("更新失败：表不存在 - " + tableName);
            }

            String[] columnDefs = metadata.getProperty(tableName).split(",");
            boolean colExists = false;
            String colType = "";
            for (int i = 0; i < columnDefs.length; i += 2) {
                if (columnDefs[i].equals(colName)) {
                    colExists = true;
                    colType = columnDefs[i + 1].trim();
                    break;
                }
            }
            if (!colExists) {
                throw new IllegalArgumentException("更新失败：列不存在 - " + colName);
            }

            Object convertedValue;
            try {
                convertedValue = convertValue(newValue, colType);
            } catch (RuntimeException e) {
                throw new IllegalArgumentException("更新失败：新值类型不匹配 - " + e.getMessage());
            }

            List<Map<String, Object>> tableData = storage.get(tableName);
            if (condition == null) {
                for (Map<String, Object> row : tableData) {
                    row.put(colName, convertedValue);
                }
            } else {
                Pattern condPattern = Pattern.compile(
                        "(\\w+)\\s*(=|<|>)\\s*('.*?'|\\d+|\\w+)",
                        Pattern.CASE_INSENSITIVE
                );
                Matcher condMatcher = condPattern.matcher(condition);

                if (!condMatcher.find()) {
                    throw new IllegalArgumentException("更新失败：条件格式错误 - " + condition);
                }

                String condCol = condMatcher.group(1).trim();
                String operator = condMatcher.group(2).trim();
                String condVal = condMatcher.group(3).trim().replaceAll("^'|'$", "");

                for (Map<String, Object> row : tableData) {
                    Object rowVal = row.get(condCol);
                    if (rowVal == null) continue;

                    boolean match = false;
                    if (rowVal instanceof Integer) {
                        try {
                            int rowInt = (Integer) rowVal;
                            int condInt = Integer.parseInt(condVal);
                            switch (operator) {
                                case "=":
                                    match = (rowInt == condInt);
                                    break;
                                case "<":
                                    match = (rowInt < condInt);
                                    break;
                                case ">":
                                    match = (rowInt > condInt);
                                    break;
                            }
                        } catch (NumberFormatException e) {
                            match = false;
                        }
                    } else {
                        String rowStr = rowVal.toString();
                        switch (operator) {
                            case "=":
                                match = rowStr.equals(condVal);
                                break;
                            case "<":
                                match = rowStr.compareTo(condVal) < 0;
                                break;
                            case ">":
                                match = rowStr.compareTo(condVal) > 0;
                                break;
                        }
                    }

                    if (match) {
                        row.put(colName, convertedValue);
                    }
                }
            }

            saveStorage();
            System.out.println("数据更新成功: " + tableName);
        } else {
            throw new IllegalArgumentException(
                    "UPDATE语法错误（正确示例：\n1. UPDATE student SET age=18;\n2. UPDATE student SET name='张三' WHERE id=1;）"
            );
        }
    }

    /**
     * 处理DROP TABLE：删除表（结构+数据+文件）
     */
    private void dropTable(String sql) {
        Pattern pattern = Pattern.compile(
                "DROP TABLE (\\w+)",
                Pattern.CASE_INSENSITIVE
        );
        Matcher matcher = pattern.matcher(sql);

        if (matcher.find()) {
            String tableName = matcher.group(1);

            if (!metadata.containsKey(tableName)) {
                throw new IllegalArgumentException("表不存在: " + tableName);
            }

            metadata.remove(tableName);
            storage.remove(tableName);
            new File(DATA_DIR, tableName + ".dat").delete();
            System.out.println("表删除成功: " + tableName);
        } else {
            throw new IllegalArgumentException("DROP TABLE语法错误");
        }
    }

    /**
     * 处理SELECT * FROM：显示表结构和所有数据
     */
    private void displayTable(String sql) {
        Pattern pattern = Pattern.compile(
                "SELECT \\* FROM (\\w+)",
                Pattern.CASE_INSENSITIVE
        );
        Matcher matcher = pattern.matcher(sql);

        if (matcher.find()) {
            String tableName = matcher.group(1);

            if (!metadata.containsKey(tableName)) {
                throw new IllegalArgumentException("表不存在: " + tableName);
            }

            System.out.println("=== 表结构 ===");
            String[] columns = metadata.getProperty(tableName).split(",");
            for (int i = 0; i < columns.length; i += 2) {
                System.out.println(columns[i] + " (" + columns[i + 1] + ")");
            }

            System.out.println("\n=== 表数据 ===");
            List<Map<String, Object>> tableData = storage.get(tableName);
            if (tableData.isEmpty()) {
                System.out.println("表中无数据");
                return;
            }

            for (Map<String, Object> row : tableData) {
                List<String> values = new ArrayList<>();
                for (int i = 0; i < columns.length; i += 2) {
                    values.add(row.get(columns[i]).toString());
                }
                System.out.println(String.join(", ", values));
            }
        } else {
            throw new IllegalArgumentException("SELECT语法错误");
        }
    }

    /**
     * 处理SHOW TABLES：显示所有表名
     */
    private void showAllTables() {
        System.out.println("=== 所有表 ===");
        Set<String> tableNames = metadata.stringPropertyNames();
        if (tableNames.isEmpty()) {
            System.out.println("数据库中无表");
            return;
        }
        for (String table : tableNames) {
            System.out.println(table);
        }
    }
}