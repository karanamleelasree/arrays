//optimized code
import java.util.HashSet;

public class Duplicate {
    public static void main(String[] args) {
        HashSet<Integer> array =new HashSet<>();
        int arr[] ={10,20,30,10,30,40};
        for(int i=0;i<arr.length;i++){
            boolean isduplicate = false;
            for(int j=0;j<i;j++){
                if(arr[i]==arr[j]){
                    isduplicate = true;
                    break;
                }
                
            }
        if(!isduplicate){
            System.out.println(arr[i]+" ");
        }
            
        }

    }
}
// brute force
package Task2;
public class FindDuplicates {
    public static void main(String[] args) {
        int arr[] = {10, 20, 30, 10, 40, 20, 50};
        System.out.println("Duplicate elements are:");
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    System.out.println(arr[i]);
                    break;
                }
            }
        }
    }
}
