package Services;

import Entities.Genre;
import Entities.Track;
import DAO.Interfaces.TrackDAO;
import Exceptions.NullException;

import java.util.Scanner;



public class AddTrack {
    private TrackDAO dao;
    private static Scanner sc = new Scanner(System.in);

    public static void setScanner(Scanner scanner) {
        sc = scanner;
    }

    public static void addtrack(TrackDAO dao) throws NullException{
        System.out.println("Введите название трека: ");
        String name = sc.nextLine();
        if(name.trim().isEmpty()){
            throw new NullException();
        }
        System.out.println("Введите автора этого трека: ");
        String author = sc.nextLine();
        if(author.trim().isEmpty()){
            throw new NullException();
        }
        System.out.println(
                "Предложенные жанры: \n"+
                        "Поп\nРок\nХипхоп\nРэп\nR&B\nДжаз\nИнструментальная музыка\nЭлектро\n"
                );
        System.out.println("Выберите жанр этого трека: ");
        String genreInput = sc.nextLine();
        Genre genre = ChooseGenre.Genre(genreInput);
        dao.create(new Track(name, author, genre));
    }
}
