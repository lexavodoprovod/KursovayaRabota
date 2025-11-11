package Services;

import Entities.Genre;
import Exceptions.NullException;

public class ChooseGenre {

     public static Genre Genre(String genre) throws NullException {
        if(genre == null){
            throw new NullException();
        }
        switch (genre.trim().toLowerCase()) {
            case "поп": {
                return Genre.POP;
            }
            case "рок": {
                return Genre.ROCK;
            }
            case "хипхоп": {
                return Genre.HIPHOP;
            }
            case "рэп": {
                return Genre.RAP;
            }
            case "r&b": {
                return Genre.RANDB;
            }
            case "джаз": {
                return Genre.JAZZ;
            }
            case "инструментальная музыка": {
                return Genre.INSTRUMENTAL_MUSIC;
            }
            case "электро": {
                return Genre.ELECTRO;
            }
            default:{
                throw new NullException();
            }
        }
    }
}
