import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileOutputStream;

public class ExportFileExcel {
    public static void  exportAccount (Account ac) {
        if (ac == null) {
            System.out.println("Compte introuvable");
            return;
        }
        try {
            // for create file in excel
            Workbook workbook = new XSSFWorkbook();
            Sheet sheet = workbook.createSheet("Info Clients");

            Row header = sheet.createRow(0);
            header.createCell(0).setCellValue("Numero de compte");
            header.createCell(1).setCellValue("Full name");
            header.createCell(2).setCellValue(" Balance");
            header.createCell(3).setCellValue("Date open ");
            Row row1 = sheet.createRow(1);
            row1.createCell(0).setCellValue(ac.getNum_acc());
            row1.createCell(1).setCellValue(ac.getClient().getFullName());
            row1.createCell(2).setCellValue(ac.getSold_intial());
            row1.createCell(3).setCellValue(ac.getDate_open());

            // save file

            FileOutputStream out = new FileOutputStream(" account " + ac.getNum_acc() + ".xlsx");
            workbook.write(out);
            out.close();
            workbook.close();
            System.out.println("Excel file generated successfully");


        } catch (Exception er) {
            er.printStackTrace();
        }

    }
}