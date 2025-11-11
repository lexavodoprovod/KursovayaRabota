package menu;

import DAO.Interfaces.TrackDAO;
import Exceptions.NullException;
import Exceptions.UnexpectedNumberException;
import Exceptions.WrongTableNameException;
import Services.AddPlaylist;
import Services.AddTrack;
import Services.DeleteTrack;
import Services.OutputTracksByGenre;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Menu {
        public static void menu(TrackDAO dao){
            System.out.println("--Menu--");
            System.out.println("1. Добавить трек");
            System.out.println("2. Просмотреть все треки");
            System.out.println("3. Удалить трек");
            System.out.println("4. Создать плейлист");
            System.out.println("5. Просмотреть плейлисты");
            System.out.println("6. Вывести треки по жанру");
            System.out.println("7. Выход из музыкально плеера");

            Scanner sc = new Scanner(System.in);
            String number = sc.nextLine();

            try{
                switch(number){
                    case "1":{
                        AddTrack.addtrack(dao);
                        menu(dao);
                        break;
                    }
                    case "2":{
                        dao.allTracks();
                        menu(dao);
                        break;
                    }
                    case "3":{
                        DeleteTrack.deleteTrack(dao);
                        menu(dao);
                        break;
                    }
                    case "4":{
                        AddPlaylist.addPlaylist(dao);
                        menu(dao);
                        break;
                    }
                    case "5":{
                        dao.allPlaylists();
                        menu(dao);
                        break;
                    }
                    case "6":{
                        OutputTracksByGenre.output(dao);
                        menu(dao);
                        break;
                    }
                    case "7":{
                        System.out.println("Вы вышли из музыкального плеера");
                        System.exit(0);
                        break;
                    }
                    default:
                        throw new UnexpectedNumberException();
                }
            }catch (InputMismatchException | NullException  | UnexpectedNumberException |
                    WrongTableNameException e){
                System.err.println(e.getMessage());
                menu(dao);
            }
        }
}
