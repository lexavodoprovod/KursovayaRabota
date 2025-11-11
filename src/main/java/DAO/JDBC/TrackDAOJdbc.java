package DAO.JDBC;

import Entities.Track;
import DAO.Interfaces.TrackDAO;

import java.sql.*;
import java.util.HashSet;

public class TrackDAOJdbc implements TrackDAO {
    private Connection connection;

    public TrackDAOJdbc(Connection connection){
        this.connection = connection;
    }


    @Override
    public void create(Track track) {
        try(
                PreparedStatement statement1 = connection.prepareStatement("SELECT 1 FROM tracks WHERE name = ? AND author = ? LIMIT 1");
                PreparedStatement statement2 = connection.prepareStatement("INSERT Into tracks (name, author, genre) VALUES (?,?,?)")
        ){
            statement1.setString(1, track.getName());
            statement1.setString(2, track.getAuthor());
           try(ResultSet rs = statement1.executeQuery()){
               if(!rs.next()){
                   statement2.setString(1, track.getName());
                   statement2.setString(2, track.getAuthor());
                   statement2.setString(3, track.getGenre());
                   statement2.execute();
                   System.out.println("Трек "+"\""+ track.getName()+" - "+track.getAuthor()+"\"" + " успешно добавлен");
               }else{
                   System.out.println("Такой трек уже существует!");
               }
           }
        } catch (SQLException e) {
            System.out.println(e.getMessage());;
        }
    }

    @Override
    public void allTracks() {
        int i = 0;
        try(PreparedStatement statement = connection.prepareStatement("SELECT * FROM all_tracks.tracks");
            ResultSet rs = statement.executeQuery();
        ){
            while(rs.next()){
                i++;
                String name = rs.getString("name");
                String author = rs.getString("author");
                String genre = rs.getString("genre");
                System.out.println(
                                "-----------------------------" +"\n"+
                                "Трек: "+ name+"\n"+
                                "Исполнитель: "+ author+"\n"+
                                "Жанр: " + genre+"\n"
                );
            }
            System.out.println("Всего треков: "+ i);
        }catch(SQLException e){
            System.out.println(e.getMessage());;
        }
    }

    @Override
    public void deleteTrack(Track track) {
        try(
                PreparedStatement statement1 = connection.prepareStatement("SELECT 1 FROM tracks WHERE name = ? AND author = ? LIMIT 1");
                PreparedStatement statement2 = connection.prepareStatement("DELETE FROM all_tracks.tracks where name = ? and author = ?")
        ){
            statement1.setString(1, track.getName());
            statement1.setString(2, track.getAuthor());
            try(ResultSet rs = statement1.executeQuery()){
                if(rs.next()){
                    statement2.setString(1, track.getName());
                    statement2.setString(2, track.getAuthor());
                    statement2.execute();
                    System.out.println("Трек "+"\""+ track.getName()+" - "+track.getAuthor()+"\"" +" успешно удален");
                }else{
                    System.out.println("Трека "+"\""+ track.getName()+" - "+track.getAuthor()+"\"" +" не существует!!");
                }
            }
        }catch(SQLException e){
            System.out.println(e.getMessage());;
        }
    }

    @Override
    public void createPlaylist(String playlist, HashSet<Track> tracks) {
        String sqlFirst = "CREATE TABLE IF NOT EXISTS " + playlist + " (" +
                "id INT PRIMARY KEY AUTO_INCREMENT, " +
                "name VARCHAR(45), " +
                "author VARCHAR(45)" +
                ")";

        try(Statement stm = connection.createStatement();){
            stm.execute(sqlFirst);
            try(
                    PreparedStatement insertStatement = connection.prepareStatement("INSERT Into "+playlist+" (name, author) VALUES (?,?)");
                    PreparedStatement checkStatement = connection.prepareStatement("SELECT 1 FROM tracks WHERE name = ? AND author = ? LIMIT 1");
                    PreparedStatement checkForTracks = connection.prepareStatement("SELECT 1 FROM "+playlist+" LIMIT 1");
                    PreparedStatement dropStatement = connection.prepareStatement("Drop table " + playlist);
            ) {

                for(Track track: tracks){
                    checkStatement.setString(1, track.getName());
                    checkStatement.setString(2, track.getAuthor());
                    try(ResultSet rs = checkStatement.executeQuery()){
                        if(rs.next()){
                            insertStatement.setString(1, track.getName());
                            insertStatement.setString(2, track.getAuthor());
                            insertStatement.executeUpdate();
                        }else{
                            System.out.println("Трека "+"\""+ track.getName()+" - "+track.getAuthor()+"\"" +" не существует!!");
                        }
                    }
                }

                try(ResultSet rsForTracks = checkForTracks.executeQuery()){
                    if(rsForTracks.next()){
                        System.out.println("Плейлист "+playlist+" успешно сохранен!");
                    }else{
                        dropStatement.executeUpdate();
                        System.out.println("Плейлист "+playlist+" не сохранен так как вы не добавили ни одного трека!");
                    }

                }
            }
        }catch (SQLException e){
            System.out.println(e.getMessage());;
        }
    }

    @Override
    public void allPlaylists(){

        System.out.println("Все плейлисты:\n ");
        try(PreparedStatement firstStatement = connection.prepareStatement(
                "SELECT table_name FROM information_schema.tables WHERE table_schema = ? AND table_name != ?")
        ){
            firstStatement.setString(1, "all_tracks");
            firstStatement.setString(2, "tracks");
            try(ResultSet rs = firstStatement.executeQuery()){
                while(rs.next()){
                    int i = 0;
                    String tableName = rs.getString("table_name");
                    System.out.println(tableName+":");
                    try(
                            PreparedStatement secondStatement = connection.prepareStatement("SELECT * FROM all_tracks."+ tableName);
                            ResultSet rs2 = secondStatement.executeQuery()
                    ){
                        while(rs2.next()){
                            i++;
                            String name = rs2.getString("name");
                            String author = rs2.getString("author");
                            System.out.println(
                                    "-----------------------------" +"\n"+
                                            "Трек: "+ name+"\n"+
                                            "Исполнитель: "+ author+"\n"
                            );
                        }System.out.println("Всего треков в \""+tableName+"\": "+ i+"\n");

                    }
                }
            }

        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void byGenre(String genre) {
        try(PreparedStatement statement = connection.prepareStatement("SELECT * FROM all_tracks.tracks where genre = ?")){
            statement.setString(1, genre);
            try(ResultSet rs = statement.executeQuery()){
                boolean found = false;
                while(rs.next()){
                    found = true;
                    String name = rs.getString("name");
                        String author = rs.getString("author");
                        System.out.println(
                                "-----------------------------" +"\n"+
                                        "Трек: "+ name+"\n"+
                                        "Исполнитель: "+ author+"\n"+
                                        "Жанр: " + genre+"\n"
                        );

                }
                if(!found){
                    System.out.println("По жанру \"" + genre + "\" ничего не найдено");
                }

            }
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }

    }
}
