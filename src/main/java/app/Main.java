package app;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Random rand = new Random();
        Scanner sc = new Scanner(System.in);
        int[] numbers = new int[15];
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = rand.nextInt(101);
        }
        System.out.println("Початковий вигляд масиву: " + Arrays.toString(numbers));
        insertionSort(numbers);
        System.out.println("Відсортований масив: " + Arrays.toString(numbers));
        System.out.println("Введіть число для пошуку: ");
        int search = Integer.parseInt(sc.nextLine());
        int i = binarySearch(numbers, search);
        if (i == -1) {
            System.out.println("Число відсутнє в масиві");
        } else {
            System.out.println("Індекс числа " + search + " у відсортованому масиві: " + i);
        }

    }


    public static void insertionSort(int[] arr) {
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }

    }

    public static int binarySearch(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] == target) {
                return mid;
            } else if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1;
    }
}
