package ArrayBasics;

import java.util.Scanner;

public class FindMinValInsideArray {
    public static void main(String[] args) {
        int arr[] = new int[5];
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Values: ");

        for (int i = 0; i < arr.length; i++) {
            int input = sc.nextInt();
        }
        int minNum = arr[0];

        for (int i = 0; i < arr.length; i++) {
            if (minNum > arr[i]) {
                minNum = arr[i];
            }
        }
        System.out.println(minNum);
    }
}
