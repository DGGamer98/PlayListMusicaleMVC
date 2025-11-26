/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.playlistmusicale;

import com.mycompany.playlistmusicale.Controller.PlayListController;
import com.mycompany.playlistmusicale.MODEL.Playlist;
import com.mycompany.playlistmusicale.VIEW.PlayListView;

/**
 *
 * @author david
 */
public class PlayListMusicale {

    public static void main(String[] args) {
        System.out.println("Hello World!");

        Playlist play = new Playlist();
        PlayListView view = new PlayListView();
        
        PlayListController controller = new PlayListController(play, view);

        controller.addSongToPlaylist("animals", "Martin Garrix", 10);
        controller.addSongToPlaylist("Master of Pupets", "Metallica", 15);

        view.mostraCanzoni(play);

    }
}
