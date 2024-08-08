package demo1;

/**
 * @ClassName HashBucket
 * @Description 哈希桶
 * @Author ZJX
 * @Date 2024/8/7 14:56
 * @Version 1.0
 */
public class HashBucket {
    static class Node{
        public String key;
        public int val;
        public Node next;

        public Node(String key, int val) {
            this.key = key;
            this.val = val;
        }

    }

    public Node[] array;
    public int usedSize;

    public HashBucket(){
        array = new Node[10];
    }

    // 哈希函数
    private int hashFunc(String key) {
        return Math.abs(key.hashCode() % array.length);
    }

    /*
     * @param key:
    	 * @param val:
      * @return void
     * @author: ZJX
     * @description:  哈希桶的插入元素
     * @date: 2024/8/7 15:03
     */
    public void put(String key, int val) {
        int index = hashFunc(key); // 利用哈希函数计算出数组下标
        Node newNode = new Node(key,val);
        Node cur = array[index]; // 获取索引位置的头节点
    }
}
