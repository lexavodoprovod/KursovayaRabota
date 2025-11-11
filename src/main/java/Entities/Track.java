package Entities;

public class Track {
    private String name;
    private String author;
    private Genre genre;

    public Track(String name, String author, Genre genre) {
        this.name = name;
        this.author = author;
        this.genre = genre;
    }

    public String getName() {
        return name;
    }

    public String getGenre(){
        String genre1 = String.valueOf(genre);
        return genre1;
    }



    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }

    @Override
    public String toString() {
        return "\nТрек: "+ name+"\n"+
                "Исполнитель: "+ author+"\n"+
                "Жанр: " + getGenre()+"\n";
    }
}
