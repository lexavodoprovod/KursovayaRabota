package Entities;

public enum Genre {
    POP("Поп"),
    ROCK("Рок"),
    HIPHOP("Хип хоп"),
    RAP("Рэп"),
    RANDB("R&B"),
    JAZZ("Джаз"),
    INSTRUMENTAL_MUSIC("Инструментальная музыка"),
    ELECTRO("Электро"),
    ZERO("Нет жанра");
    private  final String genre;
    private Genre(String genre){
        this.genre = genre;
    }

    @Override
    public String toString() {
        return genre;
    }
}
