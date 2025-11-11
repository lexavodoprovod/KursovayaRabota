package Services;

import Entities.Genre;
import Entities.Track;
import DAO.Interfaces.TrackDAO;
import Exceptions.NullException;

import java.util.Scanner;

public class DeleteTrack {
    private static Scanner sc = new Scanner(System.in);
    private TrackDAO dao;

    public static void setScanner(Scanner scanner) {
        sc = scanner;
    }

    public static void deleteTrack(TrackDAO dao) throws NullException{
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
        dao.deleteTrack(new Track(name, author, Genre.ZERO));
    }
}
