package DbsystemTests;

import DAO.JDBC.TrackDAOJdbc;
import Entities.Genre;
import Entities.Track;
import DAO.Interfaces.TrackDAO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import static org.mockito.ArgumentMatchers.startsWith;
import static org.mockito.Mockito.*;

class AddTrackDAOTest {
    private Connection mockConnection;
    private PreparedStatement mockSelect;
    private PreparedStatement mockInsert;
    private ResultSet mockResultSet;

    @BeforeEach
    void setUp(){
        mockConnection = mock(Connection.class);
        mockSelect = mock(PreparedStatement.class);
        mockInsert = mock(PreparedStatement.class);
        mockResultSet = mock(ResultSet.class);
    }

    @Test
    void add_Track_In_DB_System_Success() throws SQLException {
        when(mockConnection.prepareStatement(startsWith("SELECT"))).thenReturn(mockSelect);
        when(mockConnection.prepareStatement(startsWith("INSERT"))).thenReturn(mockInsert);
        when(mockSelect.executeQuery()).thenReturn(mockResultSet);
        when(mockResultSet.next()).thenReturn(false);
        TrackDAO dao = new TrackDAOJdbc(mockConnection);
        Track track = new Track("around", "Хико", Genre.RAP);

        dao.create(track);

        verify(mockInsert).setString(1, track.getName());
        verify(mockInsert).setString(2, track.getAuthor());
        verify(mockInsert).setString(3, track.getGenre());
    }

    @Test
    void add_Track_In_DB_System_That_We_Already_Have() throws SQLException {
        when(mockConnection.prepareStatement(startsWith("SELECT"))).thenReturn(mockSelect);
        when(mockConnection.prepareStatement(startsWith("INSERT"))).thenReturn(mockInsert);
        when(mockSelect.executeQuery()).thenReturn(mockResultSet);
        when(mockResultSet.next()).thenReturn(true);
        TrackDAO dao = new TrackDAOJdbc(mockConnection);
        Track track = new Track("around", "Хико", Genre.RAP);

        dao.create(track);

        verify(mockInsert, never()).execute();

    }

}