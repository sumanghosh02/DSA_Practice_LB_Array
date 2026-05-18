package ArrayBasics;

public class ArrayMul {
    public static void main(String[] args) {
        int []arr = {10,20,3,5};
        int mul = 1;
        for(int index=0; index<arr.length; index++){
            System.out.println(mul*=arr[index]);
        }
        System.out.println(mul);
    }
}
