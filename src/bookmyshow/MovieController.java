package bookmyshow;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MovieController {

    Map<City, List<Movie>> cityVsMovie = new HashMap<>();

    public void setData(Map<City,List<Movie>> lst){
        cityVsMovie = lst;
    }

    public List<Movie> getMoviesByCity(City cityName){
        List<Movie> result = cityVsMovie.get(cityName);
        if(result==null){
            return new ArrayList<>();
        }
        return result;

    }
}
