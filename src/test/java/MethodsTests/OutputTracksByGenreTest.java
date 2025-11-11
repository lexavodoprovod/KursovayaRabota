package MethodsTests;

import DAO.Interfaces.TrackDAO;
import Services.OutputTracksByGenre;
import Exceptions.NullException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

class OutputTracksByGenreTest {
    private TrackDAO mockDao;

    @BeforeEach
    void setUp(){
        mockDao = mock(TrackDAO.class);
    }

    @Test
    void output_By_Genre_Success() throws NullException {
        String input = "Рэп";
        InputStream in =  new ByteArrayInputStream(input.getBytes());

        System.setIn(in);
        OutputTracksByGenre.setScanner(new Scanner(in));
        OutputTracksByGenre.output(mockDao);

        verify(mockDao).byGenre("Рэп");
    }

    @Test
    void output_By_Genre_With_NullException() throws NullException {
        String input = "Что-то другое";
        InputStream in =  new ByteArrayInputStream(input.getBytes());

        System.setIn(in);
        OutputTracksByGenre.setScanner(new Scanner(in));

        assertThrows(NullException.class, ()-> OutputTracksByGenre.output(mockDao));
    }




}