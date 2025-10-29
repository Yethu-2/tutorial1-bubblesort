package org.example;

import java.util.Arrays;

public class App {
    public static void main(String[] args) {
        int[] a = {70, 61, 72, 83, 38};
        int[] b = {7, 2, 76, 4, 99};
        int[] c = {28, 9, 13, 78, 19};
        int[] d = {68, 84, 41, 62, 18};
        int[] e = {37, 57, 40, 13, 50};

        BubbleSort.bubbleSort(a);
        BubbleSort.bubbleSort(b);
        BubbleSort.bubbleSort(c);
        BubbleSort.bubbleSort(d);
        BubbleSort.bubbleSort(e);


        System.out.println("Sorted a: " + Arrays.toString(a));
        System.out.println("Sorted b: " + Arrays.toString(b));
        System.out.println("Sorted c: " + Arrays.toString(c));
        System.out.println("Sorted d: " + Arrays.toString(d));
        System.out.println("Sorted e: " + Arrays.toString(e));
    }
}