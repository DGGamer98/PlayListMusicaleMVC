/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.playlistmusicale.Controller;

import com.mycompany.playlistmusicale.MODEL.Canzone;
import com.mycompany.playlistmusicale.MODEL.Playlist;
import com.mycompany.playlistmusicale.VIEW.PlayListView;

/**
 *
 * @author david
 */
public class PlayListController {

    private Playlist model;
    private PlayListView view;

    public PlayListController(Playlist model, PlayListView view) {
        this.model = model;
        this.view = view;
    }
    
    public void addSongToPlaylist(String titolo, String artista, int durataInSecondi) {
        Canzone c = new Canzone(titolo, artista, durataInSecondi);
        model.addCanzone(c);
    }
    
    public void removeCanzone(String titolo) {
        for (int i = 0; i < model.getCanzoni().size(); i++) {
            if(titolo.equals(model.getCanzoni().get(i))) {
                model.removCanzone(titolo);
            }
        }
        
    }

}
