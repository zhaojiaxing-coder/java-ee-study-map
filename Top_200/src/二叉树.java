import java.util.*;

/**
 * 刷题定位：遍历、构造、路径、BST 与树形 DP 的面试主线。
 * 本章刷题顺序：树高与遍历 -> 层序 -> 基础性质 -> 构造与序列化 -> 路径/树形 DP -> BST -> 综合难题。
 */
public class 二叉树 {

    // 基础遍历与层序

    /**
     * 104. 二叉树的最大深度
     * 力扣链接：<a href="https://leetcode.cn/problems/maximum-depth-of-binary-tree/">104. 二叉树的最大深度</a>
     * 考察频率：88
     * 核心思路：这题是最基础的树高问题。递归写法直接取左右子树最大深度再加一，面试里顺手补一个 BFS 按层计数的思路会更完整。
     * 面试关注点：递归写法和迭代写法是否都能说明白、空节点基准放在哪里、访问当前节点的时机是否和题意一致。
     * Tips：高度题返回值就是子树高度，别把“节点数”和“层数”混了。
     */
    public int maxDepth(TreeNode root) {
        return 0;
    }

    /**
     * 94. 二叉树的中序遍历
     * 力扣链接：<a href="https://leetcode.cn/problems/binary-tree-inorder-traversal/">94. 二叉树的中序遍历</a>
     * 考察频率：140
     * 核心思路：遍历题面试里一般要能同时说出递归写法和迭代写法。关键不是背模板，而是先明确访问根节点的时机，再决定栈里要暂存哪些节点。
     * 面试关注点：递归写法和迭代写法是否都能说明白、空节点基准放在哪里、访问当前节点的时机是否和题意一致。
     * Tips：中序就是左根右，BST 题常靠它拿到有序序列。
     */
    public List<Integer> inorderTraversal(TreeNode root) {
        return null;
    }

    /**
     * 144. 二叉树的前序遍历
     * 力扣链接：<a href="https://leetcode.cn/problems/binary-tree-preorder-traversal/">144. 二叉树的前序遍历</a>
     * 考察频率：84
     * 核心思路：遍历题面试里一般要能同时说出递归写法和迭代写法。关键不是背模板，而是先明确访问根节点的时机，再决定栈里要暂存哪些节点。
     * 面试关注点：递归写法和迭代写法是否都能说明白、空节点基准放在哪里、访问当前节点的时机是否和题意一致。
     * Tips：前序先处理根，构造树和序列化题里很常用。
     */
    public List<Integer> preorderTraversal(TreeNode root) {
        return null;
    }

    /**
     * 145. 二叉树的后序遍历
     * 力扣链接：<a href="https://leetcode.cn/problems/binary-tree-postorder-traversal/">145. 二叉树的后序遍历</a>
     * 考察频率：41
     * 核心思路：遍历题面试里一般要能同时说出递归写法和迭代写法。关键不是背模板，而是先明确访问根节点的时机，再决定栈里要暂存哪些节点。
     * 面试关注点：递归写法和迭代写法是否都能说明白、空节点基准放在哪里、访问当前节点的时机是否和题意一致。
     * Tips：后序最适合先拿完左右子树信息，再回头处理当前节点。
     */
    public List<Integer> postorderTraversal(TreeNode root) {
        return null;
    }

    /**
     * 102. 二叉树的层序遍历
     * 力扣链接：<a href="https://leetcode.cn/problems/binary-tree-level-order-traversal/">102. 二叉树的层序遍历</a>
     * 考察频率：309
     * 核心思路：层序遍历最稳的切法就是 BFS。队列里按层推进，每轮先固定当前层节点数，再把这一层的值收集出来，结构和答案天然对应。
     * 面试关注点：队列按层处理时当前层大小怎么固定、锯齿顺序是插入时处理还是事后反转。
     * Tips：层序写 BFS 时先固定当前层 `size`，别边遍历边让层边界漂掉。
     */
    public List<List<Integer>> levelOrder(TreeNode root) {
        return null;
    }

    /**
     * 103. 二叉树的锯齿形层次遍历
     * 力扣链接：<a href="https://leetcode.cn/problems/binary-tree-zigzag-level-order-traversal/">103. 二叉树的锯齿形层次遍历</a>
     * 考察频率：259
     * 核心思路：锯齿层序遍历仍然是标准 BFS，只是每一层的写入方向会交替变化。面试里可以用双端队列或层列表加反转来表达这种方向切换。
     * 面试关注点：队列按层处理时当前层大小怎么固定、锯齿顺序是插入时处理还是事后反转。
     * Tips：锯齿题别改 BFS 骨架，只改每层结果的写入方向。
     */
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        return null;
    }

    // 基础性质与变换

    /**
     * 101. 对称二叉树
     * 力扣链接：<a href="https://leetcode.cn/problems/symmetric-tree/">101. 对称二叉树</a>
     * 考察频率：95
     * 核心思路：对称二叉树不是比较同一棵子树内部，而是比较两棵镜像子树。递归时一边看左孩子，另一边就必须看右孩子，顺序不能写反。
     * 面试关注点：镜像关系比较的节点顺序、左右孩子交换时机、递归和迭代两种写法能否都解释。
     * Tips：比较的是两棵镜像子树：左对右、右对左。
     */
    public boolean isSymmetric(TreeNode root) {
        return false;
    }

    /**
     * 226. 翻转二叉树
     * 力扣链接：<a href="https://leetcode.cn/problems/invert-binary-tree/">226. 翻转二叉树</a>
     * 考察频率：67
     * 核心思路：这题本质就是对每个节点交换左右孩子。面试里最自然的表达是前序递归或层序遍历，每访问到一个节点就完成一次交换。
     * 面试关注点：镜像关系比较的节点顺序、左右孩子交换时机、递归和迭代两种写法能否都解释。
     * Tips：每到一个节点就交换左右孩子，动作很简单，递归顺序反而不关键。
     */
    public TreeNode invertTree(TreeNode root) {
        return null;
    }

    /**
     * 100288. 二叉树的镜像
     * 力扣链接：<a href="https://leetcode.cn/problems/er-cha-shu-de-jing-xiang-lcof/">100288. 二叉树的镜像</a>
     * 考察频率：25
     * 核心思路：这题本质就是对每个节点交换左右孩子。面试里最自然的表达是前序递归或层序遍历，每访问到一个节点就完成一次交换。
     * 面试关注点：镜像关系比较的节点顺序、左右孩子交换时机、递归和迭代两种写法能否都解释。
     * Tips：镜像题和翻转题本质同构，写熟一个就等于会另一个。
     */
    public TreeNode mirrorTree(TreeNode root) {
        return null;
    }

    // 构造与序列化

    public static class 从前序与中序遍历序列构造二叉树 {
        /**
         * 105. 从前序与中序遍历序列构造二叉树
         * 力扣链接：<a href="https://leetcode.cn/problems/construct-binary-tree-from-preorder-and-inorder-traversal/">105. 从前序与中序遍历序列构造二叉树</a>
         * 考察频率：107
         * 核心思路：前序遍历的第一个数一定是当前子树的根，中序遍历负责把左右子树边界切出来。面试里最关键的是说清楚如何根据中序位置切分左右区间。
         * 面试关注点：区间边界怎么切、根节点定位后左右子树长度如何确定、结构信息是否会在编码中丢失。
         * Tips：前序首元素就是根，关键是中序位置用来切左右区间。
         */
        public TreeNode buildTree(int[] preorder, int[] inorder) {
            return null;
        }
    }

    public static class 从中序与后序遍历序列构造二叉树 {
        /**
         * 106. 从中序与后序遍历序列构造二叉树
         * 力扣链接：<a href="https://leetcode.cn/problems/construct-binary-tree-from-inorder-and-postorder-traversal/">106. 从中序与后序遍历序列构造二叉树</a>
         * 考察频率：33
         * 核心思路：后序遍历的最后一个数就是根节点，这和 105 的思路完全对称。找到根在中序中的位置后，左右子树长度就固定了，剩下只是按区间递归构造。
         * 面试关注点：区间边界怎么切、根节点定位后左右子树长度如何确定、结构信息是否会在编码中丢失。
         * Tips：后序末元素就是根，套路和 105 对称着记。
         */
        public TreeNode buildTree(int[] inorder, int[] postorder) {
            return null;
        }
    }

    /**
     * 297. 二叉树的序列化与反序列化
     * 力扣链接：<a href="https://leetcode.cn/problems/serialize-and-deserialize-binary-tree/">297. 二叉树的序列化与反序列化</a>
     * 考察频率：57
     * 核心思路：序列化与反序列化的重点是设计一种能无损还原树结构的编码。无论用前序还是层序，只要把空节点也记录进去，反序列化时结构信息才不会丢失。
     * 面试关注点：区间边界怎么切、根节点定位后左右子树长度如何确定、结构信息是否会在编码中丢失。
     * Tips：想无损还原结构，空节点占位绝对不能省。
     */
    public static class 二叉树的序列化与反序列化 {
        public String serialize(TreeNode root) {
            return null;
        }

        public TreeNode deserialize(String data) {
            return null;
        }
    }

    // 路径与树形信息

    /**
     * 112. 路径总和
     * 力扣链接：<a href="https://leetcode.cn/problems/path-sum/">112. 路径总和</a>
     * 考察频率：70
     * 核心思路：路径总和 I 只需要判断是否存在合法根到叶路径。递归时不断减去当前节点值，走到叶子时检查剩余目标是否刚好为零即可。
     * 面试关注点：路径值是向下累加还是向上传回、叶子节点的判定条件、路径数组是否需要回溯撤销。
     * Tips：一路减 target，走到叶子时看剩余值是否恰好为 0。
     */
    public boolean hasPathSum(TreeNode root, int targetSum) {
        return false;
    }

    /**
     * 129. 求根到叶子节点数字之和
     * 力扣链接：<a href="https://leetcode.cn/problems/sum-root-to-leaf-numbers/">129. 求根到叶子节点数字之和</a>
     * 考察频率：97
     * 核心思路：这题适合前序遍历一路携带当前路径形成的数值。每往下一层就把已有值乘 10 再加上当前节点值，到叶子时直接累加。
     * 面试关注点：路径数值是参数向下传还是返回值向上汇总、叶子节点判定条件、乘 10 加当前值的位置。
     * Tips：当前路径值一路乘 10 再加当前节点，叶子时直接结算。
     */
    public int sumNumbers(TreeNode root) {
        return 0;
    }

    /**
     * 113. 路径总和 II
     * 力扣链接：<a href="https://leetcode.cn/problems/path-sum-ii/">113. 路径总和 II</a>
     * 考察频率：76
     * 核心思路：路径总和 II 既要判可达，又要把整条路径收集出来，因此递归时必须维护路径数组并在回溯时撤销选择。只有走到叶子且和匹配时才能加入答案。
     * 面试关注点：路径值是向下累加还是向上传回、叶子节点的判定条件、路径数组是否需要回溯撤销。
     * Tips：要收集整条路径就一定记得 `path.add` 和 `path.remove` 成对出现。
     */
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        return null;
    }

    /**
     * 110. 平衡二叉树
     * 力扣链接：<a href="https://leetcode.cn/problems/balanced-binary-tree/">110. 平衡二叉树</a>
     * 考察频率：85
     * 核心思路：平衡二叉树更适合后序遍历，因为当前节点是否平衡依赖左右子树高度。面试里常见优化是让不平衡状态尽早返回，避免重复算高度。
     * 面试关注点：递归返回值和全局答案各自代表什么、后序遍历为什么最合适、负贡献是否需要裁掉。
     * Tips：平衡判断放后序最顺，算高度时顺手就把不平衡剪掉。
     */
    public boolean isBalanced(TreeNode root) {
        return false;
    }

    /**
     * 543. 二叉树的直径
     * 力扣链接：<a href="https://leetcode.cn/problems/diameter-of-binary-tree/">543. 二叉树的直径</a>
     * 考察频率：81
     * 核心思路：直径题和最大路径很像，都是后序汇总左右子树信息。区别在于这里更新答案时用左右高度之和，而返回给父节点的仍然只能是一边高度加一。
     * 面试关注点：递归返回值和全局答案各自代表什么、后序遍历为什么最合适、负贡献是否需要裁掉。
     * Tips：更新答案看左右高度之和，返回父节点时只能带一条最长单臂。
     */
    public int diameterOfBinaryTree(TreeNode root) {
        return 0;
    }

    /**
     * 199. 二叉树的右视图
     * 力扣链接：<a href="https://leetcode.cn/problems/binary-tree-right-side-view/">199. 二叉树的右视图</a>
     * 考察频率：157
     * 核心思路：右视图的本质是每一层最后被看到的那个节点。无论用 BFS 取每层最后一个，还是 DFS 优先走右子树，核心都是按层保留最右侧信息。
     * 面试关注点：层序遍历时每层该记录什么、宽度题的编号如何防止误算、见空节点后的处理规则。
     * Tips：每层最后一个，或者 DFS 永远先看右边。
     */
    public List<Integer> rightSideView(TreeNode root) {
        return null;
    }

    /**
     * 662. 二叉树最大宽度
     * 力扣链接：<a href="https://leetcode.cn/problems/maximum-width-of-binary-tree/">662. 二叉树最大宽度</a>
     * 考察频率：80
     * 核心思路：最大宽度别只数节点个数，而要给每个节点一个完全二叉树里的虚拟编号。这样同层最左和最右编号之差加一，才是真正的宽度。
     * 面试关注点：层序遍历时每层该记录什么、宽度题的编号如何防止误算、见空节点后的处理规则。
     * Tips：宽度题看的是完全二叉树编号差，不是这一层节点个数。
     */
    public int widthOfBinaryTree(TreeNode root) {
        return 0;
    }

    /**
     * 998. 二叉树的完全性检验
     * 力扣链接：<a href="https://leetcode.cn/problems/check-completeness-of-a-binary-tree/">998. 二叉树的完全性检验</a>
     * 考察频率：47
     * 核心思路：完全二叉树检验常用 BFS。只要层序遍历过程中已经见过空节点，后面再出现非空节点，就说明结构断层，不可能是完全二叉树。
     * 面试关注点：层序遍历时每层该记录什么、宽度题的编号如何防止误算、见空节点后的处理规则。
     * Tips：层序里一旦见过空，后面就再也不能见到非空。
     */
    public boolean isCompleteTree(TreeNode root) {
        return false;
    }

    // 二叉搜索树专题

    /**
     * 98. 验证二叉搜索树
     * 力扣链接：<a href="https://leetcode.cn/problems/validate-binary-search-tree/">98. 验证二叉搜索树</a>
     * 考察频率：83
     * 核心思路：验证 BST 的常见错误是只比较父子节点，而不是整棵子树的取值范围。更稳的写法是中序遍历看是否严格递增，或递归传上下界。
     * 面试关注点：BST 的有序性到底被用在了哪里、中序遍历和上下界写法如何取舍、删除或转换时结构是否保持正确。
     * Tips：BST 校验要看整棵子树范围，不能只比父子。
     */
    public boolean isValidBST(TreeNode root) {
        return false;
    }

    /**
     * 230. 二叉搜索树中第K小的元素
     * 力扣链接：<a href="https://leetcode.cn/problems/kth-smallest-element-in-a-bst/">230. 二叉搜索树中第K小的元素</a>
     * 考察频率：33
     * 核心思路：BST 的有序性决定了中序遍历天然是升序，反向中序则天然是降序。面试里只要把遍历顺序和计数停下来的时机讲清楚，题就很直接。
     * 面试关注点：BST 的有序性到底被用在了哪里、中序遍历和上下界写法如何取舍、删除或转换时结构是否保持正确。
     * Tips：中序天然升序，第 k 个停下即可。
     */
    public int kthSmallest(TreeNode root, int k) {
        return 0;
    }

    /**
     * 100333. 二叉搜索树的第k大节点
     * 力扣链接：<a href="https://leetcode.cn/problems/er-cha-sou-suo-shu-de-di-kda-jie-dian-lcof/">100333. 二叉搜索树的第k大节点</a>
     * 考察频率：39
     * 核心思路：BST 的有序性决定了中序遍历天然是升序，反向中序则天然是降序。面试里只要把遍历顺序和计数停下来的时机讲清楚，题就很直接。
     * 面试关注点：BST 的有序性到底被用在了哪里、中序遍历和上下界写法如何取舍、删除或转换时结构是否保持正确。
     * Tips：反向中序天然降序，第 cnt 次访问就是答案。
     */
    public int findTargetNode(TreeNode root, int cnt) {
        return 0;
    }

    /**
     * 450. 删除二叉搜索树中的节点
     * 力扣链接：<a href="https://leetcode.cn/problems/delete-node-in-a-bst/">450. 删除二叉搜索树中的节点</a>
     * 考察频率：38
     * 核心思路：BST 删除的核心是分类讨论：删叶子、删单孩子节点都很直接，真正关键的是删双孩子节点时如何找到替代者并保持 BST 性质。
     * 面试关注点：双孩子节点替换时选前驱还是后继、删除后 BST 性质如何保持、递归返回新子树根的语义。
     * Tips：BST 删除最难的是双孩子节点，先记住“前驱/后继顶上来”。
     */
    public TreeNode deleteNode(TreeNode root, int key) {
        return null;
    }

    /**
     * 100305. 二叉搜索树与双向链表
     * 力扣链接：<a href="https://leetcode.cn/problems/er-cha-sou-suo-shu-yu-shuang-xiang-lian-biao-lcof/">100305. 二叉搜索树与双向链表</a>
     * 考察频率：47
     * 核心思路：BST 转双向链表的本质是把中序遍历序列原地串起来。面试里要明确维护前驱节点和头节点，遍历到当前节点时完成双向连接。
     * 面试关注点：BST 的有序性到底被用在了哪里、中序遍历和上下界写法如何取舍、删除或转换时结构是否保持正确。
     * Tips：中序遍历顺序，正好就是双向链表从小到大的顺序。
     */
    public Node treeToDoublyList(Node root) {
        return null;
    }

    // 综合高频题

    /**
     * 236. 二叉树的最近公共祖先
     * 力扣链接：<a href="https://leetcode.cn/problems/lowest-common-ancestor-of-a-binary-tree/">236. 二叉树的最近公共祖先</a>
     * 考察频率：259
     * 核心思路：最近公共祖先这题适合用信息从子树向上汇总的递归思路。若左右子树各自找到一个目标，当前节点就是答案；否则把非空结果继续往上返回。
     * 面试关注点：递归函数到底返回节点、布尔值还是尾节点、子树关系判定和结果回传的语义是否统一。
     * Tips：左右子树一边一个目标时，当前节点就是分叉点。
     */
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        return null;
    }

    /**
     * 572. 另一个树的子树
     * 力扣链接：<a href="https://leetcode.cn/problems/subtree-of-another-tree/">572. 另一个树的子树</a>
     * 考察频率：41
     * 核心思路：这类匹配题通常拆成两层递归：先在大树里枚举可能的起点，再从当前起点出发判断两棵树是否匹配。空树和空节点的判定规则要提前说清。
     * 面试关注点：递归函数到底返回节点、布尔值还是尾节点、子树关系判定和结果回传的语义是否统一。
     * Tips：先枚举起点，再做同构匹配，别把两步递归揉在一起。
     */
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        return false;
    }

    /**
     * 100287. 树的子结构
     * 力扣链接：<a href="https://leetcode.cn/problems/shu-de-zi-jie-gou-lcof/">100287. 树的子结构</a>
     * 考察频率：46
     * 核心思路：这类匹配题通常拆成两层递归：先在大树里枚举可能的起点，再从当前起点出发判断两棵树是否匹配。空树和空节点的判定规则要提前说清。
     * 面试关注点：递归函数到底返回节点、布尔值还是尾节点、子树关系判定和结果回传的语义是否统一。
     * Tips：子结构和子树不一样，空树不算匹配成功。
     */
    public boolean isSubStructure(TreeNode A, TreeNode B) {
        return false;
    }

    /**
     * 114. 二叉树展开为链表
     * 力扣链接：<a href="https://leetcode.cn/problems/flatten-binary-tree-to-linked-list/">114. 二叉树展开为链表</a>
     * 考察频率：44
     * 核心思路：展开为链表的关键是保持先序遍历顺序，同时把左子树整体搬到右边。面试里常见写法是递归返回尾节点，或者用反向先序把链表从后往前串。
     * 面试关注点：递归函数到底返回节点、布尔值还是尾节点、子树关系判定和结果回传的语义是否统一。
     * Tips：展开后的链表顺序必须和先序遍历完全一致。
     */
    public void flatten(TreeNode root) {
    }

    /**
     * 124. 二叉树中的最大路径和
     * 力扣链接：<a href="https://leetcode.cn/problems/binary-tree-maximum-path-sum/">124. 二叉树中的最大路径和</a>
     * 考察频率：177
     * 核心思路：最大路径和最容易误判的点是：递归返回给父节点的只能是一条单臂路径，但更新全局答案时可以把左右两边都接上。返回值和全局最优值的含义并不相同。
     * 面试关注点：递归返回值和全局答案各自代表什么、后序遍历为什么最合适、负贡献是否需要裁掉。
     * Tips：返回父节点的是单臂路径，更新全局时才能把左右两边都接上。
     */
    public int maxPathSum(TreeNode root) {
        return 0;
    }

    /**
     * 96. 不同的二叉搜索树
     * 力扣链接：<a href="https://leetcode.cn/problems/unique-binary-search-trees/">96. 不同的二叉搜索树</a>
     * 考察频率：31
     * 核心思路：这题不是在构造树，而是在计数。把每个数字当根时，左右子树方案数相互独立，相乘后再对所有根位置求和即可。
     * 面试关注点：根节点枚举后左右子树方案数为什么相乘、区间 DP 和卡特兰数解释是否都能讲通。
     * Tips：卡特兰母题，枚举根节点后左右方案数相乘。
     */
    public int numTrees(int n) {
        return 0;
    }
}
