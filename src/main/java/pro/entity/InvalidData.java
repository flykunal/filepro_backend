package pro.entity;

public class InvalidData {
 
	 /**
	 * @return the rowNo
	 */
	public int getRowNo() {
		return RowNo;
	}

	/**
	 * @param rowNo the rowNo to set
	 */
	public void setRowNo(int rowNo) {
		RowNo = rowNo;
	}

	/**
	 * @return the field
	 */
	public String getField() {
		return Field;
	}

	/**
	 * @param field the field to set
	 */
	public void setField(String field) {
		Field = field;
	}

	/**
	 * @return the wrongValue
	 */
	public String getWrongValue() {
		return WrongValue;
	}

	/**
	 * @param wrongValue the wrongValue to set
	 */
	public void setWrongValue(String wrongValue) {
		WrongValue = wrongValue;
	}

	/**
	 * @return the errorMessage
	 */
	public String getErrorMessage() {
		return ErrorMessage;
	}

	/**
	 * @param errorMessage the errorMessage to set
	 */
	public void setErrorMessage(String errorMessage) {
		ErrorMessage = errorMessage;
	}

	
	public void addError(int RowNo , String Field  ,String WrongValue,String ErrorMessage) {
		this.RowNo   = RowNo;
		this.Field = Field;
		this.WrongValue = WrongValue;
		this.ErrorMessage = ErrorMessage;
	}
	
	 public InvalidData(int rowNo, String field, String wrongValue, String errorMessage) {
		super();
		RowNo = rowNo;
		Field = field;
		WrongValue = wrongValue;
		ErrorMessage = errorMessage;
	}

	private int RowNo;
	 
	 private String Field;
	 
	 private String WrongValue;
	 
	 private String ErrorMessage;
	  
}

