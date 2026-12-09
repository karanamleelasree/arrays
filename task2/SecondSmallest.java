package Task2;

public class SecondSmallest{
    public static void main(String[] args) {
        int arr[]={80,20,40,10,60};
        int smallest =Integer.MAX_VALUE;
        int second = Integer.MAX_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]<smallest){
                second = smallest;
                smallest = arr[i];
            }
            else if(arr[i]<second && arr[i]!=smallest){
                second = arr[i];
            }
        }
        if(second == Integer.MAX_VALUE){
            System.out.println("the second element is not found");
        }
        else{
            System.out.println("the second smallest element found"+second);
        }
    }
}
