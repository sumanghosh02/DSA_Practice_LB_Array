package TwoDArraysBasicsLB;

public class ForEachLoopTest {
    public static void main(String[] args) {

        int []arr = {10,20,30};
        for (int num : arr) {
            num = 5;
            System.out.print(num);
        }
        System.out.println();
        for(int x : arr){
            System.out.print(x + " ");
        }
    }
}
