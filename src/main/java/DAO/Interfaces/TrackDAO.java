package DAO.Interfaces;

import Entities.Track;

import java.util.HashSet;

public interface TrackDAO{
    void create(Track track);
    void allTracks();
    void deleteTrack(Track   track);
    void createPlaylist(String playlist, HashSet<Track> tracks);
    void allPlaylists();
    void byGenre(String genre);
}
