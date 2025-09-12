package org.wind.wind.models;

public class PC_Component {

    private int id;
    private String model;
    private String manufacturer;

    public PC_Component(String model, String manufacturer) {
        this.id = -1;
        this.model = model;
        this.manufacturer = manufacturer;
    }

    public PC_Component(int id, String model, String manufacturer) {
        this.id = id;
        this.model = model;
        this.manufacturer = manufacturer;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }
}
