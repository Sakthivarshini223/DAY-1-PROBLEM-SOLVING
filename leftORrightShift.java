import java.util.*;
public class leftORrightShift{
    public static void main(String[] args) {
        int k=1;
        int[] arr={1,2,3,4,5,6};
        String str="right";
        if(str.equals("left")){
           System.out.print( Arrays.toString(leftShift(arr,k)));
        }
        else
        System.out.print(Arrays.toString(rightShift(arr,k)));
    }
    static int[] leftShift(int[] arr,int k){
        for(int i=0;i<k;i++){
            int temp=arr[0];
            for(int j=0;j<arr.length-1;j++){
                arr[j]=arr[j+1];
            }
            arr[arr.length-1]=temp;
        }
        return arr;
    }
    static int[] rightShift(int[] arr,int k){
         for(int i=0;i<k;i++){
            int temp=arr[arr.length-1];
            for(int j=arr.length-1;j>0;j--){
                arr[j]=arr[j-1];
            }
            arr[0]=temp;
        }
        return arr;
    }
}
