package MethodsTests;

import Entities.Genre;
import Services.ChooseGenre;
import Exceptions.NullException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ChooseGenreTest {

    @Test
    void Create_Genre_With_NullException() throws NullException {
        String genre = null;

        assertThrows(NullException.class, () -> ChooseGenre.Genre(genre));
    }

    @Test
    void If_Something_Except_Genre_And_Null(){
        String genre = "Машина";

        assertThrows(NullException.class, ()-> ChooseGenre.Genre(genre));
    }

    @Test
    void Create_Genre_Pop_Must_Return_Pop() throws NullException {
        String genreInputHight ="Поп";
        String genreInputLow ="поп";
        String genreInputAllHight ="ПОП";

        Genre genre1 = ChooseGenre.Genre(genreInputHight);
        Genre genre2 = ChooseGenre.Genre(genreInputLow);
        Genre genre3 = ChooseGenre.Genre(genreInputAllHight);

        assertEquals(Genre.POP, genre1);
        assertEquals(Genre.POP, genre2);
        assertEquals(Genre.POP, genre3);

    }

    @Test
    void Create_Genre_Rock_Must_Return_Rock() throws NullException {
        String genreInputHight ="Рок";
        String genreInputLow ="рок";
        String genreInputAllHight ="РОК";

        Genre genre1 = ChooseGenre.Genre(genreInputHight);
        Genre genre2 = ChooseGenre.Genre(genreInputLow);
        Genre genre3 = ChooseGenre.Genre(genreInputAllHight);

        assertEquals(Genre.ROCK, genre1);
        assertEquals(Genre.ROCK, genre2);
        assertEquals(Genre.ROCK, genre3);

    }

    @Test
    void Create_Genre_HIPHOP_Must_Return_HIPHOP() throws NullException {
        String genreInputHight ="Хипхоп";
        String genreInputLow ="хипхоп";
        String genreInputAllHight ="ХИПХОП";

        Genre genre1 = ChooseGenre.Genre(genreInputHight);
        Genre genre2 = ChooseGenre.Genre(genreInputLow);
        Genre genre3 = ChooseGenre.Genre(genreInputAllHight);

        assertEquals(Genre.HIPHOP, genre1);
        assertEquals(Genre.HIPHOP, genre2);
        assertEquals(Genre.HIPHOP, genre3);

    }

    @Test
    void Create_Genre_Rap_Must_Return_Rap() throws NullException {
        String genreInputHight ="Рэп";
        String genreInputLow ="рэп";
        String genreInputAllHight ="РЭП";

        Genre genre1 = ChooseGenre.Genre(genreInputHight);
        Genre genre2 = ChooseGenre.Genre(genreInputLow);
        Genre genre3 = ChooseGenre.Genre(genreInputAllHight);

        assertEquals(Genre.RAP, genre1);
        assertEquals(Genre.RAP, genre2);
        assertEquals(Genre.RAP, genre3);

    }

    @Test
    void Create_Genre_RandB_Must_Return_RandB() throws NullException {
        String genreInputHight ="R&b";
        String genreInputLow ="r&b";
        String genreInputAllHight ="R&B";

        Genre genre1 = ChooseGenre.Genre(genreInputHight);
        Genre genre2 = ChooseGenre.Genre(genreInputLow);
        Genre genre3 = ChooseGenre.Genre(genreInputAllHight);

        assertEquals(Genre.RANDB, genre1);
        assertEquals(Genre.RANDB, genre2);
        assertEquals(Genre.RANDB, genre3);

    }

    @Test
    void Create_Genre_Jaz_Must_Return_Jaz() throws NullException {
        String genreInputHight ="Джаз";
        String genreInputLow ="джаз";
        String genreInputAllHight ="ДЖАЗ";

        Genre genre1 = ChooseGenre.Genre(genreInputHight);
        Genre genre2 = ChooseGenre.Genre(genreInputLow);
        Genre genre3 = ChooseGenre.Genre(genreInputAllHight);

        assertEquals(Genre.JAZZ, genre1);
        assertEquals(Genre.JAZZ, genre2);
        assertEquals(Genre.JAZZ, genre3);

    }

    @Test
    void Create_Genre_Istrumental_Must_Return_Instrumental() throws NullException {
        String genreInputHight ="Инструментальная музыка";
        String genreInputLow ="инструментальная музыка";
        String genreInputAllHight ="ИНСТРУМЕНТАЛЬНАЯ МУЗЫКА";

        Genre genre1 = ChooseGenre.Genre(genreInputHight);
        Genre genre2 = ChooseGenre.Genre(genreInputLow);
        Genre genre3 = ChooseGenre.Genre(genreInputAllHight);

        assertEquals(Genre.INSTRUMENTAL_MUSIC, genre1);
        assertEquals(Genre.INSTRUMENTAL_MUSIC, genre2);
        assertEquals(Genre.INSTRUMENTAL_MUSIC, genre3);

    }

    @Test
    void Create_Genre_Electro_Must_Return_Electro() throws NullException {
        String genreInputHight ="Электро";
        String genreInputLow ="электро";
        String genreInputAllHight ="ЭЛЕКТРО";

        Genre genre1 = ChooseGenre.Genre(genreInputHight);
        Genre genre2 = ChooseGenre.Genre(genreInputLow);
        Genre genre3 = ChooseGenre.Genre(genreInputAllHight);

        assertEquals(Genre.ELECTRO, genre1);
        assertEquals(Genre.ELECTRO, genre2);
        assertEquals(Genre.ELECTRO, genre3);

    }

}