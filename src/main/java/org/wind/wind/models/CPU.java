package org.wind.wind.models;

public class CPU extends PC_Component{

    private int cores;

    public CPU(String model, String manufacturer, int cores) {
        super(model, manufacturer);
        this.cores = cores;
    }

    public CPU(int id, String model, String manufacturer, int cores) {
        super(id, model, manufacturer);
        this.cores = cores;
    }

    public int getCores() {
        return cores;
    }

    public void setCores(int cores) {
        this.cores = cores;
    }
}
