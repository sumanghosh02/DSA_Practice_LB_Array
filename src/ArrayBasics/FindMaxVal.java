package ArrayBasics;

public class FindMaxVal {
    public static void main(String[] args) {
        int arr[] = {4,2,-5,21,15};
        int maxVal = arr[0];

        for(int i=0; i<arr.length; i++){
            if(maxVal < arr[i]){
                maxVal = arr[i];
            }
        }
        System.out.println(maxVal);
    }
}
