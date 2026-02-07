import java.util.HashMap;


public class Graph {
    HashMap<String,City> map;

    Graph(){
        map = new HashMap<>();
    }

    

    void addcities(String city, String population){
        if(!map.containsKey(city)){
            City ci = new City(city);
        ci.population = population;
        
        this.map.put(city,ci);
        }else{
            System.out.println(city + "is duplicated");
        }
        
    }

    void addcities(City city){
        if(!map.containsKey(city.name)){
            
        
        
            this.map.put(city.name,city);
        }else{
            System.out.println(city + "is duplicated");
        }
        
    }

    void addRoad( City city, City city2){

        if(city.con_cities.contains(city2) || city2.con_cities.contains(city)){
            System.out.println("the roead has already exist");
            System.out.println(city.name + "has connected to " + city2.name);
            return;
        }

        if(this.map.containsKey(city2.name) && this.map.containsKey(city.name) && !city.name.equals(city2.name)){
            map.get(city.name).con_cities.add(city2);
            map.get(city2.name).con_cities.add(city);
        }else{
            System.out.println("cities not found or two cities are the same");
            return;
        }
        
    }

    City getcity(String city){
        
        if(this.map.containsKey(city)){
            return this.map.get(city);
        }
        
        System.out.println("Not found city " + city);
        return null;
    }


}
