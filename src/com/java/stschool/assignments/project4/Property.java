package com.java.stschool.assignments.project4;

import java.util.Objects;

public class Property {
    private String id;
    private String type;
    private String location;
    private float aera;
    private float pricePerSqFt;

    public Property() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public float getAera() {
        return aera;
    }

    public void setAera(float aera) {
        this.aera = aera;
    }

    public float getPricePerSqFt() {
        return pricePerSqFt;
    }

    public void setPricePerSqFt(float pricePerSqFt) {
        this.pricePerSqFt = pricePerSqFt;
    }


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Property property = (Property) o;
        return Float.compare(aera, property.aera) == 0 && Float.compare(pricePerSqFt, property.pricePerSqFt) == 0 && Objects.equals(id, property.id) && Objects.equals(type, property.type) && Objects.equals(location, property.location);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, type, location, aera, pricePerSqFt);
    }

    @Override
    public String toString() {
        return "Property{" +
                "id='" + id + '\'' +
                ", type='" + type + '\'' +
                ", location='" + location + '\'' +
                ", aera=" + aera +
                ", pricePerSqFt=" + pricePerSqFt +
                '}';
    }

//    @Override
//    public int compareTo(Property property) {
//        return Double.compare(ge);
//    }
}
