package com.example.myapplication;

import java.sql.Struct;

public class Pytanie {
    private String trescPytania;
    private String[] odpowiedzi;
    private int indexPoprawnejOdpowiedzi; //odpowiedz a - 0
    private int indexUdzielonejOdpowiedzi;

    public Pytanie(String trescPytania, String odpa, String odpb, String odpc, String odpd, int indexPoprawnejOdpowiedzi) {
        this.trescPytania = trescPytania;
        odpowiedzi = new String[]{
                odpa, odpb, odpc, odpd
        };
        indexUdzielonejOdpowiedzi = -1;
        this.indexPoprawnejOdpowiedzi = indexPoprawnejOdpowiedzi;
    }

    public String getTrescPytania() {
        return trescPytania;
    }

    public void setTrescPytania(String trescPytania) {
        this.trescPytania = trescPytania;
    }

    public String[] getOdpowiedzi() {
        return odpowiedzi;
    }

    public void setOdpowiedzi(String[] odpowiedzi) {
        this.odpowiedzi = odpowiedzi;
    }

    public int getIndexPoprawnejOdpowiedzi() {
        return indexPoprawnejOdpowiedzi;
    }

    public void setIndexPoprawnejOdpowiedzi(int indexPoprawnejOdpowiedzi) {
        this.indexPoprawnejOdpowiedzi = indexPoprawnejOdpowiedzi;
    }

    public int getIndexUdzielonejOdpowiedzi() {
        return indexUdzielonejOdpowiedzi;
    }

    public void setIndexUdzielonejOdpowiedzi(int indexUdzielonejOdpowiedzi) {
        this.indexUdzielonejOdpowiedzi = indexUdzielonejOdpowiedzi;
    }
}
