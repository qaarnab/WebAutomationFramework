package com.arnab.utils;

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvException;

import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class CSVUtil {

    private CSVUtil(){

    }
    public static Object[][] getCSVData(String filePath) {

        List<Object[]> records = new ArrayList<>();

        try (CSVReader csvReader = new CSVReader(new FileReader(filePath))) {

            List<String[]> allRows = csvReader.readAll();

            for (int i = 1; i < allRows.size(); i++) {  // Skip 0 header
                records.add(allRows.get(i));
            }

        } catch (IOException | CsvException e) {
            e.printStackTrace();
        }

        return records.toArray(new Object[0][]);
    }
}
