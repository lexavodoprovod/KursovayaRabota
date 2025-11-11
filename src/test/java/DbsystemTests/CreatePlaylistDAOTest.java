package DbsystemTests;

import DAO.JDBC.TrackDAOJdbc;
import Entities.Genre;
import Entities.Track;
import DAO.Interfaces.TrackDAO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.sql.*;
import java.util.HashSet;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.startsWith;
import static org.mockito.Mockito.*;

class CreatePlaylistDAOTest {
    private Connection mockConnection;
    private Statement mockStatement;
    private PreparedStatement mockInsert ;
    private PreparedStatement mockCheckTrackExists;
    private PreparedStatement mockCheckForTracks ;
    private PreparedStatement mockDropTable ;
    private ResultSet mockTrackExistsResult ;
    private ResultSet mockTracksInPlaylistResult ;

    @BeforeEach
    void setUp(){
        mockConnection = mock(Connection.class);
        mockStatement = mock(Statement.class);
        mockInsert = mock(PreparedStatement.class);
        mockCheckTrackExists = mock(PreparedStatement.class);
        mockCheckForTracks = mock(PreparedStatement.class);
        mockDropTable = mock(PreparedStatement.class);
        mockTrackExistsResult = mock(ResultSet.class);
        mockTracksInPlaylistResult = mock(ResultSet.class);
    }

    @Test
    void create_Playlist_In_DB_Success() throws SQLException {

        when(mockConnection.createStatement()).thenReturn(mockStatement);
        when(mockConnection.prepareStatement(startsWith("INSERT"))).thenReturn(mockInsert);
        when(mockConnection.prepareStatement(startsWith("SELECT 1 FROM tracks"))).thenReturn(mockCheckTrackExists);
        when(mockConnection.prepareStatement(startsWith("SELECT 1 FROM"))).thenReturn(mockCheckForTracks);
        when(mockConnection.prepareStatement(startsWith("Drop"))).thenReturn(mockDropTable);

        // Трек существует в таблице tracks
        when(mockCheckTrackExists.executeQuery()).thenReturn(mockTrackExistsResult);
        when(mockTrackExistsResult.next()).thenReturn(true); // Трек найден

        // После вставки в плейлист — плейлист содержит треки
        when(mockCheckForTracks.executeQuery()).thenReturn(mockTracksInPlaylistResult);
        when(mockTracksInPlaylistResult.next()).thenReturn(true); // Плейлист не пуст

        // Создаём DAO и вызываем метод
        TrackDAO dao = new TrackDAOJdbc(mockConnection);
        HashSet<Track> tracks = new HashSet<>();
        tracks.add(new Track("Song1", "Author1", Genre.ZERO));

        // Перехватываем System.out
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        PrintStream original = System.out;
        System.setOut(new PrintStream(out));

        dao.createPlaylist("TestPlaylist", tracks);

        // Проверка: была ли попытка вставки
        verify(mockInsert).executeUpdate();
        verify(mockDropTable, never()).executeUpdate(); // таблица НЕ удаляется

        // Проверка вывода
        String output = out.toString();
        assertTrue(output.contains("Плейлист TestPlaylist успешно сохранен!"));

        System.setOut(original); // вернуть stdout

    }
    @Test
    void delete_Playlist_In_DB_Success() throws SQLException {

        when(mockConnection.createStatement()).thenReturn(mockStatement);
        when(mockConnection.prepareStatement(startsWith("INSERT"))).thenReturn(mockInsert);
        when(mockConnection.prepareStatement(startsWith("SELECT 1 FROM tracks"))).thenReturn(mockCheckTrackExists);
        when(mockConnection.prepareStatement(startsWith("SELECT 1 FROM"))).thenReturn(mockCheckForTracks);
        when(mockConnection.prepareStatement(startsWith("Drop"))).thenReturn(mockDropTable);

        // Трек существует в таблице tracks
        when(mockCheckTrackExists.executeQuery()).thenReturn(mockTrackExistsResult);
        when(mockTrackExistsResult.next()).thenReturn(false); // Трек найден

        // После вставки в плейлист — плейлист содержит треки
        when(mockCheckForTracks.executeQuery()).thenReturn(mockTracksInPlaylistResult);
        when(mockTracksInPlaylistResult.next()).thenReturn(false); // Плейлист не пуст

        // Создаём DAO и вызываем метод
        TrackDAO dao = new TrackDAOJdbc(mockConnection);
        HashSet<Track> tracks = new HashSet<>();
        tracks.add(new Track("Song1", "Author1", Genre.ZERO));

        // Перехватываем System.out
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        PrintStream original = System.out;
        System.setOut(new PrintStream(out));

        dao.createPlaylist("TestPlaylist", tracks);

        // Проверка: была ли попытка вставки
        verify(mockInsert, never()).executeUpdate();
        verify(mockDropTable).executeUpdate(); // удаляется

        // Проверка вывода
        String output = out.toString();
        assertTrue(output.contains("не сохранен так как вы не добавили ни одного трека!"));

        System.setOut(original); // вернуть stdout

    }

}