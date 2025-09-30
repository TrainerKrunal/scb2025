package com.example.scb.chennai.denali.e_2_e_demo.excel;

import org.apache.poi.ss.usermodel.*;
import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class ReadExcelFile {

    public void read(String filePath, String sheetName) {
        Path path = Path.of(filePath);
        if (!Files.exists(path)) {
            throw new IllegalArgumentException("File not found: " + path.toAbsolutePath());
        }

        try (InputStream is = Files.newInputStream(path);
             Workbook workbook = WorkbookFactory.create(is)) {

            Sheet sheet = null;
            if (sheetName != null && !sheetName.isBlank()) {
                sheet = workbook.getSheet(sheetName);
            }
            if (sheet == null) {
                // Fallback to the first sheet if name not provided or not found
                sheet = workbook.getNumberOfSheets() > 0 ? workbook.getSheetAt(0) : null;
            }
            if (sheet == null) {
                throw new IllegalArgumentException("No sheets found in workbook.");
            }

            DataFormatter formatter = new DataFormatter();
            FormulaEvaluator evaluator = workbook.getCreationHelper().createFormulaEvaluator();

            for (Row row : sheet) {
                System.out.println("Row: " + row.getRowNum());
                short lastCell = row.getLastCellNum();
                for (int c = 0; c < lastCell; c++) {
                    Cell cell = row.getCell(c, Row.MissingCellPolicy.RETURN_BLANK_AS_NULL);
                    String text = (cell == null)
                            ? ""
                            : formatter.formatCellValue(cell, evaluator); // handles all types incl. dates & formulas
                    System.out.print("\t" + text);
                }
                System.out.println();
            }
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    public static void main(String[] args) {
        String filePath = args.length > 0 ? args[0] : "C:\\SCB2025\\e-2-e_demo\\states-capitals-2.xlsx";
        String sheetName = args.length > 1 ? args[1] : "Sheet1";
        new ReadExcelFile().read(filePath, sheetName);
    }
}
