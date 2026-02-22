package pro.entity;

public class PatientData {

	/**
	 * @return the patient
	 */
	public Patient getPatient() {
		return Patient;
	}
	/**
	 * @param patient the patient to set
	 */
	public void setPatient(Patient patient) {
		Patient = patient;
	}
	/**
	 * @return the billing
	 */
	public Billing getBilling() {
		return Billing;
	}
	/**
	 * @param billing the billing to set
	 */
	public void setBilling(Billing billing) {
		Billing = billing;
	}
	/**
	 * @return the doctor
	 */
	public Doctor getDoctor() {
		return Doctor;
	}
	/**
	 * @param doctor the doctor to set
	 */
	public void setDoctor(Doctor doctor) {
		Doctor = doctor;
	}
	/**
	 * @return the disease
	 */
	public Disease getDisease() {
		return Disease;
	}
	/**
	 * @param disease the disease to set
	 */
	public void setDisease(Disease disease) {
		Disease = disease;
	}
	/**
	 * @return the diagnosis
	 */
	public Diagnosis getDiagnosis() {
		return Diagnosis;
	}
	/**
	 * @param diagnosis the diagnosis to set
	 */
	public void setDiagnosis(Diagnosis diagnosis) {
		Diagnosis = diagnosis;
	}
	/**
	 * @return the appiontment
	 */
	public Appointment getAppiontment() {
		return Appiontment;
	}
	/**
	 * @param appiontment the appiontment to set
	 */
	public void setAppiontment(Appointment appiontment) {
		Appiontment = appiontment;
	}
	/**
	 * @return the test
	 */
	public Test getTest() {
		return Test;
	}
	/**
	 * @param test the test to set
	 */
	public void setTest(Test test) {
		Test = test;
	}
	/**
	 * @return the hospital
	 */
	public Hospital getHospital() {
		return Hospital;
	}
	/**
	 * @param hospital the hospital to set
	 */
	public void setHospital(Hospital hospital) {
		Hospital = hospital;
	}
	private Patient Patient;
	 private Billing Billing;
	 private Doctor Doctor;
	 private Disease Disease;
	 private Diagnosis Diagnosis;
	 private Appointment Appiontment;
	 private Test Test;
	 private Hospital Hospital;
}
