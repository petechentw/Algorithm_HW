import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;
public class Assignment5{
    public static void main(String[] args){
        // Time : O(s1*s2) sliding window
        task1("ab", "eidbaooo");     
        task1("ab", "eidboaoo");      
        task1("aab", "aaaaaa");  
        task1("a", "b");  
        task1("", "anything");        
        



        
        // Time : O(1)
        task2(Arrays.asList(1,2,3,4,5,6,7,8));
        task2(Arrays.asList(1,5,8,6,3,7,2,5));
        task2(Arrays.asList(1,5,8,6,3,7,2,4));
        task2(Arrays.asList(4,4,4,4,4,4,4,4));
        

    }

    
    // Time : O(m*n) Space : o(1)
    static void task1(String s1, String s2){
        boolean result;
        int[] array = new int[26];
        
        for(char ch : s1.toCharArray() ){
            int i = (int)ch - 97; 
            array[i] ++;
        }

        int l = s1.length();
        if(l > s2.length()){
            System.out.println("False");
            return;
        }

        for(int j = 0; j < s2.length()-l; j++){
            result = true;
            int[] array2 = new int[26];
            

            for(int k = 0; k < l; k ++){
                int index = (int) s2.charAt(j+k) - 97;
                array2[ index ] ++;
            }


            for(int x = 0; x < 26 ; x++){


                if(array[x] - array2[x] != 0){
                    result = false;
                    break;
                }
                
                

            }
            if(result){
                System.out.println("True");
                return;
            }

            
        }
        System.out.println("False");


    }

    // Time : O(1)    Space : O(1)
    static void task2(List<Integer> input){
        //match
        ArrayList<int[]> all_solutions = new ArrayList<>();
        ArrayList<Integer> board = new ArrayList<>();
        find_all_result(board,0,all_solutions);
        int min = 10;
        
        for(int i = 0; i < all_solutions.size(); i ++ ){
            int count = 0;
            for(int j = 0; j < 8; j ++){
                int[] list = all_solutions.get(i);
                if(list[j] != input.get(j)-1){
                    count ++;
                }
            }
            if(count < min){
                min = count;
            }
        }

        System.out.println(min);

        
    }

    static void find_all_result(ArrayList<Integer> board, int index, ArrayList<int[]> result ){
        //position = (index, i)
        if(index >= 8){
            int[] solution = new int[8];
            
            for(int j = 0; j < 8; j++){
                solution[j] = board.get(j);
            }
            result.add(solution);

            
            return;
        }
        for(int i = 0; i < 8; i ++){
            if(check_safe_diagon(board, index, i) && check_safe_horizon(board, i)){
                board.add(i);
                find_all_result(board,index+1,result);
                board.remove(board.size() - 1);
            }
        }
        return;
    
        
    }
    static boolean check_safe_horizon(ArrayList<Integer> board,int row){
        for(int i : board){
            if(i == row){
                return false;
            }
        }
        return true;
    }

    static boolean check_safe_diagon(ArrayList<Integer> board, int col, int row) {
    for (int c = 0; c < board.size(); c++) {
        int r = board.get(c);
        if (Math.abs(r - row) == Math.abs(c - col)) {
            return false;
        }
    }
    return true;
}


}
