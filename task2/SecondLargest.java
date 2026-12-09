package Task2;

public class SecondLargest {
    public static void main(String[] args) {
        int arr[] ={20,60,40,100,30};
        int largest = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>largest){
                second = largest;
                largest = arr[i];
            }
            else if(arr[i]>second && arr[i]!=largest){
                second = arr[i];
            }
        }
        if(second==Integer.MIN_VALUE){
            System.out.println("Second largest element not found");
        }
        else{
            System.out.println("Second largest element  found"+second);
        }
    }
}
