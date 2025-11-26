/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.playlistmusicale.MODEL;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author david
 */
public class Playlist {
    private String nomePlaylist;
    private List<Canzone> canzoni;

    
    public Playlist() {
        this.canzoni  = new ArrayList<>();
    }
    
    
    public String getNomePlaylist() {
        return nomePlaylist;
    }

    public void setNomePlaylist(String nomePlaylist) {
        this.nomePlaylist = nomePlaylist;
    }

    public List<Canzone> getCanzoni() {
        return canzoni;
    }

    public void setCanzoni(List<Canzone> canzoni) {
        this.canzoni = canzoni;
    }
    
    
    public void addCanzone(Canzone c) {
        this.canzoni.add(c);
        System.out.println("Brano aggiunto alla PlayList");
    }
    
    
    public void removCanzone(String canzone) {
        for (int i = 0; i < canzoni.size(); i++) {
            if(canzone.equals(canzoni.get(i))) {
                canzoni.remove(i);
                System.out.println("Brano rimosso dalla PlayList");
            }
        }
        
        System.out.println("Brano non trovato ");
    }
    
    
    
    
    
}
