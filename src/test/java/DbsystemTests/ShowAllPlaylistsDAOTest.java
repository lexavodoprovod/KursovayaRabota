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

class ShowAllPlaylistsDAOTest{
      private Connection mockConnection;
      private PreparedStatement mockSchemaStatement;
      private PreparedStatement mockPlaylistStatement;
      private ResultSet mockSchemaResult;
      private ResultSet mockPlaylistResult;

      @BeforeEach
      void setUp(){
          mockConnection = mock(Connection.class);
          mockSchemaStatement = mock(PreparedStatement.class);
          mockPlaylistStatement = mock(PreparedStatement.class);
          mockSchemaResult = mock(ResultSet.class);
          mockPlaylistResult = mock(ResultSet.class);
      }

      @Test
    void Show_All_Playlists_With_All_Tracks_Success () throws SQLException {
          when(mockConnection.prepareStatement(
                  startsWith("SELECT table_name FROM information_schema.tables"))).thenReturn(mockSchemaStatement);
          when(mockSchemaStatement.executeQuery()).thenReturn(mockSchemaResult);
          when(mockSchemaResult.next()).thenReturn(true, false); // Только один плейлист
          when(mockSchemaResult.getString("table_name")).thenReturn("playlist1");

          // Возвращаем из второго запроса трек
          when(mockConnection.prepareStatement("SELECT * FROM all_tracks.playlist1")).thenReturn(mockPlaylistStatement);
          when(mockPlaylistStatement.executeQuery()).thenReturn(mockPlaylistResult);
          when(mockPlaylistResult.next()).thenReturn(true, false);
          when(mockPlaylistResult.getString("name")).thenReturn("Song A");
          when(mockPlaylistResult.getString("author")).thenReturn("Author A");

          // Создание DAO, где есть этот метод
          TrackDAO dao = new TrackDAOJdbc(mockConnection);

          // Перехват System.out
          ByteArrayOutputStream out = new ByteArrayOutputStream();
          PrintStream originalOut = System.out;
          System.setOut(new PrintStream(out));

          dao.allPlaylists();

          // Возврат stdout
          System.setOut(originalOut);

          // Проверка вывода
          String output = out.toString();
          assertTrue(output.contains("playlist1:"));
          assertTrue(output.contains("Трек: Song A"));
          assertTrue(output.contains("Исполнитель: Author A"));
          assertTrue(output.contains("Всего треков в \"playlist1\": 1"));
      }



}