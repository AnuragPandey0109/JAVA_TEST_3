package com.lpu.testtt;
import java.util.Scanner;
public class MinAndMax {
    public static void findMinMax(int[] numbers){

        if (numbers == null || numbers.length == 0) {
            System.out.println("Array is empty");
        }

        int min = numbers[0];
        int max = numbers[0];

        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] < min) {
                min = numbers[i];
            } else if (numbers[i] > max) {
                max = numbers[i];
            }

        }
        System.out.println("Min: " + min);
        System.out.println("Max: " + max);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int sizeOfAnArray = sc.nextInt();
        int[] arr = new int[sizeOfAnArray];

        for (int i = 0; i < sizeOfAnArray; i++) {
            arr[i] = sc.nextInt();
        }
        findMinMax(arr);


    }
}
