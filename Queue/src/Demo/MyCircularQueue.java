package Demo;

class MyCircularQueue {
//    力扣 622  循环队列
    public int[] elem;
    public int front;//队头
    public int rear;//队尾


    public MyCircularQueue(int k) {
        elem = new int[k+1];
    }
    
    public boolean enQueue(int value) {
//        入队
        if (isFull()){
            return false;
        }
        elem[rear] = value;
        //循环队列中使用 (rear+1) % elem.length 来更新 rear 指针
        rear = (rear+1)%elem.length;
        return true;
    }
    
    public boolean deQueue() {
//        出队列
        if (isEmpty()){
            return false;
        }
        front = (front+1)% elem.length;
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
        return front == rear;
    }
    
    public boolean isFull() {
        return (rear+1)% elem.length == front;
    }
}