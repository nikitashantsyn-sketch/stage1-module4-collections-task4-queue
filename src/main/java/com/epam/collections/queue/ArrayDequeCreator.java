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
    public Integer addToHead(Queue<Integer> queue,Integer n){
        Queue<Integer> integerQueue = new ArrayDeque<>();

        while (!queue.isEmpty()){
            integerQueue.add(queue.poll());
        }
        queue.add(n);
        queue.addAll(integerQueue);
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
                addToHead(firstQueue,arrayDeque.poll());
                arrayDeque.add(getFirstElement(firstQueue));
                arrayDeque.add(getFirstElement(firstQueue));
            }
            if(!secondQueue.isEmpty()){
                addToHead(secondQueue,arrayDeque.poll());
                arrayDeque.add(getFirstElement(secondQueue));
                arrayDeque.add(getFirstElement(secondQueue));
            }
        }
        return arrayDeque;
    }
}
