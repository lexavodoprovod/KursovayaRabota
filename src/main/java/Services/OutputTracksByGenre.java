package Services;

import Entities.Genre;
import DAO.Interfaces.TrackDAO;
import Exceptions.NullException;

import java.util.Scanner;

public class OutputTracksByGenre {
    private TrackDAO dao;
    private static Scanner sc = new Scanner(System.in);

    public static void setScanner(Scanner scanner) {
        sc = scanner;
    }

    public static void output(TrackDAO dao) throws NullException{
        System.out.println(
                "Предложенные жанры: \n"+
                        "Поп\nРок\nХип Хоп\nРэп\nR&B\nДжаз\nИнструментальная музыка\nЭлектро\n"
        );
        System.out.println("Введите жанр: ");
        String genreInput = sc.nextLine();
        Genre genre = ChooseGenre.Genre(genreInput);
        String genreOutput = String.valueOf(genre);
        dao.byGenre(genreOutput);
    }
}
