/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package musiclibrary;

import javax.enterprise.inject.Produces;

import java.util.ArrayList;
/**
 *
 * @author l3gix
 */
public class SongProducer 
{
    @Produces
    public ArrayList<Song> createSongs() {

        ArrayList<Song> songs = new ArrayList<>();

        songs.add(new Song(1, "Imagine", "John Lennon"));
        songs.add(new Song(2, "Thriller", "Michael Jackson"));
        songs.add(new Song(3, "Yesterday", "The Beatles"));
        songs.add(new Song(4, "Bohemian Rhapsody", "Queen"));

        return songs;
    }
}
