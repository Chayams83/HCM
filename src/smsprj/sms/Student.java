package smsprj.sms;

public class Student 
{
	private int StdId;
	private String stdName;
	private String stdUsn;
	private int stdSem;
	private String stdEmail;
	private long StdContact;
	private Dept stdDept;
	
public Student(int stdId, String stdName, String stdUsn, int stdSem, String stdEmail, long stdContact,
			Dept stdDept) {
		super();
		StdId = stdId;
		this.stdName = stdName;
		this.stdUsn = stdUsn;
		this.stdSem = stdSem;
		this.stdEmail = stdEmail;
		StdContact = stdContact;
		this.stdDept = stdDept;
	}

@Override
public String toString() {
	return "Student [StdId=" + StdId + ", stdName=" + stdName + ", stdUsn=" + stdUsn + ", stdSem=" + stdSem
			+ ", stdEmail=" + stdEmail + ", StdContact=" + StdContact + ", stdDept=" + stdDept + "]";
}

public int getStdId() {
	return StdId;
}

public String getStdName() {
	return stdName;
}

public String getStdUsn() {
	return stdUsn;
}

public int getStdSem() {
	return stdSem;
}

public String getStdEmail() {
	return stdEmail;
}

public long getStdContact() {
	return StdContact;
}

public Dept getStdDept() {
	return stdDept;
}

}
	
	


