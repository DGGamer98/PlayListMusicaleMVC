/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.playlistmusicale.VIEW;

import com.mycompany.playlistmusicale.MODEL.Canzone;
import com.mycompany.playlistmusicale.MODEL.Playlist;

/**
 *
 * @author david
 */
public class PlayListView {
    public void mostraCanzoni(Playlist p) {
        for (Canzone c : p.getCanzoni()) {
            System.out.println(c);
        }
    }
}
