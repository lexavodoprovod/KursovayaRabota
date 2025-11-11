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

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.startsWith;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class AllTrackasDAOTest {
    private Connection mockConnection;
    private PreparedStatement mockSelect;
    private ResultSet mockResultSet;

    @BeforeEach
    void setUp(){
        mockConnection = mock(Connection.class);
        mockSelect = mock(PreparedStatement.class);
        mockResultSet = mock(ResultSet.class);
    }

    @Test
    void all_Tracks_In_DB_Success() throws SQLException {
        when(mockConnection.prepareStatement(startsWith("SELECT"))).thenReturn(mockSelect);
        when(mockSelect.executeQuery()).thenReturn(mockResultSet);

        when(mockResultSet.next()).thenReturn(true,true, false);
        when(mockResultSet.getString("name")).thenReturn("Track1", "Track2");
        when(mockResultSet.getString("author")).thenReturn("Author1", "Author2");
        when(mockResultSet.getString("genre")).thenReturn("Pop", "Rock");

        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outContent));

        TrackDAO dao = new TrackDAOJdbc(mockConnection);
        dao.allTracks();

        String output = outContent.toString();
        assertTrue(output.contains("Трек: Track1"));
        assertTrue(output.contains("Исполнитель: Author1"));
        assertTrue(output.contains("Жанр: Pop"));
        assertTrue(output.contains("Трек: Track2"));
        assertTrue(output.contains("Всего треков: 2"));
        System.setOut(originalOut);

    }

}