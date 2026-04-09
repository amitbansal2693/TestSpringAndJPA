import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;

public class TestImport {

    public static void main(String[] args) {
        String filePath = "SEPR-1.xlsx"; // path to your xlsx
        int rowToRead = 0; // row index (0-based)

        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(fis)) {

            for (int s = 0; s < workbook.getNumberOfSheets(); s++) {
                Sheet sheet = workbook.getSheetAt(s);
                System.out.println("Sheet: " + sheet.getSheetName());

                Row row = sheet.getRow(rowToRead);
                if (row == null) {
                    System.out.println("Row is empty\n");
                    continue;
                }

                StringBuilder result = new StringBuilder();

                for (Cell cell : row) {
                    String value = getCellValueAsString(cell);
                    result.append("'")
                            .append(value.replace("'", "''")) // escape single quotes
                            .append("',\n");
                }

                // Remove last comma + newline
                if (result.length() > 0) {
                    result.setLength(result.length() - 2);
                }

                System.out.println(result);
                System.out.println("--------------------");
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static String getCellValueAsString(Cell cell) {
        if (cell == null) return "";

        return switch (cell.getCellType()) {
            case STRING -> cell.getStringCellValue();
            case NUMERIC -> DateUtil.isCellDateFormatted(cell)
                    ? cell.getDateCellValue().toString()
                    : String.valueOf(cell.getNumericCellValue());
            case BOOLEAN -> String.valueOf(cell.getBooleanCellValue());
            case FORMULA -> cell.getCellFormula();
            case BLANK -> "";
            default -> "";
        };
    }
}
