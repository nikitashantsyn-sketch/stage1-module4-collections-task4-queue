package com.epam.collections.queue;

import java.util.ArrayDeque;
import java.util.PriorityQueue;
import java.util.Queue;

public class ArrayDequeCreator extends PriorityQueue<String> {
    public Integer getFirstElement(Queue<Integer> queue){
        Queue<Integer> integerQueue = new ArrayDeque<>();

        while (queue.size() != 1){
            integerQueue.add(queue.poll());
        }
        Integer n = queue.poll();
        queue.addAll(integerQueue);
        return n;
    }
    public Integer addToHead(Queue<Integer> queueFrom,Queue<Integer> queueTo){
        Queue<Integer> integerQueue = new ArrayDeque<>();

        while (queueFrom.size() != 1){
            integerQueue.add(queueFrom.poll());
        }
        int n = queueFrom.poll();
        queueTo.add(n);
        queueFrom.addAll(integerQueue);
        queueFrom.add(queueTo.poll());
        queueFrom.add(queueTo.poll());


        return n;
    }
    public ArrayDeque<Integer> createArrayDeque(Queue<Integer> firstQueue, Queue<Integer> secondQueue) {
        ArrayDeque<Integer> arrayDeque = new ArrayDeque<>();
        arrayDeque.add(firstQueue.poll());
        arrayDeque.add(firstQueue.poll());
        arrayDeque.add(secondQueue.poll());
        arrayDeque.add(secondQueue.poll());
        while (!firstQueue.isEmpty() || !secondQueue.isEmpty()){
            if(!firstQueue.isEmpty()){
                addToHead(arrayDeque,firstQueue);
                //arrayDeque.add(firstQueue.poll());
               //arrayDeque.add(firstQueue.poll());
            }
            if(!secondQueue.isEmpty()){
                addToHead(arrayDeque,secondQueue);
                //arrayDeque.add(secondQueue.poll());
               // arrayDeque.add(secondQueue.poll());
            }
        }

        return arrayDeque;
    }
}
