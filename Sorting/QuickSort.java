import java.util.Arrays;
class QuickSort{
    static void sort(int []arr , int low ,int high){
        if(low < high){
        int pivotindex = partition(arr,low,high);
        
        sort(arr,low,pivotindex-1);

        sort(arr,pivotindex+1,high);
        }
    }

    static int partition(int []arr,int low,int high){
        int pivot = arr[high];
        int i =  low - 1;
        for(int j = low ;j < high ; j++){
            if(arr[j] < pivot){
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        int temp = arr[i+1];
        arr[i+1] = arr[high];
        arr[high]= temp;
        return i+1;
    }

    public static void main(String []args){
        QuickSort Q = new QuickSort();
        int []arr = {3,5,1,2,7,4,8};
        System.out.println("Before Sorting ="+Arrays.toString(arr));
        Q.sort(arr,0,arr.length-1);
        System.out.println("After Sorting ="+Arrays.toString(arr));
}
}