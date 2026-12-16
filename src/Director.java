public class Director extends Person {
    int numberOfShows;

    public Director(String name, String surname, String gender, int numberOfShows) {
        super(name, surname, gender);
        this.numberOfShows = numberOfShows;
    }


    public int getNumberOfShows() {

        return numberOfShows;
    }

    public void setNumberOfShows(int numberOfShows) {

        this.numberOfShows = numberOfShows;
    }

    @Override
    public String toString() {
        return super.toString() +
                "numberOfShows=" + numberOfShows +
                '}';
    }



}