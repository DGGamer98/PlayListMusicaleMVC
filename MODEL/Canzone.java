/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.playlistmusicale.MODEL;

/**
 *
 * @author david
 */
//MODEL
public class Canzone {

    private String titolo;
    private String artista;
    private int durataInSecondi;

    public Canzone(String titolo, String artista, int durataInSecondi) {
        this.titolo = titolo;
        this.artista = artista;
        this.durataInSecondi = durataInSecondi;
    }

    public String getTitolo() {
        return titolo;
    }

    public void setTitolo(String titolo) {
        this.titolo = titolo;
    }

    public String getArtista() {
        return artista;
    }

    public void setArtista(String artista) {
        this.artista = artista;
    }

    public int getDurataInSecondi() {
        return durataInSecondi;
    }

    public void setDurataInSecondi(int durataInSecondi) {
        this.durataInSecondi = durataInSecondi;
    }

    @Override
    public String toString() {
        return "Canzone{"
                + "titolo=" + titolo
                + ", artista=" + artista
                + ", durataInSecondi=" + durataInSecondi
                + '}';
    }

}
