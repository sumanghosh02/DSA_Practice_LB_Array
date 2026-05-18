package TwoDArraysBasicsLB;

public class JaggedArray {

    public static void printArray(int[][] arr) {

        for (int rowIndex = 0; rowIndex < arr.length; rowIndex++) {

            int colLength = arr[rowIndex].length;

            for (int colIndex = 0; colIndex < colLength; colIndex++) {

                System.out.print(arr[rowIndex][colIndex] + " ");
            }
            System.out.println();
        }
    }

        public static void main (String[]args){
            int arr[][] = {{1, 2},
                    {3, 3, 6, 7},
                    {5, 5, 5, 9, 8},
                    {4}};
            printArray(arr);

        }
    }

