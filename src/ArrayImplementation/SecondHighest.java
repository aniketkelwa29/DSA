package ArrayImplementation;

public class SecondHighest {
    public static void main(String[] args) {
        int arr[] = {10,15,12,13,14};
        int max = arr[0];

        for(int i=0;i< arr.length ; i++){
            if(max<arr[i]){
                max = arr[i];
            }
        }
        System.out.println("maximum element in the array is "+max);

    }
}
