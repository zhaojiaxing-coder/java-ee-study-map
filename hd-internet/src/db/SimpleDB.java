package db;

import java.io.*;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 轻量级文件型数据库实现（Java）
 * 功能：通过文件存储元数据（表结构）和表数据，支持CREATE/INSERT/ALTER/DELETE/UPDATE/DROP/SELECT核心操作
 * 对应实验需求：覆盖"创建数据库表、插入元组、添加属性、删除/修改元组、删除表、显示表结构和内容"全需求
 */
public class SimpleDB {
    // 常量：数据存储目录（所有表的.dat文件存于此）
    private static final String DATA_DIR = "data";
    // 常量：元数据文件（存储所有表的结构，即数据字典）
    private static final String METADATA_FILE = "metadata.properties";
    // 元数据容器（内存中）：key=表名，value=列名1,类型1,列名2,类型2,...（例：student=id,INT,name,STRING）
    private Properties metadata;
    // 表数据容器（内存中）：key=表名，value=表的所有行（每行是Map：key=列名，value=字段值）
    private Map<String, List<Map<String, Object>>> storage;

    /**
     * 程序入口：初始化数据库并启动命令行交互
     */
    public static void main(String[] args) {
        SimpleDB db = new SimpleDB();
        db.init();          // 初始化：加载元数据和表数据到内存
        db.commandLoop();   // 启动SQL命令交互循环
    }

    /**
     * 初始化方法：初始化内存容器，加载元数据和表数据
     */
    private void init() {
        // 初始化元数据容器（Properties是Java内置的键值对存储类，适合存配置）
        metadata = new Properties();
        // 初始化表数据容器（HashMap存表名，ArrayList存表的行数据，每行用HashMap存列名-值）
        storage = new HashMap<>();

        loadMetadata();  // 从metadata.properties加载元数据到内存
        loadStorage();   // 从data目录的.dat文件加载表数据到内存
    }

    /**
     * 加载元数据：从metadata.properties文件读取表结构
     * 若文件不存在，元数据容器为空（后续创建表时会生成该文件）
     */
    private void loadMetadata() {
        File metaFile = new File(METADATA_FILE);
        // 仅当文件存在时加载（首次运行无文件，无需处理）
        if (metaFile.exists()) {
            // try-with-resources：自动关闭输入流，避免资源泄漏
            try (InputStream input = new FileInputStream(metaFile)) {
                metadata.load(input);  // 读取文件内容到metadata容器
            } catch (IOException e) {
                // 捕获文件读取异常（如文件损坏），打印错误栈
                e.printStackTrace();
            }
        }
    }

    /**
     * 保存元数据：将内存中的表结构写入metadata.properties文件
     * 用于创建表、修改表结构（ALTER）、删除表后更新数据字典
     */
    private void saveMetadata() {
        try (OutputStream output = new FileOutputStream(METADATA_FILE)) {
            // store方法：将Properties内容写入文件，第二个参数是注释（null表示无注释）
            metadata.store(output, null);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * 加载表数据：从data目录的.dat文件读取数据到内存storage
     * 流程：1.创建data目录（若不存在） 2.遍历所有表 3.读取对应.dat文件 4.解析数据到内存
     */
    private void loadStorage() {
        File dataDir = new File(DATA_DIR);
        // 若data目录不存在，创建目录（首次运行时触发）
        if (!dataDir.exists()) {
            dataDir.mkdir();
        }

        // 遍历元数据中的所有表名（只有元数据存在的表，才会加载数据）
        for (String tableName : metadata.stringPropertyNames()) {
            // 为当前表初始化内存存储（空的ArrayList，后续添加行数据）
            storage.put(tableName, new ArrayList<>());
            // 表数据文件路径：data/表名.dat（例：data/student.dat）
            File tableFile = new File(dataDir, tableName + ".dat");

            // 仅当表数据文件存在时，解析数据
            if (tableFile.exists()) {
                try (Scanner scanner = new Scanner(tableFile)) {
                    // 逐行读取.dat文件（每行对应一条元组）
                    while (scanner.hasNextLine()) {
                        String line = scanner.nextLine();
                        // 按逗号分割字段值（注意：字符串值已处理单引号，不会拆分）
                        String[] values = line.split(",");
                        // 存储当前行数据的Map（key=列名，value=转换后的值）
                        Map<String, Object> row = new HashMap<>();
                        // 获取当前表的列定义（从元数据中读取，格式：列名1,类型1,列名2,类型2...）
                        String[] columns = metadata.getProperty(tableName).split(",");

                        // 遍历列定义：每次取2个元素（列名+类型），匹配对应的字段值
                        for (int i = 0; i < columns.length; i += 2) {
                            String columnName = columns[i];       // 当前列名
                            String columnType = columns[i + 1];  // 当前列类型（INT/STRING）
                            // 转换字段值类型（String转INT或保留String），存入行Map
                            row.put(columnName, convertValue(values[i], columnType));
                        }
                        // 将当前行添加到表的内存数据中
                        storage.get(tableName).add(row);
                    }
                } catch (FileNotFoundException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /**
     * 保存表数据：将内存中的表数据写入data目录的.dat文件
     * 用于插入、更新、删除数据后，持久化到文件
     */
    private void saveStorage() {
        File dataDir = new File(DATA_DIR);
        // 遍历内存中的所有表
        for (String tableName : storage.keySet()) {
            // 表数据文件路径
            File tableFile = new File(dataDir, tableName + ".dat");
            // try-with-resources：自动关闭打印流
            try (PrintWriter writer = new PrintWriter(tableFile)) {
                // 遍历当前表的所有行数据
                for (Map<String, Object> row : storage.get(tableName)) {
                    // 存储当前行的格式化字段值（用于写入文件）
                    List<String> values = new ArrayList<>();
                    // 获取当前表的列定义
                    String[] columns = metadata.getProperty(tableName).split(",");

                    // 遍历列定义，按列名获取值并格式化
                    for (int i = 0; i < columns.length; i += 2) {
                        String columnName = columns[i];
                        Object value = row.get(columnName);  // 内存中的字段值
                        String columnType = columns[i + 1];
                        // 格式化值（INT直接转字符串，STRING加单引号避免逗号冲突）
                        values.add(formatValue(value, columnType));
                    }
                    // 将当前行的所有值用逗号拼接，写入文件（一行一条数据）
                    writer.println(String.join(",", values));
                }
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            }
        }
    }

    /**
     * 工具方法：将字符串值按列类型转换为对应Java类型（INT→Integer，其他→String）
     *
     * @param value 从.dat文件读取的字符串值
     * @param type  列类型（INT/STRING）
     * @return 转换后的Object（Integer或String）
     */
    private Object convertValue(String value, String type) {
        if ("INT".equalsIgnoreCase(type)) {
            // 若类型是INT，将字符串转为Integer（注意：值必须是合法数字，否则抛异常）
            return Integer.parseInt(value);
        } else {
            // 非INT类型（默认String），直接返回字符串（已去除单引号）
            return value;
        }
    }

    /**
     * 工具方法：将Java类型的值格式化为字符串，用于写入.dat文件
     *
     * @param value 内存中的值（Integer或String）
     * @param type  列类型（INT/STRING）
     * @return 格式化后的字符串（INT无引号，STRING加单引号）
     */
    private String formatValue(Object value, String type) {
        if (value instanceof Integer && "INT".equalsIgnoreCase(type)) {
            // INT类型：直接转为字符串（例：20→"20"）
            return value.toString();
        } else {
            // STRING类型：加单引号，且将单引号转义为''（避免拆分字段）（例：张三→"'张三'"）
            return "'" + value.toString().replace("'", "''") + "'";
        }
    }

    /**
     * 命令行交互循环：持续接收用户输入的SQL，解析并执行，直到输入EXIT
     */
    private void commandLoop() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            // 打印命令提示符，等待用户输入
            System.out.print("SimpleDB> ");
            String sql = scanner.nextLine().trim();  // 读取SQL并去除前后空格

            // 若输入EXIT，退出循环（结束程序）
            if (sql.equalsIgnoreCase("EXIT")) {
                break;
            }

            // 捕获所有异常，避免程序崩溃，并提示错误信息
            try {
                // 匹配SQL命令类型，调用对应处理方法
                if (sql.startsWith("CREATE TABLE")) {
                    createTable(sql);    // 处理建表命令
                } else if (sql.startsWith("INSERT INTO")) {
                    insertData(sql);     // 处理插入数据命令
                } else if (sql.startsWith("ALTER TABLE")) {
                    alterTable(sql);     // 处理修改表结构命令（仅支持加列）
                } else if (sql.startsWith("DELETE FROM")) {
                    deleteData(sql);     // 处理删除数据命令
                } else if (sql.startsWith("UPDATE")) {
                    updateData(sql);     // 处理更新数据命令
                } else if (sql.startsWith("DROP TABLE")) {
                    dropTable(sql);      // 处理删表命令
                } else if (sql.startsWith("SELECT * FROM")) {
                    displayTable(sql);   // 处理查询表命令（显示结构和数据）
                } else {
                    // 不支持的命令，提示用户
                    System.out.println("Unsupported command: " + sql);
                }
            } catch (Exception e) {
                // 打印异常信息（如语法错误、表不存在等）
                System.out.println("Error: " + e.getMessage());
            }
        }
        // 退出循环前，保存所有变更（元数据和表数据）
        saveChanges();
        scanner.close();  // 关闭输入流
    }

    /**
     * 保存所有变更：统一调用保存元数据和表数据的方法
     * 用于程序退出或关键操作后，确保数据持久化
     */
    private void saveChanges() {
        saveMetadata();
        saveStorage();
    }

    // ======================== 核心SQL操作实现 ========================

    /**
     * 处理CREATE TABLE命令（对应实验1：创建数据库表）
     * 功能：1.解析表名和列定义 2.检查语法/语义（表是否已存在、列定义是否合法）
     * 3.将表结构存入元数据 4.初始化内存表存储
     *
     * @param sql 用户输入的CREATE TABLE语句（例：CREATE TABLE student (id INT, name STRING);）
     */
    private void createTable(String sql) {
        // 正则表达式：匹配"CREATE TABLE 表名 (列定义1,列定义2...)"
        // 分组说明：group1=表名，group2=列定义（如id INT,name STRING）
        Pattern pattern = Pattern.compile(
                "CREATE TABLE (\\w+) \\((.+?)\\)",
                Pattern.CASE_INSENSITIVE  // 忽略大小写（支持create table等小写写法）
        );
        Matcher matcher = pattern.matcher(sql);

        // 若正则匹配成功（语法正确）
        if (matcher.find()) {
            String tableName = matcher.group(1);       // 提取表名
            String columnsDef = matcher.group(2);      // 提取列定义字符串

            // 语义检查1：表是否已存在（避免重复建表）
            if (metadata.containsKey(tableName)) {
                throw new IllegalArgumentException("Table already exists: " + tableName);
            }

            // 拆分列定义（按逗号分割，得到单个列的定义，如["id INT", " name STRING"]）
            String[] columns = columnsDef.split(",");
            StringBuilder metaBuilder = new StringBuilder();  // 拼接元数据字符串（列名1,类型1,列名2,类型2...）

            // 遍历每个列定义，解析列名和类型
            for (String col : columns) {
                // 去除列定义的前后空格（如" name STRING"→"name STRING"）
                String colTrimmed = col.trim();
                // 按空格分割列名和类型（支持多个空格分隔，如"id   INT"）
                String[] parts = colTrimmed.split("\\s+");

                // 语义检查2：列定义是否合法（必须包含列名和类型，如"id INT"是合法，"id"不合法）
                if (parts.length < 2) {
                    throw new IllegalArgumentException("Invalid column definition: " + col);
                }

                // 拼接列名和类型到元数据字符串（格式：列名,类型,）
                metaBuilder.append(parts[0]).append(",").append(parts[1]).append(",");
            }

            // 将表结构存入元数据（key=表名，value=拼接好的元数据字符串）
            metadata.setProperty(tableName, metaBuilder.toString());
            // 初始化当前表的内存存储（空的ArrayList，后续插入数据）
            storage.put(tableName, new ArrayList<>());
            // 保存元数据到文件（持久化表结构）
            saveMetadata();

            // 提示用户建表成功
            System.out.println("Table created: " + tableName);
        } else {
            // 正则匹配失败（语法错误，如CREATE TABLE student (id INT）
            throw new IllegalArgumentException("Invalid CREATE TABLE syntax");
        }
    }

    /**
     * 处理INSERT INTO命令（对应实验2：插入元组）
     * 功能：1.解析表名、列名、值 2.检查语法/语义（表是否存在、列数是否匹配、类型是否合法）
     * 3.转换值类型 4.插入内存存储 5.保存数据到文件
     *
     * @param sql 用户输入的INSERT语句（例：INSERT INTO student (id,name) VALUES (1,'张三');）
     */
    private void insertData(String sql) {
        // 正则表达式：匹配"INSERT INTO 表名 (列名1,列名2) VALUES (值1,值2)"
        // 分组说明：group1=表名，group2=列名列表，group3=值列表
        Pattern pattern = Pattern.compile(
                "INSERT INTO (\\w+)\\s*\\(([^)]+)\\)\\s*VALUES\\s*\\(([^)]+)\\)",
                Pattern.CASE_INSENSITIVE
        );
        Matcher matcher = pattern.matcher(sql);

        if (matcher.find()) {
            String tableName = matcher.group(1);       // 提取表名
            String[] columns = matcher.group(2).split(",");  // 提取列名列表（如["id","name"]）
            String[] values = matcher.group(3).split(",");   // 提取值列表（如["1","'张三'"]）

            // 语义检查1：表是否存在
            if (!metadata.containsKey(tableName)) {
                throw new IllegalArgumentException("Table not exists: " + tableName);
            }

            // 获取当前表的列定义（元数据字符串→数组，格式：[列名1,类型1,列名2,类型2...]）
            String[] columnDefs = metadata.getProperty(tableName).split(",");
            // 语义检查2：列数是否匹配（插入的列数必须等于表的列数，因为元数据是成对存储，所以除以2）
            if (columns.length != columnDefs.length / 2) {
                throw new IllegalArgumentException("Column count mismatch");
            }

            // 存储当前行数据的Map（key=列名，value=转换后的值）
            Map<String, Object> row = new HashMap<>();
            // 遍历列名和值，匹配并转换类型
            for (int i = 0; i < columns.length; i++) {
                String colName = columns[i].trim();    // 当前列名（去除空格）
                // 从列定义中获取当前列的类型（columnDefs[i*2+1]：i=0→类型1，i=1→类型2）
                String colType = columnDefs[i * 2 + 1].trim();
                // 当前值（去除空格，并删除单引号，如"'张三'"→"张三"）
                String val = values[i].trim().replaceAll("'", "");

                // 类型转换：INT转Integer，其他保留String
                if ("INT".equalsIgnoreCase(colType)) {
                    // 若类型是INT，必须转为Integer（值非法时抛异常，如"abc"→NumberFormatException）
                    row.put(colName, Integer.parseInt(val));
                } else {
                    // 非INT类型（默认String），直接存入
                    row.put(colName, val);
                }
            }

            // 将当前行插入表的内存存储
            storage.get(tableName).add(row);
            // 保存表数据到文件（持久化）
            saveStorage();

            // 提示插入成功
            System.out.println("Data inserted into " + tableName);
        } else {
            // 语法错误（如INSERT INTO student (id) VALUES 1）
            throw new IllegalArgumentException("Invalid INSERT syntax");
        }
    }

    /**
     * 处理ALTER TABLE命令（对应实验3选做：添加属性）
     * 功能：1.解析表名、新列名、新列类型 2.检查表是否存在 3.更新元数据（添加新列）
     * 4.为现有数据添加新列的默认值 5.保存变更
     * 注意：仅支持"添加列"，不支持删除列
     *
     * @param sql 用户输入的ALTER语句（例：ALTER TABLE student ADD gender STRING;）
     */
    private void alterTable(String sql) {
        // 正则表达式：匹配"ALTER TABLE 表名 ADD 列名 类型"
        // 分组说明：group1=表名，group2=新列名，group3=新列类型
        Pattern pattern = Pattern.compile(
                "ALTER TABLE (\\w+) ADD (\\w+) (\\w+)",
                Pattern.CASE_INSENSITIVE
        );
        Matcher matcher = pattern.matcher(sql);

        if (matcher.find()) {
            String tableName = matcher.group(1);   // 提取表名
            String colName = matcher.group(2);     // 提取新列名
            String colType = matcher.group(3);     // 提取新列类型

            // 语义检查：表是否存在
            if (!metadata.containsKey(tableName)) {
                throw new IllegalArgumentException("Table not exists: " + tableName);
            }

            // 获取当前表的元数据字符串，追加新列的"列名,类型"（保持格式一致）
            String oldMeta = metadata.getProperty(tableName);
            metadata.setProperty(tableName, oldMeta + "," + colName + "," + colType);
            // 保存更新后的元数据到文件
            saveMetadata();

            // 为现有所有行添加新列的默认值（避免数据缺失）
            List<Map<String, Object>> tableData = storage.get(tableName);
            for (Map<String, Object> row : tableData) {
                row.put(colName, "DEFAULT_VALUE");  // 默认值："DEFAULT_VALUE"
            }

            // 保存更新后的数据到文件
            saveStorage();
            // 提示添加列成功
            System.out.println("Column added to " + tableName);
        } else {
            // 语法错误（如ALTER TABLE student ADD gender）
            throw new IllegalArgumentException("Invalid ALTER TABLE syntax");
        }
    }

    /**
     * 处理DELETE FROM命令（对应实验4.1：删除元组）
     * 功能：1.解析表名和WHERE条件（可选） 2.检查表是否存在
     * 3.无WHERE：删除所有元组 4.有WHERE：删除满足条件的元组 5.保存变更
     *
     * @param sql 用户输入的DELETE语句（例：DELETE FROM student WHERE age<20;）
     */
    private void deleteData(String sql) {
        // 正则表达式：匹配"DELETE FROM 表名 [WHERE 条件]"（条件可选）
        // 分组说明：group1=表名，group3=条件（group2是" WHERE 条件"，包含空格，所以用group3取纯条件）
        Pattern pattern = Pattern.compile(
                "DELETE FROM (\\w+)( WHERE (.+))?",
                Pattern.CASE_INSENSITIVE
        );
        Matcher matcher = pattern.matcher(sql);

        if (matcher.find()) {
            String tableName = matcher.group(1);   // 提取表名
            String condition = matcher.group(3);   // 提取条件（无条件时为null）

            // 语义检查：表是否存在
            if (!metadata.containsKey(tableName)) {
                throw new IllegalArgumentException("Table not exists: " + tableName);
            }

            // 情况1：无WHERE条件→删除所有元组
            if (condition == null) {
                storage.get(tableName).clear();  // 清空表的内存数据
            }
            // 情况2：有WHERE条件→删除满足条件的元组
            else {
                // 子正则：匹配条件（仅支持单个条件，如id=1、age<20、name='张三'）
                // 分组说明：group1=列名，group2=运算符（=/</>），group3=条件值
                Pattern condPattern = Pattern.compile(
                        "(\\w+)\\s*(=|<|>)\\s*(\\w+)",
                        Pattern.CASE_INSENSITIVE
                );
                Matcher condMatcher = condPattern.matcher(condition);

                // 若条件语法正确
                if (condMatcher.find()) {
                    String colName = condMatcher.group(1);     // 条件列名（如age）
                    String operator = condMatcher.group(2);   // 运算符（如<）
                    String condValue = condMatcher.group(3);  // 条件值（如20）

                    // 存储未被删除的行（新列表，避免边遍历边删除的异常）
                    List<Map<String, Object>> newData = new ArrayList<>();
                    // 遍历表的所有行，判断是否需要保留
                    for (Map<String, Object> row : storage.get(tableName)) {
                        Object rowValue = row.get(colName);  // 当前行的条件列值
                        boolean isMatch = false;  // 是否满足条件（满足则删除，不满足则保留）

                        // 分类型判断条件（INT和String的比较逻辑不同）
                        if (rowValue instanceof Integer) {
                            // 条件列是INT类型：将条件值转为Integer，按运算符比较
                            int rowInt = (Integer) rowValue;
                            int condInt = Integer.parseInt(condValue);

                            switch (operator) {
                                case "=":
                                    isMatch = (rowInt == condInt);
                                    break;
                                case "<":
                                    isMatch = (rowInt < condInt);
                                    break;
                                case ">":
                                    isMatch = (rowInt > condInt);
                                    break;
                            }
                        } else {
                            // 条件列是String类型：去除条件值的单引号，按字符串比较
                            String rowStr = (String) rowValue;
                            String condStr = condValue.replaceAll("'", "");

                            switch (operator) {
                                case "=":
                                    isMatch = rowStr.equals(condStr);
                                    break;
                                case "<":
                                    isMatch = (rowStr.compareTo(condStr) < 0);
                                    break; // 字典序比较
                                case ">":
                                    isMatch = (rowStr.compareTo(condStr) > 0);
                                    break;
                            }
                        }

                        // 不满足条件→保留该行（添加到新列表）
                        if (!isMatch) {
                            newData.add(row);
                        }
                    }
                    // 用新列表替换原表数据（实现删除满足条件的行）
                    storage.put(tableName, newData);
                } else {
                    // 条件语法错误（如WHERE age 20、WHERE id>）
                    throw new IllegalArgumentException("Invalid condition: " + condition);
                }
            }

            // 保存删除后的数据到文件
            saveStorage();
            // 提示删除成功
            System.out.println("Data deleted from " + tableName);
        } else {
            // 语法错误（如DELETE student WHERE age<20）
            throw new IllegalArgumentException("Invalid DELETE syntax");
        }
    }

    /**
     * 处理UPDATE命令（对应实验4.2选做：修改元组）
     * 功能：1.解析表名、修改列、新值、WHERE条件（可选） 2.检查表和列是否存在
     * 3.无WHERE：修改所有元组 4.有WHERE：修改满足条件的元组 5.保存变更
     *
     * @param sql 用户输入的UPDATE语句（例：UPDATE student SET age=19 WHERE id=2;）
     */
    private void updateData(String sql) {
        // 正则表达式：匹配"UPDATE 表名 SET 列名=值 [WHERE 条件]"（条件可选）
        // 分组说明：group1=表名，group2=修改列名，group3=新值，group5=条件
        Pattern pattern = Pattern.compile(
                "UPDATE (\\w+) SET (\\w+)=(\\w+)( WHERE (.+))?",
                Pattern.CASE_INSENSITIVE
        );
        Matcher matcher = pattern.matcher(sql);

        if (matcher.find()) {
            String tableName = matcher.group(1);   // 提取表名
            String colName = matcher.group(2);     // 提取修改列名
            String newValue = matcher.group(3);    // 提取新值
            String condition = matcher.group(5);   // 提取条件（无条件时为null）

            // 语义检查1：表是否存在
            if (!metadata.containsKey(tableName)) {
                throw new IllegalArgumentException("Table not exists: " + tableName);
            }

            // 语义检查2：修改的列是否存在（元数据中是否包含"列名,"，避免匹配类似"id2"的列）
            if (!metadata.getProperty(tableName).contains(colName + ",")) {
                throw new IllegalArgumentException("Column not exists: " + colName);
            }

            // 情况1：无WHERE条件→修改所有元组的指定列
            if (condition == null) {
                for (Map<String, Object> row : storage.get(tableName)) {
                    row.put(colName, newValue);  // 直接设置新值（注意：此处未做类型转换，简化处理）
                }
            }
            // 情况2：有WHERE条件→修改满足条件的元组
            else {
                // 子正则：匹配单个条件（同DELETE的条件解析逻辑）
                Pattern condPattern = Pattern.compile(
                        "(\\w+)\\s*(=|<|>)\\s*(\\w+)",
                        Pattern.CASE_INSENSITIVE
                );
                Matcher condMatcher = condPattern.matcher(condition);

                if (condMatcher.find()) {
                    String condCol = condMatcher.group(1);    // 条件列名
                    String operator = condMatcher.group(2);   // 运算符
                    String condVal = condMatcher.group(3);    // 条件值

                    // 遍历表的所有行，判断是否需要修改
                    for (Map<String, Object> row : storage.get(tableName)) {
                        Object condRowValue = row.get(condCol);  // 当前行的条件列值
                        boolean isMatch = false;  // 是否满足条件（满足则修改）

                        // 分类型判断条件（同DELETE的类型比较逻辑）
                        if (condRowValue instanceof Integer) {
                            int rowInt = (Integer) condRowValue;
                            int condInt = Integer.parseInt(condVal);

                            switch (operator) {
                                case "=":
                                    isMatch = (rowInt == condInt);
                                    break;
                                case "<":
                                    isMatch = (rowInt < condInt);
                                    break;
                                case ">":
                                    isMatch = (rowInt > condInt);
                                    break;
                            }
                        } else {
                            String rowStr = (String) condRowValue;
                            String condStr = condVal.replaceAll("'", "");

                            switch (operator) {
                                case "=":
                                    isMatch = rowStr.equals(condStr);
                                    break;
                                case "<":
                                    isMatch = (rowStr.compareTo(condStr) < 0);
                                    break;
                                case ">":
                                    isMatch = (rowStr.compareTo(condStr) > 0);
                                    break;
                            }
                        }

                        // 满足条件→修改当前行的指定列值
                        if (isMatch) {
                            row.put(colName, newValue);
                        }
                    }
                } else {
                    // 条件语法错误
                    throw new IllegalArgumentException("Invalid condition: " + condition);
                }
            }

            // 保存修改后的数据到文件
            saveStorage();
            // 提示更新成功
            System.out.println("Data updated in " + tableName);
        } else {
            // 语法错误（如UPDATE student SET age=19 id=2）
            throw new IllegalArgumentException("Invalid UPDATE syntax");
        }
    }

    /**
     * 处理DROP TABLE命令（对应实验5：删除表）
     * 功能：1.解析表名 2.检查表是否存在 3.删除元数据中的表 4.删除内存中的表数据
     * 5.删除磁盘上的.dat文件 6.保存变更
     *
     * @param sql 用户输入的DROP语句（例：DROP TABLE student;）
     */
    private void dropTable(String sql) {
        // 正则表达式：匹配"DROP TABLE 表名"
        Pattern pattern = Pattern.compile(
                "DROP TABLE (\\w+)",
                Pattern.CASE_INSENSITIVE
        );
        Matcher matcher = pattern.matcher(sql);

        if (matcher.find()) {
            String tableName = matcher.group(1);   // 提取表名

            // 语义检查：表是否存在
            if (!metadata.containsKey(tableName)) {
                throw new IllegalArgumentException("Table not exists: " + tableName);
            }

            // 1.从元数据中删除表（更新数据字典）
            metadata.remove(tableName);
            // 2.从内存中删除表数据
            storage.remove(tableName);
            // 3.删除磁盘上的表数据文件（data/表名.dat）
            File tableFile = new File(DATA_DIR, tableName + ".dat");
            tableFile.delete();  // 若文件不存在，delete()返回false，不抛异常

            // 提示删表成功
            System.out.println("Table dropped: " + tableName);
        } else {
            // 语法错误（如DROP student）
            throw new IllegalArgumentException("Invalid DROP TABLE syntax");
        }
    }

    /**
     * 处理SELECT * FROM命令（对应实验6：显示表结构和内容）
     * 功能：1.解析表名 2.检查表是否存在 3.显示表结构（列名+类型） 4.显示表数据（所有行）
     *
     * @param sql 用户输入的SELECT语句（例：SELECT * FROM student;）
     */
    private void displayTable(String sql) {
        // 正则表达式：匹配"SELECT * FROM 表名"
        Pattern pattern = Pattern.compile(
                "SELECT \\* FROM (\\w+)",
                Pattern.CASE_INSENSITIVE
        );
        Matcher matcher = pattern.matcher(sql);

        if (matcher.find()) {
            String tableName = matcher.group(1);   // 提取表名

            // 语义检查：表是否存在
            if (!metadata.containsKey(tableName)) {
                throw new IllegalArgumentException("Table not exists: " + tableName);
            }

            // 1.显示表结构（列名+类型）
            System.out.println("=== Structure ===");
            String[] columns = metadata.getProperty(tableName).split(",");
            // 遍历列定义，每次取"列名+类型"（i+=2）
            for (int i = 0; i < columns.length; i += 2) {
                String colName = columns[i];
                String colType = columns[i + 1];
                System.out.println(colName + " (" + colType + ")");
            }

            // 2.显示表数据（所有行）
            System.out.println("\n=== Data ===");
            List<Map<String, Object>> tableData = storage.get(tableName);
            // 若表无数据，直接提示
            if (tableData.isEmpty()) {
                System.out.println("No data in table.");
                return;
            }

            // 遍历所有行，拼接并打印字段值
            for (Map<String, Object> row : tableData) {
                List<String> values = new ArrayList<>();
                // 按列名顺序获取值（保证与表结构顺序一致）
                for (int i = 0; i < columns.length; i += 2) {
                    String colName = columns[i];
                    Object value = row.get(colName);
                    values.add(value.toString());  // 转为字符串便于打印
                }
                // 用逗号+空格拼接值，打印一行数据（例：1, 张三, 20）
                System.out.println(String.join(", ", values));
            }
        } else {
            // 语法错误（如SELECT * student）
            throw new IllegalArgumentException("Invalid SELECT syntax");
        }
    }
}