package Demo;

class MyCircularQueue {
//    力扣 622  循环队列
    public int[] elem;
    public int front;//队头
    public int rear;//队尾
     public int userdSize;//队列中元素数量


    public MyCircularQueue(int k) {
        elem = new int[k];
        front = 0;
        userdSize = 0;
        rear = 0;
    }
    
    public boolean enQueue(int value) {
//        入队
        if (isFull()){
            return false;
        }
        elem[rear] = value;
        //循环队列中使用 (rear+1) % elem.length 来更新 rear 指针
        rear = (rear+1)%elem.length;
        userdSize++;
        return true;
    }
    
    public boolean deQueue() {
//        出队列
        if (isEmpty()){
            return false;
        }
        front = (front+1)% elem.length;
        userdSize--;
        return true;
    }
    
    public int Front() {
        if (isEmpty()){
            return -1;
        }else return elem[front];
    }
    
    public int Rear() {
//        获取队尾元素
        if (isEmpty()){
            return -1;
        }
        int index = (rear == 0)? elem.length-1 : rear-1;
        return elem[index];

    }
    
    public boolean isEmpty() {
        return userdSize == 0;
    }
    
    public boolean isFull() {
        return userdSize == elem.length;
    }
}