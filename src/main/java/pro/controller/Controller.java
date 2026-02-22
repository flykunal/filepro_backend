package pro.controller;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import pro.dao.Dao;
import pro.entity.Appointment;
import pro.entity.Billing;
import pro.entity.Diagnosis;
import pro.entity.Disease;
import pro.entity.Doctor;
import pro.entity.ErrorFile;
import pro.entity.Hospital;
import pro.entity.InvalidData;
import pro.entity.Patient;
import pro.entity.PatientData;
import pro.entity.SendEmail;
import pro.entity.Test;



@CrossOrigin(origins = "http://localhost:5175")
@RequestMapping("/patients")
@RestController
public class Controller {

    @Autowired
    private Dao ps;

    @Autowired
    private ErrorFile errorFile;

    @Autowired
    private SendEmail sendEmail;   // ✅ Injected properly

    @PostMapping("/upload")
    public void savePatient(@RequestParam("file") MultipartFile file) throws IOException {
        
    	
    	System.out.println("NEW VERSION RUNNING");
    	System.out.println("           file procesing project       ");
    	
        List<PatientData> patientList = new ArrayList<>();
        List<PatientData> invalidPatientList = new ArrayList<>();
        List<PatientData> validList = new ArrayList<>();

        // ================= READ EXCEL =================
        try (XSSFWorkbook workbook = new XSSFWorkbook(file.getInputStream())) {

            XSSFSheet sheet = workbook.getSheetAt(0);
            int lastRow = sheet.getLastRowNum();

            for (int r = 1; r <= lastRow; r++) {

                Row row = sheet.getRow(r);
                if (row == null) continue;

                PatientData data = buildPatientData(row);
                patientList.add(data);
            }
        }

        // ================= VALIDATION =================
        for (PatientData data : patientList) {

            boolean isValid = true;
            Patient p = data.getPatient();
            Doctor dr = data.getDoctor();
            Hospital h = data.getHospital();

            if (p.getName() == null || p.getName().isBlank())
                isValid = false;

            if (p.getGender() == null || 
                !(p.getGender().equalsIgnoreCase("M") ||
                  p.getGender().equalsIgnoreCase("F")))
                isValid = false;

            if (p.getPhone() == null || 
                !p.getPhone().matches("^[6-9][0-9]{9}$"))
                isValid = false;

            if (p.getEmail() == null || 
                !p.getEmail().matches("^[a-zA-Z0-9._]+@[a-zA-Z0-9-]+\\.com$"))
                isValid = false;

            if (dr.getName() == null || dr.getName().isBlank())
                isValid = false;

            if (h.getHospitalName() == null || h.getHospitalName().isBlank())
                isValid = false;

            if (isValid) {
                validList.add(data);
            } else {
                invalidPatientList.add(data);
            }
        }

        
        
         System.out.println("hello i am here");
        // ================= INSERT VALID DATA =================
        try {
            if (!validList.isEmpty()) {
                ps.insertPatientData(validList);
                System.out.println("Valid records inserted: " + validList.size());
            }
        } catch (Exception e) {
            System.err.println("DB Insert Failed: " + e.getMessage());
        }

        // ================= CREATE ERROR FILE + SEND EMAIL =================
        if (!invalidPatientList.isEmpty()) {

            errorFile.createErrorFile(invalidPatientList);

            String filePath = "C:/Users/kunal patidar/OneDrive/Desktop/errorFile.xlsx";

            sendEmail.sendEmail(
                    "kunalpatidar0816@gmail.com",
                    "Patient Upload Error File",
                    "<h3>Please find attached error file</h3>",
                    filePath
            );

            System.out.println("Error file sent via email ✅");
        }

        System.out.println("Invalid records found: " + invalidPatientList.size());
    }

    // ================= HELPER METHOD =================
    private PatientData buildPatientData(Row row) {

        PatientData data = new PatientData();

        Patient p = new Patient();
        p.setName(getCellValue(row.getCell(0)));
        p.setGender(getCellValue(row.getCell(1)));
        p.setAge(getCellValue(row.getCell(2)));
        p.setPhone(getCellValue(row.getCell(3)));
        p.setEmail(getCellValue(row.getCell(4)));
        data.setPatient(p);

        Doctor dr = new Doctor();
        dr.setName(getCellValue(row.getCell(5)));
        dr.setDepartment(getCellValue(row.getCell(6)));
        data.setDoctor(dr);

        Hospital h = new Hospital();
        h.setHospitalName(getCellValue(row.getCell(7)));
        data.setHospital(h);

        Disease d = new Disease();
        d.setDisease_name(getCellValue(row.getCell(8)));
        data.setDisease(d);

        Test t = new Test();
        t.setTest_Name(getCellValue(row.getCell(9)));
        data.setTest(t);

        Appointment ap = new Appointment();
        ap.setAppointmentDate(getCellValue(row.getCell(10)));
        data.setAppiontment(ap);

        Diagnosis dg = new Diagnosis();
        dg.setDiagnosis_date(getCellValue(row.getCell(11)));
        data.setDiagnosis(dg);

        Billing b = new Billing();
        b.setAmount(getCellValue(row.getCell(12)));
        b.setPaymentStatus(getCellValue(row.getCell(13)));
        data.setBilling(b);

        return data;
    }

    @GetMapping    
    public List<Patient> getAllPatients() { 
    	return ps.getAllPatients(); 	
    }
    @DeleteMapping
    public  void  removeAllPatients() {
    	ps.deleteAllData();
    }
    
    private static String getCellValue(Cell cell) {

        if (cell == null) return "";

        switch (cell.getCellType()) {

            case STRING:
                return cell.getStringCellValue().trim();

            case NUMERIC:
                if (DateUtil.isCellDateFormatted(cell)) {
                    return cell.getLocalDateTimeCellValue()
                               .toLocalDate()
                               .toString();
                }
                return BigDecimal.valueOf(cell.getNumericCellValue())
                                 .stripTrailingZeros()
                                 .toPlainString();

            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());

            default:
                return "";
        }
    }
}