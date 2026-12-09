import java.util.Scanner;

class Print{
    public static void main(String args[]){
        Scanner sc =new Scanner(System.in);
        int arr[] = new int[5];
        System.out.println("Enter array elements:");
        for(int i=0;i<5;i++){
           arr[i]=sc.nextInt();
        }
        System.out.println("Elements after input fom user:");
        for(int i=0;i<5;i++){
            System.out.println(arr[i]);
        }
    }
}