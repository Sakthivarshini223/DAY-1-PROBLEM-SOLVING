import java.util.*;
public class threePointer{
    public static void main(String[] args) {
        int[] arr={2,0,2,1,1,0};
        int min=0;
        int mid=0;
        int max=arr.length-1;
        while(mid<=max){
            if(arr[mid]==0){
                int temp=arr[min];
                arr[min]=arr[mid];
                arr[mid]=temp;
                min++;
                mid++;
            }
            else if(arr[mid]==1){
                mid++;
            }
            else{
                int temp=arr[mid];
                arr[mid]=arr[max];
                arr[max]=temp;
                max--;
            }
        }
        System.out.print(Arrays.toString(arr));
    }
}
