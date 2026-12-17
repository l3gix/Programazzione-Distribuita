/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package musiclibrary;

import java.util.ArrayList;
import javax.inject.Inject;

/**
 *
 * @author l3gix
 */
public class Library 
{
    
    @Inject
    ArrayList<Song> db;
    
      // Restituisce tutte le canzoni
    public synchronized ArrayList<Song> getAllSongs() {
        return new ArrayList<>(db);
    }

    // Aggiunge una canzone
    public synchronized boolean addSong(Song song) {

        if (song == null || findById(song.getId()) != null) {
            return false;
        }

        db.add(song);
        return true;
    }

    // Cerca una canzone tramite ID
    public synchronized Song findById(int id) {

        for (Song song : db) {

            if (song.getId() == id) {
                return song;
            }
        }

        return null;
    }

    // Cerca una canzone tramite titolo
    public synchronized ArrayList<Song> findByName(String name) {

        ArrayList<Song> result = new ArrayList<>();

        if (name == null) {
            return result;
        }

        for (Song song : db) {

            if (song.getTitle().equalsIgnoreCase(name)) {
                result.add(song);
            }
        }

        return result;
    }

    // Elimina una canzone tramite ID
    public synchronized boolean removeSong(int id) {

        Song song = findById(id);

        if (song != null) {
            db.remove(song);
            return true;
        }

        return false;
    }
}
