package com.example.scb.chennai.denali.e_2_e_demo.excel;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;

public class WriteExcelFile {

    public void write(String filePath) {
        // Sample data
        List<StateCapitalPair> pairList = List.of(
                new StateCapitalPair("Telangana", "Hyderabad"),
                new StateCapitalPair("Tamil Nadu", "Chennai"),
                new StateCapitalPair("Uttar Pradesh", "Lucknow"),
                new StateCapitalPair("Assam", "Guwahati"),
                new StateCapitalPair("Punjab", "Chandigarh")
        );

        Path path = Path.of(filePath);

        try (Workbook workbook = new XSSFWorkbook();
             OutputStream os = Files.newOutputStream(path)) {

            Sheet sheet = workbook.createSheet("State-Capitals");

            // Optional: header row
            Row header = sheet.createRow(0);
            header.createCell(0).setCellValue("State");
            header.createCell(1).setCellValue("Capital");

            // Write data rows
            for (int i = 0; i < pairList.size(); i++) {
                Row row = sheet.createRow(i + 1); // start after header
                StateCapitalPair pair = pairList.get(i);

                row.createCell(0).setCellValue(pair.getState());
                row.createCell(1).setCellValue(pair.getCapital());
            }

            // Auto-size columns for readability
            sheet.autoSizeColumn(0);
            sheet.autoSizeColumn(1);

            workbook.write(os);
            System.out.println("Excel file written successfully: " + path.toAbsolutePath());

        } catch (IOException e) {
            throw new RuntimeException("Error writing Excel file", e);
        }
    }

    public static void main(String[] args) {
        String filePath = args.length > 0
                ? args[0]
                : "C:\\SCB2025\\e-2-e_demo\\states-capitals-2.xlsx"; // default Windows path
        new WriteExcelFile().write(filePath);
    }
}

class StateCapitalPair {
    private final String state;
    private final String capital;

    public StateCapitalPair(String state, String capital) {
        this.state = state;
        this.capital = capital;
    }

    public String getState() {
        return state;
    }

    public String getCapital() {
        return capital;
    }
}