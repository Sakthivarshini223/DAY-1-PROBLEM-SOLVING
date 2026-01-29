public class twoPointerSwap{
    public static void main(String[] args){
        int[] arr={3,0,4,2,0,1};
        int i=0;
        for(int j=0;j<arr.length;j++){
            if(arr[j]!=0){
                int temp=arr[j];
                arr[j]=arr[i];
                arr[i]=temp;
                i++;
            }
        }
        for(int n:arr){
            System.out.print(n+" ");
        }
    }
}