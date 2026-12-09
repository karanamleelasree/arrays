package Task2;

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
