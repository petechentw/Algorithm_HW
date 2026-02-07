

public class Assignment2{
    public static void main(String[] args){

        int[] test1= {1,2,3,4,5,6};
        int target1 = 3;

        int[] test2 = {3,5,8,9,9,9,10,14,15};
        int target2 = 9;

        int[] test3 = {};
        int target3 = 1;

        int[] test4 = {1,2,3,4};
        int target4 = 5;

        int[] test5 = {3,5,8,9,9,9,9,9,9,9,9,9,10,14,15};
        int target5 = 9;



        Task1 test = new Task1();

        int f = test.FBS(test2,target2)+1;
        int l = test.LBS(test2,target2)+1;

        if(f <= 0 || l <= 0){
            System.out.println("error");
        }else{
            System.out.println(f);
            System.out.println(l);
        }

        
       

//----Task2----------------------------------------------------------
        Task2 task2 = new Task2();

        int[][] matrix1 = {
            {1, 3, 5, 7},
            {10, 11, 16, 20},
            {23, 30, 34, 60}
        };
        int numToFind1 = 3;   // true
        int numToFind2 = 13;  // false

       
        int[][] matrix2 = {
            {1, 2, 3},
            {10, 11, 12},
            {20, 21, 22}
        };
        int numToFind3 = 1;   // true
        int numToFind4 = 22;  // true
        int numToFind5 = 0;   // false
        int numToFind6 = 25;  // false

        
        int[][] matrix3 = {
            {5, 10, 15, 20}
        };
        int numToFind7 = 10;  // true
        int numToFind8 = 25;  // false

        
        int[][] matrix4 = {
            {2},
            {4},
            {6},
            {8},
            {10}
        };
        int numToFind9 = 6;   // true
        int numToFind10 = 7;  // false

       


        
        int[][] matrix6 = {{}};
        int numToFind12 = 1;  // false

        
        int[][] matrix7 = {
            {1, 2, 3, 4, 5},
            {10, 11, 12, 13, 14},
            {20, 21, 22, 23, 24}
        };
        int numToFind13 = 14; // true
        int numToFind14 = 19; // false

        
        int row = task2.RBS(matrix1, numToFind2);
        int col = task2.CBS(matrix1[row],numToFind2);
        
        if(col > -1){
            System.out.println("true");
        }else{
            System.out.println("flase");
        }
        

        
        task2.findnums(matrix1, numToFind1);   // true
        task2.findnums(matrix1, numToFind2);   // false
        task2.findnums(matrix2, numToFind3);   // true
        task2.findnums(matrix2, numToFind4);   // true
        task2.findnums(matrix2, numToFind5);   // false

        task2.findnums(matrix2, numToFind6);   // false
        task2.findnums(matrix3, numToFind7);   // true
        task2.findnums(matrix3, numToFind8);   // false
        task2.findnums(matrix4, numToFind9);   // true
        task2.findnums(matrix4, numToFind10);  // false
        
        task2.findnums(matrix6, numToFind12);  // false
        task2.findnums(matrix7, numToFind13);  // true
        task2.findnums(matrix7, numToFind14);  // false
        
    }
}