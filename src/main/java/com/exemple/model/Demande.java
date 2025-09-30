package com.exemple.model;

public class Demande {
    private int id;
    private double duree;
    private int fkVol;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public double getDuree() { return duree; }
    public void setDuree(double duree) { this.duree = duree; }

    public int getFkVol() { return fkVol; }
    public void setFkVol(int fkVol) { this.fkVol = fkVol; }
}
