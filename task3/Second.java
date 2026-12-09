package Task3;

public class Second {
    public static void main(String[] args) {
        int arr[] ={45000,65000,35000,90000,80000};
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
            System.out.println("Second highest salary not found");
        }
        else{
            System.out.println("Second highest salary found:"+second);
        }
    }
}
