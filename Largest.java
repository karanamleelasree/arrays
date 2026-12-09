public class Largest {
    public static void main(String[] args) {
        int arr[] ={30,80,40,60};
        int max=0;
        for(int i=0;i<4;i++){
            if(arr[i]>max){
                max =arr[i];
            }
        }
        System.out.println("the maximum element is:"+max);
    }
}
