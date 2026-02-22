package pro.entity;

import java.time.LocalDate;

public class Diagnosis {

   /**
	 * @return the diagnosis_date
	 */
	public String getDiagnosis_date() {
		return diagnosis_date;
	}
	/**
	 * @param localDate the diagnosis_date to set
	 */
	public void setDiagnosis_date(String localDate) {
		this.diagnosis_date = localDate;
	}
/**
	 * @return the diagnosisId
	 */
	public int getDiagnosisId() {
		return diagnosisId;
	}
	/**
	 * @param diagnosisId the diagnosisId to set
	 */
	public void setDiagnosisId(int diagnosisId) {
		this.diagnosisId = diagnosisId;
	}
	/**
	 * @return the patientId
	 */
	public int getPatientId() {
		return patientId;
	}
	/**
	 * @param patientId the patientId to set
	 */
	public void setPatientId(int patientId) {
		this.patientId = patientId;
	}
	/**
	 * @return the diseaseId
	 */
	public int getDiseaseId() {
		return diseaseId;
	}
	/**
	 * @param diseaseId the diseaseId to set
	 */
	public void setDiseaseId(int diseaseId) {
		this.diseaseId = diseaseId;
	}
private int diagnosisId;
   private int patientId;
   private int diseaseId;
   private String diagnosis_date;
  
	
}
