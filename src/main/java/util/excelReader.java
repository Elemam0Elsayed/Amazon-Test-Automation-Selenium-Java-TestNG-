package util;
import java.io.IOException;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFSheet;
public class excelReader {

        private static final String TEST_DATA_PATH = "src/test/resources/test-data/";

        // row and col > 0
        // bad practice
        public static String getExcelData(String excelFilename, String sheetName, int rowNum, int colNum) {
            XSSFWorkbook workBook;
            XSSFSheet sheet;

            String cellData;
            try {
                workBook = new XSSFWorkbook( TEST_DATA_PATH + excelFilename);
                sheet = workBook.getSheet(sheetName);
                cellData = sheet.getRow(rowNum).getCell(colNum).getStringCellValue();
                return cellData;

            } catch (IOException e) {
                System.out.println("Error reading excel file" + e.getMessage());
                return "";
            }
        }
    }