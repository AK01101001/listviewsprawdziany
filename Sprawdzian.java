package com.example.kartak;

import java.util.Date;

public class Sprawdzian {
    public String przedmiot;
    /*public int day;
    public int month;
    public int year;*/
    Date date;
    public boolean napisany;

    /*public Sprawdzian(String przedmiot, int day, int month, int year) {
        this.przedmiot = przedmiot;
        this.day = day;
        this.month = month;
        this.year = year;
        this.napisany = false;
    }*/

    public Sprawdzian(String przedmiot, Date date) {
        this.przedmiot = przedmiot;
        this.date = date;
        this.napisany = false;
    }

    /*@Override
    public String toString() {
        return przedmiot + " " +
                " " + day +
                "/" + month +
                "/" + year + (napisany?" - napisany":"");
    }*/

    @Override
    public String toString() {
        return "Sprawdzian{" +
                "przedmiot='" + przedmiot + '\'' +
                ", date=" + date +
                ", napisany=" + napisany +
                '}';
    }
}
