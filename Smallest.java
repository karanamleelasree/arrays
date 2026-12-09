public class Smallest {
    public static void main(String[] args) {
        int arr[] ={1000,80,40,60};
        int min=arr[0];
        for(int i=0;i<4;i++){
            if(arr[i]<min){
                min =arr[i];
            }
        }
        System.out.println("the minimum element is:"+min);
    }
}


