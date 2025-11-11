package DbsystemTests;

import DAO.Interfaces.TrackDAO;
import DAO.JDBC.TrackDAOJdbc;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.startsWith;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class ByGenreTrackDAOTest {
    private Connection mockConnection;
    private PreparedStatement mockPreparedStatement;
    private ResultSet mockResultSet;

    @BeforeEach
    void setUp(){
        mockConnection = mock(Connection.class);
        mockPreparedStatement = mock(PreparedStatement.class);
        mockResultSet = mock(ResultSet.class);
    }

    @Test
    void all_Tracks_By_Genre_Success() throws SQLException {
        when(mockConnection.prepareStatement(startsWith("SELECT"))).thenReturn(mockPreparedStatement);
        when(mockPreparedStatement.executeQuery()).thenReturn(mockResultSet);
        when(mockResultSet.next()).thenReturn(true, false);
        when(mockResultSet.getString("name")).thenReturn("Track1");
        when(mockResultSet.getString("author")).thenReturn("Author1");

        TrackDAO dao = new TrackDAOJdbc(mockConnection);

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(out));

        dao.byGenre("рэп");

        System.setOut(originalOut);

        String output = out.toString();
        assertTrue(output.contains("Трек: Track1"));
        assertTrue(output.contains("Исполнитель: Author1"));
        assertTrue(output.contains("Жанр: рэп"));
    }

    @Test
    void Zero_Tracks_By_Genre() throws SQLException {
        when(mockConnection.prepareStatement(startsWith("SELECT"))).thenReturn(mockPreparedStatement);
        when(mockPreparedStatement.executeQuery()).thenReturn(mockResultSet);

        when(mockResultSet.next()).thenReturn(false);


        TrackDAO dao = new TrackDAOJdbc(mockConnection);

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(out));

        dao.byGenre("джаз");

        System.setOut(originalOut);

        String output = out.toString();
        assertTrue(output.contains("По жанру \"джаз\" ничего не найдено"));

    }


}