package TwoDArraysBasicsLB;

public class BasicsFunctionsof2Darrays {

    public static void print2DArray(int arr[][]){

        for(int row=0; row<arr.length; row++){
            for(int col=0; col<arr.length; col++){
                System.out.print("("+arr[row][col]+")");
            }
            System.out.println();
        }
    }


    public static void main(String[] args) {
        //creation-allocation
        int matrix[][] = new int [3][3];
        //initialization
        int matrixx[][] = {{1,2},{3,3,6,7},{5,5,5,9,8},{4}};

        //System.out.println(matrixx[0][0]);
        print2DArray(matrixx);
    }


}
