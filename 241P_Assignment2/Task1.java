

    public class Task1{
        // [4,5]
        

       

        // Time : 
        
        int FBS(int[] array, int target){
            if(array == null){
                return -1;
            }
            if(array.length == 0){
                return -1;
            }
            int f = 0;
            int l = array.length-1;
            int first = -1;
            
            while(f <= l){
                int mid = (f + l) / 2;
                if(array[mid]  == target){
                    l = mid - 1;
                    first = mid;
                    
                }
                if(array[mid]  < target){
                    f = mid + 1;
                   
                }
                if(array[mid] >target){
                    l = mid -1;
                
                }
            }

            return first;
        }

        int LBS(int[] array, int target){
            if(array == null){
                return -1;
            }
            if(array.length == 0){
                return -1;
            }
            int f = 0;
            int l = array.length-1;
            int last = -1;
            while(f <= l){
                int mid = (f + l) / 2;
                if(array[mid] == target){
                    last = mid;
                    f = mid +1;
                    
                }
                if(array[mid] < target){
                    f = mid + 1;
                    
                }
                if(array[mid]>target){
                    l = mid -1;
                    
                }
            }

            return last;
        }
    }
