import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Stack;

public class Assignment4{
    public static void main(String[] args){
        
        // read files
        Scanner scan_population = null;
        Scanner scan_road = null;

        try{
            File populationtxt = new File("city_population.txt"); 
            File roadnetworktxt = new File("road_network.txt"); 
            
            scan_population = new Scanner(populationtxt); 
            scan_road = new Scanner(roadnetworktxt);
        }
        catch (FileNotFoundException e) {
            System.out.println("找不到檔案！");
            e.printStackTrace();
        }


        // create graph
        Graph graph = new Graph();
        Graph test = new Graph();

        //create cities
        while(scan_population.hasNextLine()){
            String[] population = scan_population.nextLine().toString().split(":");
            
            graph.addcities(population[0].trim(), population[1].trim());
        }

        //create roead
        while(scan_road.hasNextLine()){
            String[] cities = scan_road.nextLine().toString().split(":");
            graph.addRoad(graph.getcity(cities[0].trim()),graph.getcity(cities[1].trim()));
        }


        
        //Test cases
        City A = new City("A","1");
        City B = new City("B","10");
        City C = new City("C","100");
        City D = new City("D","1000");
        City E = new City("E","10000");
        City F = new City("F","100000");
        City H = new City("H","14000");
        City G = new City("G","10000");
        City I = new City("I","2000");
        City J = new City("J","9000");
        City K = new City("K","3000");
        City L = new City("L","7000");


        /*                _ _ 
         *              /     \
         *             A - D - B       K    p:3000
         *            /   /    |
         *           H   /     C - F    G - J     p: 19000
         *            \ |     /
         *              I -- E
         *             /
         *            L
         *        population:134111
         * 
         */

        test.addcities(A);
        test.addcities(B);
        test.addcities(C);
        test.addcities(D);
        test.addcities(E);
        test.addcities(F);
        test.addcities(G);
        test.addcities(H);
        test.addcities(I);
        test.addcities(J);
        test.addcities(K);
        test.addcities(L);

        
        test.addRoad(A,B);
        test.addRoad(A,D);
        test.addRoad(B,D);
        test.addRoad(A,H);
        test.addRoad(H,I);
        test.addRoad(I,L);
        test.addRoad(I,E);
        test.addRoad(E,C);
        test.addRoad(C,B);
        test.addRoad(C,F);

        test.addRoad(G,J);
        test.addRoad(D, I);
        List<City> input_test = Arrays.asList(A,B,C,D,G,K,L);

        Task3(test,input_test);
        Task4(test,input_test );
        Task5(B,I);

        City Citrus_Heights = graph.getcity("Citrus Heights");
        City New_York = graph.getcity("New York");
        City Chicago = graph.getcity("Chicago");
        List<City> input = Arrays.asList(Citrus_Heights,New_York,Chicago);

        Task3(graph,input);
        Task4(graph,input);
        Task5(New_York,Chicago);
        

        

    }


    static void Task3(Graph graph,List<City> input){
        int i = 0;
        int task3 = 0;
        
        
        ArrayList<ArrayList<City>> result_DFS = new ArrayList<>();
        ArrayList<City> record= new ArrayList<>(); 
        while(i < input.size()){
            if(record.contains(input.get(i))){
                i ++;
                
            }else{

                ArrayList<City> list = new ArrayList<>();
                list = DFS(input.get(i));
                record.addAll(list);
                result_DFS.add(list);
                task3 ++;

            }
        }

        
        System.out.println("TASK3:  " +task3);
        System.out.println("______________");
    }
    
    
    static void Task4(Graph graph, List<City>input){
        int i = 0;
        
        
        ArrayList<Integer> Task4 = new ArrayList<>();
        ArrayList<City> record= new ArrayList<>(); 
        while(i < input.size()){
            if(record.contains(input.get(i))){
                i ++;
                
            }else{
                int sum = 0;
                ArrayList<City> list = new ArrayList<>();
                list = DFS(input.get(i));
                record.addAll(list);
                for(int j = 0; j < list.size(); j++){
                    sum += Integer.parseInt(list.get(j).population);
                }
                Task4.add(sum);

            }
        }
        System.out.println("TASK4:  ");
        
        for(int k = 0; k < Task4.size(); k ++){
            System.out.println(Task4.get(k));
        }
        

    }


    static void Task5(City start, City end){

        //BFS Time : O(Vertex + Edge)
        Queue<City> neighbor = new Queue<>();
        ArrayList<City> marked = new ArrayList<>();
        
        start.cost = 0;

        neighbor.enqueue(start);
        while(neighbor.size() > 0){
            City now = neighbor.dequeue();
            if(now.equals(end)){
                System.out.println("______________");
                System.out.println("TASK5:  "+end.cost);
                return;
            }
            if(!marked.contains(now)){
                marked.add(now);

                for(int i = 0; i < now.con_cities.size(); i ++){
                    if(!marked.contains(now.con_cities.get(i))){
                        if(now.con_cities.get(i).cost == -1){
                            now.con_cities.get(i).cost = now.cost +1;
                        }
                        
                        neighbor.enqueue(now.con_cities.get(i));
                
                    }
        
                }    
            }
            
        }
        
        System.out.println("No road to"+ end.name);
            
    }
    

    



    // start with parameter
    static ArrayList<City> DFS(City city){  
        //  O(Vertex + Edge)
        ArrayList<City> marked = new ArrayList<>();
        City now;
        Stack<City> neighbor = new Stack<>();

        neighbor.push(city);
        while(!neighbor.isEmpty()){
            now = neighbor.pop();
            if(!marked.contains(now)){
                marked.add(now);
                for(int i = 0; i < now.con_cities.size(); i ++){
                    neighbor.push(now.con_cities.get(i));
                }
            }

        }

        return marked;
    }


    
    

    //





}