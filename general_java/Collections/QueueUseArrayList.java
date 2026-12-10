package general_java.Collections;

import java.util.ArrayList;

public class QueueUseArrayList {
    int size = 0;
    ArrayList<Integer> queueList;
    int front = 0;

    QueueUseArrayList(int size) {
        this.size = size;
        this.queueList = new ArrayList<Integer>();
    }

    public boolean isEmpty() {
        return queueList.isEmpty();
    }

    public boolean isFull() {
        return queueList.size() - front == size;
    }

    public void push(int value) {
        if (isFull()) {
            System.out.println("queue is full");
            return;
        }
        queueList.add(value);   // joins at the rear
    }

    public int pop() {
        if (isEmpty()) {
            System.out.println("queue is empty so cant be popped");
            return -1;
        }
        int popItem = queueList.get(front);
        front++;

        if (front == queueList.size())   // everything has been removed
        {
            queueList.clear();
            front = 0;
        }
        return popItem;
    }

    public int peek() {
        if (isEmpty()) {
            System.out.println("queue is empty cant get the peek element");
            return -1;
        }
        return queueList.get(front);
    }


}