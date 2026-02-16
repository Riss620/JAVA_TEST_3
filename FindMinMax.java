package com.test3;
import java.util.Scanner;
public class FindMinMax {
        public static void findMinMax(int[] numbers) {
            if (numbers == null || numbers.length == 0) {
                System.out.println("Array is empty");
                return;
            }
            int min = numbers[0];
            int max = numbers[0];

            for (int i = 1; i < numbers.length; i++) {
                if (numbers[i] < min) {
                    min = numbers[i];
                }
                if (numbers[i] > max) {
                    max = numbers[i];
                }
            }

            System.out.println("MinNum: " + min);
            System.out.println("MaxNum: " + max);
        }

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter size of array ");
            int n = sc.nextInt();

            int[] arr = new int[n];
            System.out.println("Enter " + n + " array elements:");
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }
            findMinMax(arr);
            sc.close();
        }
    }


