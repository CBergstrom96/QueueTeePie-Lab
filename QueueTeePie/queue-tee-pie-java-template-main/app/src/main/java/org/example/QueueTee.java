package org.example;

public class QueueTee {

    //Were we supposed to implement the 'circular queue' mentioned on the website?
    //In my tests, this array becomes spent after 1 full enqueue/dequeue cycle. 

    private Cutie[] cuties;
    private int front = -1;
    private int rear = -1;
    private int size = 0;

    public QueueTee() {
        cuties = new Cutie[3];
    }

    public void enqueue(Cutie cutie) {
        if(size >= cuties.length || rear >= cuties.length - 1) {
            System.out.println("Queue is full or spent");
            return;
        } else {
            if(front == -1) {
                front = 0;
            }
            rear++;
            cuties[rear] = cutie;
            size++;
        }
    }

    public Cutie dequeue() {
        if(size <= 0) {
            System.out.println("Queue is empty");
            return null;
        }
        Cutie cutie = cuties[front];
        cuties[front] = null;
        front++;
        size--;
        return cutie;
    }

    public int getSize() {
        return size;
    }

}
