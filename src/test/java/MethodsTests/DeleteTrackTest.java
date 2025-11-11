package MethodsTests;

import Entities.Track;
import DAO.Interfaces.TrackDAO;
import Services.DeleteTrack;
import Exceptions.NullException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.matches;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

class DeleteTrackTest {

    private TrackDAO mockDao;

    @BeforeEach
    void setUp(){
        mockDao = mock(TrackDAO.class);
    }

    @Test
    void Delete_Track_Success() throws NullException {
        String input = "Test track\nTest author";
        InputStream in = new ByteArrayInputStream(input.getBytes());

        //Позволяет эмулировать ввод пользователя.
        System.setIn(in);
        DeleteTrack.setScanner(new Scanner(in));

        DeleteTrack.deleteTrack(mockDao);


        ArgumentCaptor<Track> trackCaptor = ArgumentCaptor.forClass(Track.class);
        verify(mockDao).deleteTrack(trackCaptor.capture());

        Track result = trackCaptor.getValue();

        assertEquals("Test track", result.getName());
        assertEquals("Test author", result.getAuthor());
    }

    @Test
    void delete_With_Wrong_Name_With_NullException() throws NullException{
        String input = " \nTest author";
        InputStream in =  new ByteArrayInputStream(input.getBytes());

        System.setIn(in);
        DeleteTrack.setScanner(new Scanner(in));

        assertThrows(NullException.class, ()->DeleteTrack.deleteTrack(mockDao) );
    }

    @Test
    void delete_With_Wrong_Author_With_NullException() throws NullException{
        String input = "Test Author\n ";
        InputStream in =  new ByteArrayInputStream(input.getBytes());

        System.setIn(in);
        DeleteTrack.setScanner(new Scanner(in));

        assertThrows(NullException.class, ()->DeleteTrack.deleteTrack(mockDao) );
    }

}