import java.util.ArrayList;


public class City{
    String name;
    String population;
    ArrayList<City> con_cities;
    int cost = -1;

    City(String name){
        this.name = name ;
        this.population = null;
        this.con_cities = new ArrayList<>();
    }

    City(String name,String population){
        this.name = name ;
        this.population = population;
        this.con_cities = new ArrayList<>();
    }

    void connectto(City city){
        this.con_cities.add(city);
    }

    boolean equals(City city){
        if(this.name.equals(city.name) ){
            return true;
        }else{
            return false;
        }
    }

    boolean equals(String city){
        if(this.name.equals(city) ){
            return true;
        }else{
            return false;
        }
    }


}