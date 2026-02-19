package com.java.stschool.assignments.project4;

import java.util.HashSet;


public class PropertyService {
    public HashSet<Property> getProperties(String[] propertiesData) {
        HashSet<Property> propertiesHashSet = new HashSet<>();
        for (String p : propertiesData) {
            String[] propertys = p.split(",");
            Property property = new Property();
            property.setId(propertys[0]);
            property.setType(propertys[1]);
            property.setLocation(propertys[2]);
            property.setAera(Float.parseFloat(propertys[3]));
            property.setPricePerSqFt(Float.parseFloat(propertys[4]));
            propertiesHashSet.add(property);
//            System.out.println(property);
        }
        return propertiesHashSet;

    }

    public float calculateTotalPrice(Property property) {

        return property.getAera() * property.getPricePerSqFt();

    }

    public void displayPropertyDetials(Property property) {
        System.out.println("==============================================================");
        System.out.println("Property Id " + property.getId());
        System.out.println("Property Type " + property.getType());
        System.out.println("Property Location " + property.getLocation());
        System.out.println("Proprty Aera in SqFt" + property.getAera());
        System.out.println("Property Price Per Sqft " + property.getPricePerSqFt());
        System.out.println("Total Property price for "
                + property.getAera() + " is "
                + calculateTotalPrice(property));


    }
}

