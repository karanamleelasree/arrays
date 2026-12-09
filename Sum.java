import java.util.Scanner;

public class Sum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int sum=0;
        int a[] =new int[5];
        System.out.println("Enter array elemnts:");
        for(int i=0;i<5;i++){
            a[i] =sc.nextInt();
        }
        for(int i=0;i<5;i++){
            sum =sum+a[i];
        }
        System.out.println("the sum of array elemnts is:"+sum);
    }
}
