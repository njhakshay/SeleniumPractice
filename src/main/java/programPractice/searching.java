package programPractice;

public class searching {
    public static int binarySearch(int[] arr, int element){
        int right=arr.length-1,left=0;
        while(right>=left){
            int mid = left+(right-left)/2;
            if(arr[mid]==element)return mid;
            if(arr[mid]>element)left=mid+1;
            if(arr[mid]<element)right=mid-1;
        }
        return -1;
    }
    public static void main(String[] args){
        int[] arr = {10, 20, 30, 40, 50,60};
        int result = searching.binarySearch(arr,30);
        if(result==-1)
            System.out.println("No element found");
        else System.out.println("element found at"+(result+1)+" location");
    }
}
