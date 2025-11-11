package MethodsTests;
import Entities.Track;
import DAO.Interfaces.TrackDAO;
import Services.AddTrack;
import Exceptions.NullException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.assertEquals;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class AddTrackTest {

    private TrackDAO mockDao;

   @BeforeEach
   void setUp(){
       mockDao = mock(TrackDAO.class);
   }


    @Test
    void addTrack_Success() throws NullException {
        String input = "Test track\nTest author\nПоп\n";
        InputStream in =  new ByteArrayInputStream(input.getBytes());

        //Позволяет эмулировать ввод пользователя.
        System.setIn(in);
        AddTrack.setScanner(new Scanner(in));

        AddTrack.addtrack(mockDao);

        //ArgumentCaptor — это инструмент из библиотеки Mockito,
        //который позволяет «поймать» аргументы, с которыми был вызван метод у замоканного (поддельного) объекта.
        ArgumentCaptor<Track> trackCaptor = ArgumentCaptor.forClass(Track.class);
        verify(mockDao).create(trackCaptor.capture());

        Track result = trackCaptor.getValue();

        assertEquals("Test track", result.getName());
        assertEquals("Test author", result.getAuthor());
        assertEquals("Поп", result.getGenre());
    }

    @Test
    void addTrack_With_Wrong_Name_With_NullException() throws NullException{
        String input = " \nTest author\nПоп\n";
        InputStream in =  new ByteArrayInputStream(input.getBytes());


        System.setIn(in);
        AddTrack.setScanner(new Scanner(in));

        assertThrows(NullException.class, ()->AddTrack.addtrack(mockDao) );
    }

    @Test
    void addTrack_With_Wrong_Author_With_NullException() throws NullException{
        String input = "Test Author\n\nПоп\n";
        InputStream in =  new ByteArrayInputStream(input.getBytes());


        System.setIn(in);
        AddTrack.setScanner(new Scanner(in));

        assertThrows(NullException.class, ()->AddTrack.addtrack(mockDao) );
    }
}