package pro.entity;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Component;

@Component
public class ErrorFile {

    public void createErrorFile(List<PatientData> invalidList) throws IOException {

        if (invalidList == null || invalidList.isEmpty()) {
            System.out.println("No invalid data. Error file not created.");
            return;
        }

        String filePath = "C:/Users/kunal patidar/OneDrive/Desktop/errorFile.xlsx";

        try (
            FileInputStream fis = new FileInputStream(filePath);
            XSSFWorkbook workbook = new XSSFWorkbook(fis)
        ) {

            XSSFSheet sheet = workbook.getSheetAt(0);

            // ================= REMOVE OLD DATA (KEEP HEADER) =================
            int lastRow = sheet.getLastRowNum();
            for (int i = lastRow; i > 0; i--) {
                Row row = sheet.getRow(i);
                if (row != null) {
                    sheet.removeRow(row);
                }
            }

            // ================= INSERT NEW DATA =================
            int rowIndex = 1; // start after header

            for (PatientData errorData : invalidList) {

                Row row = sheet.createRow(rowIndex++);

                Patient p = errorData.getPatient();
                row.createCell(0).setCellValue(p.getName());
                row.createCell(1).setCellValue(p.getGender());
                row.createCell(2).setCellValue(p.getAge());
                row.createCell(3).setCellValue(p.getPhone());
                row.createCell(4).setCellValue(p.getEmail());

                Doctor d = errorData.getDoctor();
                row.createCell(5).setCellValue(d.getName());
                row.createCell(6).setCellValue(d.getDepartment());

                Hospital h = errorData.getHospital();
                row.createCell(7).setCellValue(h.getHospitalName());

                Disease dis = errorData.getDisease();
                row.createCell(8).setCellValue(dis.getDisease_name());

                Test t = errorData.getTest();
                row.createCell(9).setCellValue(t.getTest_Name());

                Appointment app = errorData.getAppiontment();
                row.createCell(10).setCellValue(app.getAppointmentDate());

                Diagnosis dig = errorData.getDiagnosis();
                row.createCell(11).setCellValue(dig.getDiagnosis_date());

                Billing b = errorData.getBilling();
                row.createCell(12).setCellValue(b.getAmount());
                row.createCell(13).setCellValue(b.getPaymentStatus());
            }

            // ================= WRITE BACK TO FILE =================
            try (FileOutputStream fos = new FileOutputStream(filePath)) {
                workbook.write(fos);
            }

            System.out.println("Error data successfully written to Excel file ✅");
        }
    }
}
