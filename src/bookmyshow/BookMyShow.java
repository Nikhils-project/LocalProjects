package bookmyshow;

import java.util.*;

public class BookMyShow {

    TheatreController theatreController;
    MovieController movieController;
    List<City> cityList;

    public void initialize(){
        theatreController = new TheatreController();
        movieController = new MovieController();
        cityList = new ArrayList<>();
        createMovieData();
    }

    private void createMovieData(){

        Movie movie1 = new Movie("Bahubali" , 3);
        Movie movie2 = new Movie("Avengers" , 3);

        Show show1_1 =  new Show(1,4,7,movie1,new Screen(1));
        Show show2_1 = new Show(2, 8,11 , movie2,new Screen(2));

        Show show1_2 = new Show(3,1,4,movie1,new Screen(1));
        Show show2_2 = new Show(4, 9, 12, movie2,new Screen(1));

        List<Show> theatre1 = new ArrayList<>();
        theatre1.add(show1_1);
        theatre1.add(show2_1);

        List<Show> theatre2 = new ArrayList<>();
        theatre2.add(show1_2);
        theatre2.add(show2_2);
        Theatre noidaTheatre = new Theatre();
        noidaTheatre.initializeAllShowAndScreen(1,theatre1, new ArrayList<>());

        Theatre delhi = new Theatre();
        delhi.initializeAllShowAndScreen(2, theatre2 , new ArrayList<>());

        List<Theatre> allNoidaTheatre= new ArrayList<>();
        List<Theatre> allDelhiTheatre = new ArrayList<>();

        allNoidaTheatre.add(noidaTheatre);
        allDelhiTheatre.add(delhi);

        City city1 = new City("Noida",1);
        City city2 = new City("Delhi" , 2);
        cityList.add(city1);
        cityList.add(city2);

        Map<City , List<Theatre>> mp = new HashMap<>();
        mp.put(city1, allNoidaTheatre);
        mp.put(city2, allDelhiTheatre);
        theatreController.setTheatreData(mp);

        // Movie controller data
        ArrayList<Movie> lst =  new ArrayList<>();
        lst.add(movie1);
        lst.add(movie2);
        Map<City , List<Movie>> temp = new HashMap<>();
        temp.put(city1 , lst);
        temp.put(city2 , lst);
        movieController.setData(temp);
    }

    void startBooking(){
        // Display city List
        System.out.println("Choose city :- ");
        int i=1;
        for(City city : cityList){
            System.out.println("Press" +i +" for "+city.name);
            i++;
        }

        Scanner sc = new Scanner(System.in);
        int cityInput =  sc.nextInt();
        // Display all movies

        List<Movie> movies = movieController.getMoviesByCity(cityList.get(cityInput -1));
        i=1;
        for(Movie movie : movies){
            System.out.println("Press" +i +" for "+movie.name);
            i++;
        }
        int movieInput=sc.nextInt();


        List<Show> lst = theatreController.getAllShowForMovieInSpecificCity(cityList.get(cityInput -1) ,movies.get(movieInput-1));
        i=1;
        for(Show obj : lst){
            System.out.println("Press" +i +" for booking "+obj.getMovie().name +" with Start time "+obj.getStartTime());
            i++;
        }

        int bookShow = sc.nextInt();
        System.out.println("choose seat number range from 1 to 100");
        int seatNumber = sc.nextInt();
        if(lst.get(bookShow-1).bookSeat(seatNumber-1)){
            System.out.println("Seat has been booked thanks");
        }else{
            System.out.println("Seat has been already booked thanks try again");
        }

    }
}
