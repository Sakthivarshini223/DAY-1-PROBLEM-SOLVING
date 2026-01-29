
import java.util.ArrayList;

public class findFrequency{
    public static void main(String[] args) {
        int[] arr={5, 3, 8, 5, 2, 8, 3, 5, 1, 4, 6, 7, 2, 9, 0, 1, 3, 4, 5, 6, 7, 8, 9, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9,};
        ArrayList<Integer> list=new ArrayList<>();      
        for(int i=0;i<arr.length;i++){
            int count=0;
            if(!list.contains(arr[i])){
            for(int j=0;j<arr.length;j++){
                if(i!=j&&arr[i]==arr[j]){
                    count++;
                }
            }
    
            list.add(arr[i]);
            System.out.println(arr[i]+" - "+count);
            }
        }
    }
}