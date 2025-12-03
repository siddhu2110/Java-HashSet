package com.hashset;
import java.util.*;
public class Main {
    public static void main(String[] args) {

        HashSet<Integer> hashset = new HashSet<>();
        hashset.add(23);
        hashset.add(3);
        hashset.add(2);
        hashset.add(35);
        hashset.add(5);
//        hashset.add(null);
//        System.out.println(hashset);
//        System.out.println(hashset.remove(55));
//        System.out.println(hashset.isEmpty());
//        System.out.println(hashset);
//        System.out.println(hashset.contains(54));
//        System.out.println(hashset);
//        System.out.println(hashset.addAll(Arrays.asList(35,35,35,35,15)));
//        System.out.println(hashset);
        HashSet<Integer> hashset1=new HashSet<>();
        hashset1.add(23);
        hashset1.add(3);
        hashset1.add(2);
        hashset1.add(35);
        hashset1.add(25);
//        System.out.println(hashset.retainAll(hashset1));
//        System.out.println(hashset);
        System.out.println(hashset.containsAll(hashset1));
        System.out.println(hashset);
//        System.out.println(hashset.removeAll(hashset1));
//        System.out.println(hashset);
//        hashset.removeIf(t->t%5==0);
//        System.out.println(hashset);



    }
}


