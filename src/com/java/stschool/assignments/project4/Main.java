package com.java.stschool.assignments.project4;

import java.util.HashSet;
import java.util.Iterator;

public class Main {
    public static void main(String[] args) {
        String[] propertiesData = {
                "prop-101,Plot,Shadnagar,1200,4500",
                "prop-102,Villa,Mokila,2400,8500",
                "prop-103,Flat,Gachibowli,1800,7200",
                "prop-104,Plot,Yadagirigutta,1500,3800",
                "prop-105,Villa,Shamshabad,3000,9000"
        };
        PropertyService propertyService = new PropertyService();
        HashSet<Property> properties = propertyService.getProperties(propertiesData);

        Iterator<Property> iterator = properties.iterator();
        while (iterator.hasNext()) {
            propertyService.displayPropertyDetials(iterator.next());
        }
    }




}

