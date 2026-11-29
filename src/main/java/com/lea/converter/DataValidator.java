package com.lea.converter;

import java.io.File;
import java.util.List;

/**
 * 
 * DataValidator
 * Provides validation methods for files and CSV content before conversion.
 */
public class DataValidator {
    /**
     * Checks that a file exists and is not empty
     * @param filePath path to the file 
     * @throws ConversionException if the file is invalid 
     */
    public static void validateFile(String filePath)
            throws ConversionException {

        File file = new File(filePath);

        if (!file.exists()) {
            throw new ConversionException(
                    "File does not exist: " + filePath);
        }

        if (file.length() == 0) {
            throw new ConversionException(
                    "File is empty: " + filePath);
        }
    }

    /**
     * Verifies that all CSV rows have the same number of columns 
     * @param rows CSV rows to validate 
     * @throws ConversionException if the CSV structure is invalid 
     */
    public static void validateCsvRows(List<String[]> rows)
            throws ConversionException {

        if (rows.isEmpty()) {
            throw new ConversionException(
                    "CSV file contains no data");
        }

        int columnCount = rows.get(0).length;

        for (int i = 1; i < rows.size(); i++) {

            if (rows.get(i).length != columnCount) {
                throw new ConversionException(
                        "Invalid CSV format at row " + (i + 1)
                );
            }
        }
    }
}