import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Random;

public class Main {
    // 默认数据源和报告输出位置。
    private static final String DATA_FILE = "data/data1/clean_iris.csv";
    private static final String OUT_DIR = "target/visualization";
    // Iris 数据集是 4 个特征、3 个类别。
    private static final int FEATURE_COUNT = 4;
    private static final int CLASS_COUNT = 3;
    // 使用 5 折交叉验证，并在给定范围内搜索最优 K。
    private static final int K_FOLD = 5;
    private static final int MIN_K = 1;
    private static final int MAX_K = 15;
    private static final long SEED = 42L;
    private static final String[] CLASS_NAMES = {"Iris-setosa", "Iris-versicolor", "Iris-virginica"};

    public static void main(String[] args) {
        String filePath = args.length > 0 ? args[0] : DATA_FILE;
        System.out.println("===========================================");
        System.out.println("    Iris KNN 调参与验证结果可视化实验");
        System.out.println("===========================================");
        System.out.println("数据文件: " + filePath);
        System.out.println("交叉验证: " + K_FOLD + " 折");
        System.out.println("K 搜索范围: " + MIN_K + " - " + MAX_K);
        System.out.println();
        try {
            // 1. 加载数据 -> loadData()
            List<double[]> data = loadData(filePath);
            if (data.isEmpty()) {
                System.err.println("错误: 没有读取到有效数据。");
                return;
            }
            // 2. 打印数据集信息 -> printDataInfo()
            printDataInfo(data);
            double[][] features = new double[data.size()][FEATURE_COUNT];
            int[] labels = new int[data.size()];
            // 3. 拆分特征和标签 -> splitFeaturesAndLabels()
            splitFeaturesAndLabels(data, features, labels);
            // 4. 打乱数据顺序 -> shuffledIndex()
            int[] shuffled = shuffledIndex(features.length);
            // 5. 遍历 K=1~15，找最优 -> tune()
            TuneResult tuning = tune(features, labels, shuffled);
            // 6. 打印结果
            printTuningSummary(tuning);
            printBestResult(tuning.best());
            // 7. 生成 HTML 报告 -> writeReport()
            Path report = writeReport(tuning, filePath);
            System.out.println("可视化报告已生成: " + report.toAbsolutePath());
        } catch (IOException e) {
            System.err.println("文件读取失败: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("程序运行失败: " + e.getMessage());
            e.printStackTrace(System.err);
        }
    }

    private static List<double[]> loadData(String filePath) throws IOException {
        List<double[]> data = new ArrayList<>();
        try (BufferedReader reader = Files.newBufferedReader(Path.of(filePath), StandardCharsets.UTF_8)) {
            String line;
            int lineNo = 0;
            while ((line = reader.readLine()) != null) {
                lineNo++;
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }
                String[] parts = line.split(",");
                if (parts.length != FEATURE_COUNT + 1) {
                    System.err.println("警告: 第 " + lineNo + " 行格式错误，已跳过。");
                    continue;
                }
                try {
                    // Each row is stored as [feature1, feature2, feature3, feature4, label].
                    double[] row = new double[FEATURE_COUNT + 1];
                    for (int i = 0; i < FEATURE_COUNT; i++) {
                        row[i] = Double.parseDouble(parts[i].trim());
                    }
                    row[FEATURE_COUNT] = Integer.parseInt(parts[FEATURE_COUNT].trim());
                    data.add(row);
                } catch (NumberFormatException e) {
                    System.err.println("警告: 第 " + lineNo + " 行无法解析，已跳过。");
                }
            }
        }
        return data;
    }

    private static void printDataInfo(List<double[]> data) {
        int[] cnt = new int[CLASS_COUNT];
        for (double[] row : data) {
            int label = (int) row[FEATURE_COUNT];
            if (label >= 0 && label < CLASS_COUNT) {
                cnt[label]++;
            }
        }
        System.out.println("数据集信息");
        System.out.println("样本数: " + data.size());
        System.out.println("类别分布:");
        for (int i = 0; i < CLASS_COUNT; i++) {
            System.out.println("  " + CLASS_NAMES[i] + ": " + cnt[i]);
        }
        System.out.println();
    }

    private static void splitFeaturesAndLabels(List<double[]> data, double[][] features, int[] labels) {
        // Convert row-based data into the common X / y layout used in ML code.
        for (int i = 0; i < data.size(); i++) {
            double[] row = data.get(i);
            System.arraycopy(row, 0, features[i], 0, FEATURE_COUNT);
            labels[i] = (int) row[FEATURE_COUNT];
        }
    }

    private static int[] shuffledIndex(int n) {
        // Shuffle only the indices so the original samples stay untouched.
        Integer[] box = new Integer[n];
        for (int i = 0; i < n; i++) {
            box[i] = i;
        }
        Collections.shuffle(Arrays.asList(box), new Random(SEED));
        int[] idx = new int[n];
        for (int i = 0; i < n; i++) {
            idx[i] = box[i];
        }
        return idx;
    }

    private static TuneResult tune(double[][] features, int[] labels, int[] shuffled) {
        // Hyper-parameter tuning: run cross validation repeatedly while K changes.
        if (features.length != labels.length) {
            throw new IllegalArgumentException("特征和标签数量不一致。");
        }
        if (features.length < K_FOLD) {
            throw new IllegalArgumentException("样本数量不足，无法进行交叉验证。");
        }
        int maxK = maxK(features.length);
        List<CvResult> all = new ArrayList<>();
        System.out.println("开始搜索最优 K 值");
        System.out.println("-------------------------------------------");
        for (int k = MIN_K; k <= maxK; k++) {
            CvResult r = eval(features, labels, shuffled, k);
            all.add(r);
            System.out.printf("K=%2d -> 准确率 %.4f (%.2f%%), 宏平均F1 %.4f%n",
                    r.k(), r.acc(), r.acc() * 100.0, r.macroF1());
        }
        System.out.println();
        return new TuneResult(all, selectBest(all));
    }

    private static int maxK(int sampleCount) {
        int maxTest = (sampleCount + K_FOLD - 1) / K_FOLD;
        int minTrain = sampleCount - maxTest;
        // K must not exceed the smallest training set size among all folds.
        return Math.max(MIN_K, Math.min(MAX_K, minTrain));
    }

    private static CvResult eval(double[][] features, int[] labels, int[] shuffled, int k) {
        // Evaluate one fixed K over all folds, then aggregate metrics as the final score of this K.
        double[] foldAcc = new double[K_FOLD];
        int[][] totalConf = new int[CLASS_COUNT][CLASS_COUNT];
        for (int fold = 0; fold < K_FOLD; fold++) {
            Split split = buildFold(features, labels, shuffled, fold);
            int[] pred = predictBatch(split.testX(), split.trainX(), split.trainY(), k);
            int[][] conf = buildConfusionMatrix(pred, split.testY());
            foldAcc[fold] = accuracy(conf, split.testY().length);
            addMatrix(totalConf, conf);
        }
        double[] p = precision(totalConf);
        double[] r = recall(totalConf);
        double[] f1 = f1(p, r);
        return new CvResult(k, accuracy(totalConf, features.length), foldAcc, totalConf,
                p, r, f1, avg(p), avg(r), avg(f1));
    }

    private static Split buildFold(double[][] features, int[] labels, int[] shuffled, int fold) {
        int base = features.length / K_FOLD;
        int rem = features.length % K_FOLD;
        int start = fold * base + Math.min(fold, rem);
        int testSize = base + (fold < rem ? 1 : 0);
        int end = start + testSize;
        int trainSize = features.length - testSize;
        double[][] trainX = new double[trainSize][FEATURE_COUNT];
        int[] trainY = new int[trainSize];
        double[][] testX = new double[testSize][FEATURE_COUNT];
        int[] testY = new int[testSize];
        int ti = 0, vi = 0;
        for (int i = 0; i < shuffled.length; i++) {
            int idx = shuffled[i];
            if (i >= start && i < end) {
                testX[vi] = Arrays.copyOf(features[idx], FEATURE_COUNT);
                testY[vi++] = labels[idx];
            } else {
                trainX[ti] = Arrays.copyOf(features[idx], FEATURE_COUNT);
                trainY[ti++] = labels[idx];
            }
        }
        return new Split(trainX, trainY, testX, testY);
    }

    private static int[] predictBatch(double[][] testX, double[][] trainX, int[] trainY, int k) {
        int[] res = new int[testX.length];
        for (int i = 0; i < testX.length; i++) {
            res[i] = predictOne(testX[i], trainX, trainY, k);
        }
        return res;
    }

    private static int predictOne(double[] sample, double[][] trainX, int[] trainY, int k) {
        double[][] dl = new double[trainX.length][2];
        for (int i = 0; i < trainX.length; i++) {
            dl[i][0] = distance(sample, trainX[i]);
            dl[i][1] = trainY[i];
        }
        Arrays.sort(dl, Comparator.comparingDouble(a -> a[0]));
        int[] votes = new int[CLASS_COUNT];
        double[] distSum = new double[CLASS_COUNT];
        int limit = Math.min(k, trainX.length);
        for (int i = 0; i < limit; i++) {
            int label = (int) dl[i][1];
            votes[label]++;
            distSum[label] += dl[i][0];
        }
        int best = -1, maxVote = -1;
        double bestDist = Double.POSITIVE_INFINITY;
        for (int label = 0; label < CLASS_COUNT; label++) {
            if (votes[label] == 0) {
                continue;
            }
            if (votes[label] > maxVote
                    || (votes[label] == maxVote && distSum[label] < bestDist)
                    || (votes[label] == maxVote && distSum[label] == bestDist && label < best)) {
                best = label;
                maxVote = votes[label];
                bestDist = distSum[label];
            }
        }
        return best;
    }

    private static double distance(double[] a, double[] b) {
        double s = 0.0;
        for (int i = 0; i < a.length; i++) {
            double d = a[i] - b[i];
            s += d * d;
        }
        return Math.sqrt(s);
    }

    private static int[][] buildConfusionMatrix(int[] pred, int[] actual) {
        int[][] conf = new int[CLASS_COUNT][CLASS_COUNT];
        for (int i = 0; i < actual.length; i++) {
            conf[actual[i]][pred[i]]++;
        }
        return conf;
    }

    private static void addMatrix(int[][] target, int[][] src) {
        for (int i = 0; i < CLASS_COUNT; i++) {
            for (int j = 0; j < CLASS_COUNT; j++) {
                target[i][j] += src[i][j];
            }
        }
    }

    private static double accuracy(int[][] conf, int total) {
        int ok = 0;
        for (int i = 0; i < CLASS_COUNT; i++) {
            ok += conf[i][i];
        }
        return total == 0 ? 0.0 : (double) ok / total;
    }

    private static double[] precision(int[][] conf) {
        double[] res = new double[CLASS_COUNT];
        for (int c = 0; c < CLASS_COUNT; c++) {
            int tp = conf[c][c], fp = 0;
            for (int r = 0; r < CLASS_COUNT; r++) {
                if (r != c) {
                    fp += conf[r][c];
                }
            }
            res[c] = tp + fp == 0 ? 0.0 : (double) tp / (tp + fp);
        }
        return res;
    }

    private static double[] recall(int[][] conf) {
        double[] res = new double[CLASS_COUNT];
        for (int c = 0; c < CLASS_COUNT; c++) {
            int tp = conf[c][c], fn = 0;
            for (int j = 0; j < CLASS_COUNT; j++) {
                if (j != c) {
                    fn += conf[c][j];
                }
            }
            res[c] = tp + fn == 0 ? 0.0 : (double) tp / (tp + fn);
        }
        return res;
    }

    private static double[] f1(double[] p, double[] r) {
        double[] res = new double[CLASS_COUNT];
        for (int i = 0; i < CLASS_COUNT; i++) {
            double den = p[i] + r[i];
            res[i] = den == 0.0 ? 0.0 : 2.0 * p[i] * r[i] / den;
        }
        return res;
    }

    private static double avg(double[] arr) {
        double s = 0.0;
        for (double v : arr) {
            s += v;
        }
        return arr.length == 0 ? 0.0 : s / arr.length;
    }

    private static CvResult selectBest(List<CvResult> all) {
        CvResult best = null;
        for (CvResult r : all) {
            if (best == null || better(r, best)) {
                best = r;
            }
        }
        return best;
    }

    private static boolean better(CvResult a, CvResult b) {
        double eps = 1e-9;
        if (a.acc() > b.acc() + eps) {
            return true;
        }
        if (Math.abs(a.acc() - b.acc()) <= eps && a.macroF1() > b.macroF1() + eps) {
            return true;
        }
        return Math.abs(a.acc() - b.acc()) <= eps
                && Math.abs(a.macroF1() - b.macroF1()) <= eps
                && a.k() < b.k();
    }

    private static void printTuningSummary(TuneResult tuning) {
        System.out.println("===========================================");
        System.out.println("               调参结果概览");
        System.out.println("===========================================");
        List<CvResult> rank = new ArrayList<>(tuning.all());
        rank.sort(Comparator.comparingDouble(CvResult::acc).reversed()
                .thenComparing(Comparator.comparingDouble(CvResult::macroF1).reversed())
                .thenComparingInt(CvResult::k));
        for (int i = 0; i < Math.min(5, rank.size()); i++) {
            CvResult r = rank.get(i);
            System.out.printf("%d. K=%d -> 准确率 %.4f, 宏平均F1 %.4f%n",
                    i + 1, r.k(), r.acc(), r.macroF1());
        }
        System.out.println();
    }

    private static void printBestResult(CvResult r) {
        System.out.println("===========================================");
        System.out.println("             最优参数验证结果");
        System.out.println("===========================================");
        System.out.println("最优 K: " + r.k());
        System.out.printf("交叉验证准确率: %.4f (%.2f%%)%n", r.acc(), r.acc() * 100.0);
        System.out.printf("宏平均 Precision: %.4f%n", r.macroP());
        System.out.printf("宏平均 Recall: %.4f%n", r.macroR());
        System.out.printf("宏平均 F1: %.4f%n", r.macroF1());
        System.out.println();
        for (int i = 0; i < CLASS_COUNT; i++) {
            System.out.printf("%s -> Precision %.4f, Recall %.4f, F1 %.4f%n",
                    CLASS_NAMES[i], r.p()[i], r.r()[i], r.f1()[i]);
        }
        System.out.println();
        for (int i = 0; i < r.foldAcc().length; i++) {
            System.out.printf("第 %d 折准确率: %.4f (%.2f%%)%n",
                    i + 1, r.foldAcc()[i], r.foldAcc()[i] * 100.0);
        }
        System.out.println();
        System.out.printf("%16s%10s%10s%10s%n", "", "Pred0", "Pred1", "Pred2");
        for (int i = 0; i < CLASS_COUNT; i++) {
            System.out.printf("%16s", "True" + i);
            for (int j = 0; j < CLASS_COUNT; j++) {
                System.out.printf("%10d", r.conf()[i][j]);
            }
            System.out.println();
        }
        System.out.println();
    }

    private static Path writeReport(TuneResult tuning, String filePath) throws IOException {
        Files.createDirectories(Path.of(OUT_DIR));
        Path report = Path.of(OUT_DIR, "knn_visual_report.html");
        CvResult best = tuning.best();
        List<CvResult> rank = new ArrayList<>(tuning.all());
        rank.sort(Comparator.comparingDouble(CvResult::acc).reversed()
                .thenComparing(Comparator.comparingDouble(CvResult::macroF1).reversed())
                .thenComparingInt(CvResult::k));
        String time = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        StringBuilder sb = new StringBuilder();
        sb.append("<!doctype html><html lang='zh-CN'><head><meta charset='UTF-8'>")
                .append("<meta name='viewport' content='width=device-width,initial-scale=1'>")
                .append("<title>KNN可视化报告</title><style>")
                .append("body{font-family:Arial,sans-serif;background:#f3f7fb;color:#1f2937;margin:0;padding:28px;}")
                .append(".wrap{max-width:1180px;margin:0 auto}.hero,.sec,.card{background:#fff;border-radius:20px;")
                .append("box-shadow:0 12px 30px rgba(15,23,42,.08)}.hero{padding:28px 32px;")
                .append("background:linear-gradient(135deg,#dbeafe,#eff6ff);margin-bottom:20px}")
                .append(".hero h1{margin:0 0 10px;font-size:34px}.hero p{margin:5px 0;color:#334155}")
                .append(".cards{display:grid;grid-template-columns:repeat(auto-fit,minmax(180px,1fr));gap:14px;margin:20px 0}")
                .append(".card{padding:18px}.card .k{font-size:12px;color:#64748b;text-transform:uppercase;letter-spacing:.08em}")
                .append(".card .v{font-size:28px;font-weight:700;margin-top:8px}.sec{padding:22px;margin-bottom:18px}")
                .append(".sec h2{margin:0 0 10px;font-size:24px}.sec p{margin:0 0 14px;color:#475569;line-height:1.7}")
                .append("table{width:100%;border-collapse:collapse}th,td{padding:10px;border-bottom:1px solid #e5e7eb;text-align:left}")
                .append("th{background:#f8fafc}svg{width:100%;height:auto;display:block;border:1px solid #e5e7eb;border-radius:16px;background:#fff}")
                .append("</style></head><body><div class='wrap'>");
        sb.append("<div class='hero'><h1>KNN 调参与验证可视化报告</h1>")
                .append("<p>数据文件: ").append(esc(filePath)).append("</p>")
                .append("<p>生成时间: ").append(esc(time)).append("</p>")
                .append("<p>交叉验证: ").append(K_FOLD).append(" 折，K 搜索范围: ")
                .append(MIN_K).append(" - ").append(tuning.all().get(tuning.all().size() - 1).k()).append("</p></div>");
        sb.append("<div class='cards'>")
                .append("<div class='card'><div class='k'>最优K</div><div class='v'>").append(best.k()).append("</div></div>")
                .append("<div class='card'><div class='k'>准确率</div><div class='v'>")
                .append(String.format(Locale.US, "%.2f%%", best.acc() * 100)).append("</div></div>")
                .append("<div class='card'><div class='k'>Macro Precision</div><div class='v'>")
                .append(String.format(Locale.US, "%.4f", best.macroP())).append("</div></div>")
                .append("<div class='card'><div class='k'>Macro Recall</div><div class='v'>")
                .append(String.format(Locale.US, "%.4f", best.macroR())).append("</div></div>")
                .append("<div class='card'><div class='k'>Macro F1</div><div class='v'>")
                .append(String.format(Locale.US, "%.4f", best.macroF1())).append("</div></div>")
                .append("</div>");
        sb.append("<div class='sec'><h2>调参过程</h2><p>折线图同时展示不同 K 下的准确率和宏平均 F1，便于观察性能峰值和参数稳定性。</p>")
                .append(tuneSvg(tuning.all(), best)).append("</div>");
        sb.append("<div class='sec'><h2>验证稳定性</h2><p>柱状图展示最优 K 在 5 折验证中的准确率，虚线表示平均准确率。</p>")
                .append(foldSvg(best)).append("</div>");
        sb.append("<div class='sec'><h2>累计混淆矩阵</h2><p>热力图直接显示真实类别和预测类别的匹配情况，颜色越深代表样本数越多。</p>")
                .append(matrixSvg(best)).append("</div>");
        sb.append("<div class='sec'><h2>各类别指标</h2><table><thead><tr><th>类别</th><th>Precision</th><th>Recall</th><th>F1</th></tr></thead><tbody>");
        for (int i = 0; i < CLASS_COUNT; i++) {
            sb.append("<tr><td>").append(CLASS_NAMES[i]).append("</td><td>")
                    .append(String.format(Locale.US, "%.4f", best.p()[i])).append("</td><td>")
                    .append(String.format(Locale.US, "%.4f", best.r()[i])).append("</td><td>")
                    .append(String.format(Locale.US, "%.4f", best.f1()[i])).append("</td></tr>");
        }
        sb.append("</tbody></table></div>");
        sb.append("<div class='sec'><h2>Top 5 K 排名</h2><table><thead><tr><th>排名</th><th>K</th><th>准确率</th><th>宏平均F1</th></tr></thead><tbody>");
        for (int i = 0; i < Math.min(5, rank.size()); i++) {
            CvResult r = rank.get(i);
            sb.append("<tr><td>").append(i + 1).append("</td><td>").append(r.k()).append("</td><td>")
                    .append(String.format(Locale.US, "%.4f", r.acc())).append("</td><td>")
                    .append(String.format(Locale.US, "%.4f", r.macroF1())).append("</td></tr>");
        }
        sb.append("</tbody></table></div></div></body></html>");
        Files.writeString(report, sb.toString(), StandardCharsets.UTF_8);
        return report;
    }

    private static String esc(String s) {
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;");
    }

    private static String tuneSvg(List<CvResult> all, CvResult best) {
        int W = 920, H = 420, L = 76, T = 58, R = 24, B = 64, CW = W - L - R, CH = H - T - B;
        int bi = all.indexOf(best);
        StringBuilder sb = new StringBuilder();
        sb.append("<svg viewBox='0 0 ").append(W).append(" ").append(H).append("'>")
                .append("<rect width='100%' height='100%' fill='#fff'/>")
                .append("<text x='460' y='30' text-anchor='middle' font-size='22' font-weight='700' fill='#111827'>KNN调参曲线</text>")
                .append("<rect x='").append(L).append("' y='").append(T).append("' width='").append(CW).append("' height='").append(CH)
                .append("' fill='#fff' stroke='#d1d5db' rx='14'/>");
        for (int i = 0; i <= 5; i++) {
            double v = i / 5.0, yy = y(v, T, CH);
            sb.append("<line x1='").append(L).append("' y1='").append(String.format(Locale.US, "%.2f", yy))
                    .append("' x2='").append(L + CW).append("' y2='").append(String.format(Locale.US, "%.2f", yy))
                    .append("' stroke='#e5e7eb' stroke-dasharray='4 4'/>")
                    .append("<text x='").append(L - 12).append("' y='").append(String.format(Locale.US, "%.2f", yy + 4))
                    .append("' text-anchor='end' font-size='12' fill='#6b7280'>")
                    .append(String.format(Locale.US, "%.1f", v)).append("</text>");
        }
        for (int i = 0; i < all.size(); i++) {
            double x = L + (all.size() == 1 ? CW / 2.0 : i * CW / (double) (all.size() - 1));
            sb.append("<text x='").append(String.format(Locale.US, "%.2f", x)).append("' y='").append(H - 28)
                    .append("' text-anchor='middle' font-size='12' fill='#4b5563'>").append(all.get(i).k()).append("</text>");
        }
        double hx = L + (all.size() == 1 ? CW / 2.0 : bi * CW / (double) (all.size() - 1));
        sb.append("<line x1='").append(String.format(Locale.US, "%.2f", hx)).append("' y1='").append(T)
                .append("' x2='").append(String.format(Locale.US, "%.2f", hx)).append("' y2='").append(T + CH)
                .append("' stroke='#10b981' stroke-width='2' stroke-dasharray='6 6'/>");
        sb.append("<polyline fill='none' stroke='#2563eb' stroke-width='3' points='").append(points(all, L, T, CW, CH, true)).append("'/>");
        sb.append("<polyline fill='none' stroke='#ea580c' stroke-width='3' points='").append(points(all, L, T, CW, CH, false)).append("'/>");
        for (int i = 0; i < all.size(); i++) {
            double x = L + (all.size() == 1 ? CW / 2.0 : i * CW / (double) (all.size() - 1));
            double ay = y(all.get(i).acc(), T, CH), fy = y(all.get(i).macroF1(), T, CH);
            sb.append("<circle cx='").append(String.format(Locale.US, "%.2f", x)).append("' cy='").append(String.format(Locale.US, "%.2f", ay))
                    .append("' r='4' fill='#2563eb'/><circle cx='").append(String.format(Locale.US, "%.2f", x))
                    .append("' cy='").append(String.format(Locale.US, "%.2f", fy)).append("' r='4' fill='#ea580c'/>");
        }
        sb.append("<text x='").append(String.format(Locale.US, "%.2f", hx + 8)).append("' y='").append(T + 18)
                .append("' font-size='13' font-weight='700' fill='#047857'>Best K=").append(best.k()).append("</text>")
                .append("<rect x='680' y='56' width='16' height='16' rx='4' fill='#2563eb'/><text x='704' y='69' font-size='13' fill='#374151'>Accuracy</text>")
                .append("<rect x='680' y='82' width='16' height='16' rx='4' fill='#ea580c'/><text x='704' y='95' font-size='13' fill='#374151'>Macro F1</text>")
                .append("<rect x='680' y='108' width='16' height='16' rx='4' fill='#10b981'/><text x='704' y='121' font-size='13' fill='#374151'>Best K</text>")
                .append("<text x='460' y='").append(H - 8).append("' text-anchor='middle' font-size='14' font-weight='700'>K值</text>")
                .append("<text x='28' y='210' text-anchor='middle' font-size='14' font-weight='700' transform='rotate(-90 28 210)'>指标值</text>")
                .append("</svg>");
        return sb.toString();
    }

    private static String foldSvg(CvResult best) {
        int W = 880, H = 400, L = 76, T = 58, R = 24, B = 64, CW = W - L - R, CH = H - T - B;
        StringBuilder sb = new StringBuilder();
        sb.append("<svg viewBox='0 0 ").append(W).append(" ").append(H).append("'>")
                .append("<rect width='100%' height='100%' fill='#fff'/>")
                .append("<text x='440' y='30' text-anchor='middle' font-size='22' font-weight='700' fill='#111827'>最优K=")
                .append(best.k()).append(" 的各折准确率</text>")
                .append("<rect x='").append(L).append("' y='").append(T).append("' width='").append(CW).append("' height='").append(CH)
                .append("' fill='#fff' stroke='#d1d5db' rx='14'/>");
        for (int i = 0; i <= 5; i++) {
            double v = i / 5.0, yy = y(v, T, CH);
            sb.append("<line x1='").append(L).append("' y1='").append(String.format(Locale.US, "%.2f", yy))
                    .append("' x2='").append(L + CW).append("' y2='").append(String.format(Locale.US, "%.2f", yy))
                    .append("' stroke='#e5e7eb' stroke-dasharray='4 4'/>");
        }
        double bw = CW / (double) best.foldAcc().length * 0.55;
        for (int i = 0; i < best.foldAcc().length; i++) {
            double xc = L + (i + 0.5) * CW / best.foldAcc().length;
            double bh = best.foldAcc()[i] * CH, x = xc - bw / 2.0, yy = T + CH - bh;
            sb.append("<rect x='").append(String.format(Locale.US, "%.2f", x)).append("' y='").append(String.format(Locale.US, "%.2f", yy))
                    .append("' width='").append(String.format(Locale.US, "%.2f", bw)).append("' height='").append(String.format(Locale.US, "%.2f", bh))
                    .append("' fill='#3b82f6' rx='6'/>")
                    .append("<text x='").append(String.format(Locale.US, "%.2f", xc)).append("' y='").append(String.format(Locale.US, "%.2f", yy - 8))
                    .append("' text-anchor='middle' font-size='12'>").append(String.format(Locale.US, "%.2f%%", best.foldAcc()[i] * 100)).append("</text>")
                    .append("<text x='").append(String.format(Locale.US, "%.2f", xc)).append("' y='").append(H - 28)
                    .append("' text-anchor='middle' font-size='12' fill='#4b5563'>Fold ").append(i + 1).append("</text>");
        }
        double avgY = y(best.acc(), T, CH);
        sb.append("<line x1='").append(L).append("' y1='").append(String.format(Locale.US, "%.2f", avgY))
                .append("' x2='").append(L + CW).append("' y2='").append(String.format(Locale.US, "%.2f", avgY))
                .append("' stroke='#ef4444' stroke-width='2' stroke-dasharray='8 6'/>")
                .append("<text x='").append(L + CW - 4).append("' y='").append(String.format(Locale.US, "%.2f", avgY - 8))
                .append("' text-anchor='end' font-size='12' font-weight='700' fill='#b91c1c'>平均 ")
                .append(String.format(Locale.US, "%.2f%%", best.acc() * 100)).append("</text>")
                .append("<text x='440' y='").append(H - 8).append("' text-anchor='middle' font-size='14' font-weight='700'>Fold</text>")
                .append("<text x='28' y='200' text-anchor='middle' font-size='14' font-weight='700' transform='rotate(-90 28 200)'>Accuracy</text>")
                .append("</svg>");
        return sb.toString();
    }

    private static String matrixSvg(CvResult best) {
        int W = 760, H = 470, size = 100, L = 210, T = 110, max = 0;
        for (int[] row : best.conf()) {
            for (int v : row) {
                max = Math.max(max, v);
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("<svg viewBox='0 0 ").append(W).append(" ").append(H).append("'>")
                .append("<rect width='100%' height='100%' fill='#fff'/>")
                .append("<text x='380' y='30' text-anchor='middle' font-size='22' font-weight='700' fill='#111827'>最优K=")
                .append(best.k()).append(" 的累计混淆矩阵</text>")
                .append("<text x='380' y='56' text-anchor='middle' font-size='13' fill='#4b5563'>对角线越深，说明正确分类越多</text>");
        for (int i = 0; i < CLASS_COUNT; i++) {
            double cx = L + i * size + size / 2.0, cy = T + i * size + size / 2.0 + 4;
            sb.append("<text x='").append(String.format(Locale.US, "%.2f", cx)).append("' y='").append(T - 18)
                    .append("' text-anchor='middle' font-size='13' font-weight='700'>").append(CLASS_NAMES[i]).append("</text>")
                    .append("<text x='").append(L - 12).append("' y='").append(String.format(Locale.US, "%.2f", cy))
                    .append("' text-anchor='end' font-size='13' font-weight='700'>").append(CLASS_NAMES[i]).append("</text>");
        }
        sb.append("<text x='380' y='445' text-anchor='middle' font-size='14' font-weight='700'>预测类别</text>")
                .append("<text x='44' y='255' text-anchor='middle' font-size='14' font-weight='700' transform='rotate(-90 44 255)'>真实类别</text>");
        for (int i = 0; i < CLASS_COUNT; i++) {
            for (int j = 0; j < CLASS_COUNT; j++) {
                int v = best.conf()[i][j];
                double rate = max == 0 ? 0.0 : (double) v / max;
                String fill = color(rate);
                String tc = rate >= 0.55 ? "#ffffff" : "#111827";
                double x = L + j * size, yy = T + i * size;
                sb.append("<rect x='").append(String.format(Locale.US, "%.2f", x)).append("' y='").append(String.format(Locale.US, "%.2f", yy))
                        .append("' width='").append(size).append("' height='").append(size)
                        .append("' fill='").append(fill).append("' stroke='#d1d5db'/>")
                        .append("<text x='").append(String.format(Locale.US, "%.2f", x + size / 2.0)).append("' y='")
                        .append(String.format(Locale.US, "%.2f", yy + size / 2.0 + 6)).append("' text-anchor='middle' font-size='22' font-weight='700' fill='")
                        .append(tc).append("'>").append(v).append("</text>");
            }
        }
        sb.append("</svg>");
        return sb.toString();
    }

    private static String points(List<CvResult> all, int left, int top, int w, int h, boolean useAcc) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < all.size(); i++) {
            if (i > 0) {
                sb.append(" ");
            }
            double x = left + (all.size() == 1 ? w / 2.0 : i * w / (double) (all.size() - 1));
            double v = useAcc ? all.get(i).acc() : all.get(i).macroF1();
            sb.append(String.format(Locale.US, "%.2f,%.2f", x, y(v, top, h)));
        }
        return sb.toString();
    }

    private static double y(double v, int top, int h) {
        return top + (1.0 - v) * h;
    }

    private static String color(double rate) {
        int r1 = 232, g1 = 242, b1 = 255, r2 = 30, g2 = 64, b2 = 175;
        int r = (int) Math.round(r1 + (r2 - r1) * rate);
        int g = (int) Math.round(g1 + (g2 - g1) * rate);
        int b = (int) Math.round(b1 + (b2 - b1) * rate);
        return String.format(Locale.US, "#%02x%02x%02x", r, g, b);
    }

    private record Split(double[][] trainX, int[] trainY, double[][] testX, int[] testY) {}
    private record CvResult(int k, double acc, double[] foldAcc, int[][] conf,
                            double[] p, double[] r, double[] f1,
                            double macroP, double macroR, double macroF1) {}
    private record TuneResult(List<CvResult> all, CvResult best) {}
}
