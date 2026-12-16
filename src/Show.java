import java.util.ArrayList;

public class Show {
    private String title; // название спектакля
    private int duration; // время в минутах
    private Director director;
    private ArrayList<Actor> listOfActors;

    public Show(String title, int duration, Director director, ArrayList<Actor> listOfActors) {
        this.title = title;
        this.duration = duration;
        this.director = director;
        this.listOfActors = listOfActors;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public Director getDirector() {
        return director;
    }

    public void setDirector(Director director) {
        this.director = director;
    }

    public ArrayList<Actor> getListOfActors() {
        return listOfActors;
    }

    public void setListOfActors(ArrayList<Actor> listOfActors) {
        this.listOfActors = listOfActors;
    }

    @Override
    public String toString() {
        return "Show{" +
                "title='" + title + '\'' +
                ", duration=" + duration +
                ", director=" + director +
                ", listOfActors=" + listOfActors +
                '}';
    }

    public void printActorList() {
        System.out.println("Актеры спектакля" + title);

        if (listOfActors.isEmpty()) {
            System.out.println("В спектакле актеров нет");

        } else {
            for (Actor actor : listOfActors) {
                System.out.println(actor);

            }

        }
    }

    public void addActor(Actor actor) {
        listOfActors.add(actor);
    }

    public void replaceActor(Actor oldActor, Actor newActor) {
        int index = listOfActors.indexOf(oldActor);
        if (index != -1) {
            listOfActors.set(index, newActor);
        } else {
            System.out.println("Актёр " + oldActor + " не найден в спектакле.");
        }
    }

}
