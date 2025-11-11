package MethodsTests;

import DAO.Interfaces.TrackDAO;
import Services.AddPlaylist;
import Exceptions.NullException;
import Exceptions.UnexpectedNumberException;
import Exceptions.WrongTableNameException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.HashSet;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AddPlaylistTest {

    private TrackDAO mockDao;

    @BeforeEach
    void setUp(){
        mockDao = mock(TrackDAO.class);
    }

    @Test
    void add_Playlist_Success_With_One_Track() throws NullException, WrongTableNameException, UnexpectedNumberException {
        String input = "TestPlaylist\nTest track\nTest author\n0\n";
        InputStream in =  new ByteArrayInputStream(input.getBytes());

        System.setIn(in);
        AddPlaylist.setScanner(new Scanner(in));

        AddPlaylist.addPlaylist(mockDao);

       verify(mockDao, times(1)).createPlaylist(eq("TestPlaylist"), any(HashSet.class));
    }

    @Test
    void add_Playlist_Success_With_Two_Tracks() throws NullException, WrongTableNameException, UnexpectedNumberException {
        String input = "TestPlaylist\nTest track\nTest author\n1\nTest track1\nTest author1\n0\n";
        InputStream in =  new ByteArrayInputStream(input.getBytes());

        System.setIn(in);
        AddPlaylist.setScanner(new Scanner(in));

        AddPlaylist.addPlaylist(mockDao);

        verify(mockDao, times(1)).createPlaylist(eq("TestPlaylist"), any(HashSet.class));
    }

    @Test
    void add_Playlist_Must_Throw_WrongTableNameException() throws NullException, WrongTableNameException, UnexpectedNumberException{
        String[] wrongInputs = {"Мой плейлист","My playlist", "Myplaylist&"};

        for(String input: wrongInputs){
            InputStream in =  new ByteArrayInputStream(input.getBytes());

            System.setIn(in);
            AddPlaylist.setScanner(new Scanner(in));

            assertThrows(WrongTableNameException.class, ()-> AddPlaylist.addPlaylist(mockDao));
        }

    }
    @Test
    void playlist_With_Name_NullException() throws NullException, WrongTableNameException, UnexpectedNumberException{
        String input = "TestPlaylist\n \n";
        InputStream in =  new ByteArrayInputStream(input.getBytes());

        System.setIn(in);
        AddPlaylist.setScanner(new Scanner(in));

        assertThrows(NullException.class, ()->AddPlaylist.addPlaylist(mockDao) );
    }

    @Test
    void playlist_With_Author_NullException() throws NullException, WrongTableNameException, UnexpectedNumberException{
        String input = "TestPlaylist\nTest track\n \n";
        InputStream in =  new ByteArrayInputStream(input.getBytes());

        System.setIn(in);
        AddPlaylist.setScanner(new Scanner(in));

        assertThrows(NullException.class, ()->AddPlaylist.addPlaylist(mockDao) );
    }

    @Test
    void playlist_With_Number_UnexpectedNumberException() throws NullException, WrongTableNameException, UnexpectedNumberException{
        String[] wrongInputs = {"TestPlaylist\nTest track\nTest author\n3\n"};

        for(String input : wrongInputs){
            InputStream in =  new ByteArrayInputStream(input.getBytes());

            System.setIn(in);
            AddPlaylist.setScanner(new Scanner(in));

            assertThrows(UnexpectedNumberException.class, ()->AddPlaylist.addPlaylist(mockDao) );
        }

    }



}
