import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;
public class Assignment3{
    public static void main (String[] args){
        

        List<String> input = Arrays.asList("bucket","rat","mango","tango","ogtan","tar","atr");
        ArrayList<ArrayList<String>> result = groupAnagram(input);

        System.out.println(result);
        
        
    
    }   

    // Map : <Sorted String, String>
    public static ArrayList<ArrayList<String>> groupAnagram(List<String> list){
        HashMap<String,ArrayList<String>> map = new HashMap<>();
        
        for(int i = 0 ; i < list.size(); i++){
            if(!map.containsKey(sort(list.get(i)))){
                ArrayList<String> lst = new ArrayList<>();
                lst.add(list.get(i));
                map.put(sort(list.get(i)),lst);
            }else{
                map.get(sort(list.get(i))).add(list.get(i));
            }
        }

        return new ArrayList<>(map.values());


    }

    // sort string by ascii
    public static String sort(String str){
        char[] c = str.toCharArray();
        int[] nums = new int[c.length];
        for(int i = 0 ; i < c.length; i++){
            nums[i] = (int) c[i];
        }

        quickSort(nums, 0, nums.length-1);
        merge(nums);
        for(int i = 0 ; i < nums.length; i ++){
            c[i] = (char)nums[i];
        }
        
        return new String(c);
    }


    // worst case : O(n^2)  average case : O (nlogn)
    public static void quickSort(int[] arr, int low, int high) {
        if(low < high) {
            int p = partition(arr, low, high); 
            quickSort(arr, low, p - 1);       
            quickSort(arr, p + 1, high);     
        }
    }


    // find all the elements smaller than pivot and sort.
    private static int partition(int[] arr, int low, int high) {
        int pivot = arr[high]; //last element is pivot
        int i = low - 1; 

        for(int j = low; j < high; j++) {
            if(arr[j] <= pivot) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        // array[i+1] = pivot
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;  // return pivot
    }

    
    // Time : O(nlogn)
    static void merge(int[] array){
        if(array.length<=1)return;
        // first stop : devide to 2 arrays.
        int[] left = new int [(array.length)/2];
        int[] right = new int [array.length-left.length];
        
        


        for(int i = 0; i < array.length; i++){
            if(i < array.length/2){
                left[i] = array[i];
            }else{
                right[i - array.length/2] = array[i];
            }
        }

        merge(left);
        merge(right);
        mergesort(array, left,right);

            
    }
    public static int[] mergesort(int[] array, int[] left, int[] right){
        
        //merge 2 arrays
        int l = 0;
        int r = 0;
        int i = 0;
        // 2 pointers
        while(l < left.length && r < right.length){
            if(left[l] < right[r]){
                array[i] = left[l];
                i++;
                l++;
            }else if(left[l] > right[r]){
                array[i] = right[r];
                i++;
                r++;
            }
        }
        while(l < left.length){
            array[i] = left[l];
            l++;
            i++;
        }
        while(r < right.length){
            array[i] = right[r];
            r++;
            i++;
        }
        return array;
    }

    
}