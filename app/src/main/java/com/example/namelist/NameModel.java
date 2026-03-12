package com.example.namelist;

public class NameModel {
    private String name;
    private String meaning;
    private String Dates;

    public NameModel(String name, String meaning, String dates) {
        this.name = name;
        this.meaning = meaning;
        this.Dates = Dates;
    }

    // Геттеры
    public String getName() {
        return name;
    }

    public String getMeaning() {
        return meaning;
    }

    public String getDates() {
        return Dates;
    }
}

