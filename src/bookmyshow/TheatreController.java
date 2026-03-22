package bookmyshow;

import java.util.*;

public class TheatreController {

    Map<City, List<Theatre>> cityVsTheatre =  new HashMap<>();

    public void setTheatreData(Map<City,List<Theatre>> theatreData){
        cityVsTheatre = theatreData;
    }

    public  List<Show> showWiseDataForMovie(Movie movie, City city){
        List<Show> result =  new ArrayList<>();
        List<Theatre> allTheatreInCity = cityVsTheatre.get(city);
        for(Theatre obj : allTheatreInCity){
            List<Show> shows = obj.allShows;
            for(Show obj1: shows){
                if(Objects.equals(obj1.getMovie().name, movie.name)){
                    result.add(obj1);
                }
            }
        }
        return result;
    }


    public List<Show> getAllShowForMovieInSpecificCity(City city , Movie movie){
        List<Theatre> lst = cityVsTheatre.get(city);
        List<Show> shows =  new ArrayList<>();
        for(Theatre obj : lst){
            shows.addAll(obj.getAllShowsForMovie(movie.name));
        }

        return shows;
    }



}
