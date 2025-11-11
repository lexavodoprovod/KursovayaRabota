package Services;

import Entities.Genre;
import Entities.Track;
import DAO.Interfaces.TrackDAO;
import Exceptions.NullException;
import Exceptions.UnexpectedNumberException;
import Exceptions.WrongTableNameException;

import java.util.HashSet;
import java.util.Scanner;

public class AddPlaylist {
    private static Scanner sc = new Scanner(System.in);

    public static void setScanner(Scanner scanner) {
        sc = scanner;
    }

    public static void addPlaylist(TrackDAO dao) throws NullException, UnexpectedNumberException, WrongTableNameException{
        String playlist;
        HashSet<Track> tracks = new HashSet<>();
        boolean end = false;


        System.out.println("Введите название плейлиста: ");
        playlist = sc.nextLine();

        if((!playlist.matches("[a-zA-Z0-9_]+") || playlist.trim().isEmpty())){
            throw new WrongTableNameException();
        }


        while(end == false){
            System.out.println("Введите трек который хотите добавить");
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
            tracks.add(new Track(name ,author, Genre.ZERO));


            System.out.println("Нажмите \"1\" чтобы продолжить добавлять треки");
            System.out.println("Нажмите \"0\" чтобы закончить создание плейлиста");
            int i = sc.nextInt();
            sc.nextLine();
            if(i == 1){
                end = false;
            } else if (i == 0) {
                end = true;
            }else{
                throw new UnexpectedNumberException();
            }
        }
        dao.createPlaylist(playlist, tracks);
    }
}
