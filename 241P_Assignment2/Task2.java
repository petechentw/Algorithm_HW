public class Task2 {
    void findnums(int[][] matrix, int target){
        

    }

    int RBS(int[][] matrix, int target){
        int l = 0;
        int r = matrix.length-1;
        int result = -1; 
        while(r >= l){
            
            int mid = (l + r)/2;
            int mid_value = matrix[mid][0];
            if(matrix[mid][0] > target){
                r = mid -1;
            }else if(matrix[mid][matrix[mid].length-1] < target ){
                l = mid + 1;
            }else if(matrix[mid][0] <= target && matrix[mid][matrix[mid].length-1] >= target){
                result = mid;
                break;
            }
        }
        return result;
    }

    int CBS(int[] array,int target){
        int l = 0;
        int r = array.length-1;
        int result = -1;

        while(l <= r){
            int mid = (r+l)/2;
            if(array[mid] > target){
                r = mid -1;
            }else if(array[mid] < target){
                l = mid +1;
            }else if (array[mid] == target){
                result = mid;
                break;
            }

        }
        return result;
    }
}
