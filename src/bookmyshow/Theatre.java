package bookmyshow;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Theatre {

    int id;
    List<Show> allShows = new ArrayList<>();
    List<Screen> allScreen =  new ArrayList<>();

    public void initializeAllShowAndScreen(int id ,List<Show> lst , List<Screen> screenList){
        this.id = id;
        allShows.addAll(lst);
        allScreen.addAll(screenList);
    }

    public List<Show> getAllShowsForMovie(String movie){
        List<Show> result = new ArrayList<>();
        for(Show obj : allShows){
            if(obj.getMovie().name == movie){
                result.add(obj);
            }
        }

        return result;
    }
}
