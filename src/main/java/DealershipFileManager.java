package com.pluralsight;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.regex.Pattern;

public class DealershipFileManager {
    public static com.pluralsight.Dealership getDealership() {
        com.pluralsight.Dealership dealership = new com.pluralsight.Dealership("Super Cool Car Imports", "111 Old Benbrook Rd", "817-555-5555");

        try {
            BufferedReader buffReader = new BufferedReader(new FileReader("src/main/resources/inventory.csv"));

            String vehicleData;
            buffReader.readLine(); //deals with header row
            while ((vehicleData = buffReader.readLine()) != null) {
                String[] splitVehicles = vehicleData.split(Pattern.quote("|"));

                int vin = Integer.parseInt(splitVehicles[0]);
                int year = Integer.parseInt(splitVehicles[1]);
                String make = splitVehicles[2];