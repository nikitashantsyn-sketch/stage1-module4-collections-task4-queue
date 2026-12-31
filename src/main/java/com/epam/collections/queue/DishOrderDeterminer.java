package com.epam.collections.queue;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;

public class DishOrderDeterminer {
    public List<Integer> determineDishOrder(int numberOfDishes, int everyDishNumberToEat) {
        List<Integer> integers = new ArrayList<>();
        List<Integer> integers2 = new ArrayList<>();
        for (int i = 1; i <= numberOfDishes; i++) {
            integers.add(i);
        }
        int n = 1;

        while(integers2.size() != numberOfDishes){

                List<Integer> indexes = new ArrayList<>();

            for (int i = 0; i < integers.size(); i++) {
                if(n % everyDishNumberToEat == 0){
                    integers2.add(integers.get(i));
                    indexes.add(i);
                }
                n++;
            }
            indexes = indexes.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
            for(Integer in : indexes){
                integers.remove(in.intValue());

            }

        }
        return integers2;
    }
}
