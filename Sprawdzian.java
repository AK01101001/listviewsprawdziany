package com.example.kartak;

public class Sprawdzian {
    public String przedmiot;
    public int day;
    public int month;
    public int year;
    public boolean napisany;

    public Sprawdzian(String przedmiot, int day, int month, int year) {
        this.przedmiot = przedmiot;
        this.day = day;
        this.month = month;
        this.year = year;
        this.napisany = false;
    }

    @Override
    public String toString() {
        return przedmiot + " " +
                " " + day +
                "/" + month +
                "/" + year + (napisany?" - napisany":"");
    }
}
