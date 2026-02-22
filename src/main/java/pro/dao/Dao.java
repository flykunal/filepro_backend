package pro.dao;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import pro.entity.Appointment;
import pro.entity.Billing;
import pro.entity.Diagnosis;
import pro.entity.Disease;
import pro.entity.Doctor;
import pro.entity.Hospital;
import pro.entity.Patient;
import pro.entity.PatientData;
import pro.entity.Test;

@Service
public class Dao {

    @Autowired
    private JdbcTemplate jdbc;

    @Transactional
    public void insertPatientData(List<PatientData> list) {

        String patientSql = """
            INSERT INTO patient (name, gender, age, phone, email)
            VALUES (?, ?, ?, ?, ?)
        """;

        String doctorSql = """
            INSERT INTO doctor (name, department)
            VALUES (?, ?)
        """;

        String hospitalSql = """
            INSERT INTO hospital (hospital_name)
            VALUES (?)
        """;

        String diseaseSql = """
            INSERT INTO disease (disease_name)
            VALUES (?)
        """;

        String testSql = """
            INSERT INTO test (test_name)
            VALUES (?)
        """;

        String appointmentSql = """
            INSERT INTO appointment (patient_id, doctor_id, appointment_date)
            VALUES (?, ?, ?)
        """;

        String diagnosisSql = """
            INSERT INTO diagnosis (patient_id, disease_id, diagnosis_date)
            VALUES (?, ?, ?)
        """;

        String billingSql = """
            INSERT INTO billing (appointment_id, amount, payment_status)
            VALUES (?, ?, ?)
        """;

        for (PatientData data : list) {

            /* ================= PATIENT ================= */
            Patient p = data.getPatient();
            KeyHolder patientKey = new GeneratedKeyHolder();

            jdbc.update(con -> {
                PreparedStatement ps =
                    con.prepareStatement(patientSql, Statement.RETURN_GENERATED_KEYS);
                ps.setString(1, p.getName());
                ps.setString(2, p.getGender());
                ps.setInt(3, Integer.parseInt(p.getAge()));
                ps.setString(4, p.getPhone());
                ps.setString(5, p.getEmail());
                return ps;
            }, patientKey);

            long patientId = patientKey.getKey().longValue();

            /* ================= DOCTOR ================= */
            Doctor d = data.getDoctor();
            KeyHolder doctorKey = new GeneratedKeyHolder();

            jdbc.update(con -> {
                PreparedStatement ps =
                    con.prepareStatement(doctorSql, Statement.RETURN_GENERATED_KEYS);
                ps.setString(1, d.getName());
                ps.setString(2, d.getDepartment());
                return ps;
            }, doctorKey);

            long doctorId = doctorKey.getKey().longValue();

            /* ================= HOSPITAL ================= */
            Hospital h = data.getHospital();
            KeyHolder hospitalKey = new GeneratedKeyHolder();

            jdbc.update(con -> {
                PreparedStatement ps =
                    con.prepareStatement(hospitalSql, Statement.RETURN_GENERATED_KEYS);
                ps.setString(1, h.getHospitalName()); // ✅ correct mapping
                return ps;
            }, hospitalKey);

            long hospitalId = hospitalKey.getKey().longValue();
            // (not used yet because appointment has no hospital_id FK)

            /* ================= DISEASE ================= */
            Disease dis = data.getDisease();
            KeyHolder diseaseKey = new GeneratedKeyHolder();

            jdbc.update(con -> {
                PreparedStatement ps =
                    con.prepareStatement(diseaseSql, Statement.RETURN_GENERATED_KEYS);
                ps.setString(1, dis.getDisease_name()); // ✅ correct mapping
                return ps;
            }, diseaseKey);

            long diseaseId = diseaseKey.getKey().longValue();

            /* ================= TEST ================= */
            Test test = data.getTest();
            KeyHolder testKey = new GeneratedKeyHolder();

            jdbc.update(con -> {
                PreparedStatement ps =
                    con.prepareStatement(testSql, Statement.RETURN_GENERATED_KEYS);
                ps.setString(1, test.getTest_Name());
                return ps;
            }, testKey);

            long testId = testKey.getKey().longValue();
            // (future FK usage)

            /* ================= APPOINTMENT ================= */
            Appointment ap = data.getAppiontment();
            KeyHolder appointmentKey = new GeneratedKeyHolder();

            jdbc.update(con -> {
                PreparedStatement ps =
                    con.prepareStatement(appointmentSql, Statement.RETURN_GENERATED_KEYS);
                ps.setLong(1, patientId);
                ps.setLong(2, doctorId);
                ps.setDate(
                    3,
                    (ap.getAppointmentDate() == null || ap.getAppointmentDate().isBlank())
                        ? null
                        : Date.valueOf(ap.getAppointmentDate().trim())
                );
                return ps;
            }, appointmentKey);

            long appointmentId = appointmentKey.getKey().longValue();

            /* ================= DIAGNOSIS ================= */
            Diagnosis dia = data.getDiagnosis();

            jdbc.update(
                diagnosisSql,
                patientId,
                diseaseId,
                (dia.getDiagnosis_date() == null || dia.getDiagnosis_date().isBlank())
                    ? null
                    : Date.valueOf(dia.getDiagnosis_date().trim())
            );

            /* ================= BILLING ================= */
            Billing bill = data.getBilling();

            jdbc.update(
                billingSql,
                appointmentId,
                bill.getAmount(),
                bill.getPaymentStatus()
            );
        }
    }
    

    public List<Patient> getAllPatients() {

        String sql = "SELECT  name, gender, age, phone, email FROM patient";

        return jdbc.query(sql, (rs, rowNum) -> {
            Patient p = new Patient();       
            p.setName(rs.getString("name"));
            p.setGender(rs.getString("gender"));
            p.setAge(rs.getString("age"));
            p.setPhone(rs.getString("phone"));
            p.setEmail(rs.getString("email"));
            return p;
        });
    }
    
   

      public void deleteAllData() {

    	    // 1️⃣ Deepest children first
    	    jdbc.update("DELETE FROM billing");

    	    // 2️⃣ Appointment (parent of billing)
    	    jdbc.update("DELETE FROM appointment");

    	    // 3️⃣ Other patient children
    	    jdbc.update("DELETE FROM diagnosis");
    	    jdbc.update("DELETE FROM test");

    	    // 4️⃣ Finally parent
    	    jdbc.update("DELETE FROM patient");
    	}



}
