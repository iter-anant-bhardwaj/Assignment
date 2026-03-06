package exception_handling2;

public class Student {
	int id;
	String name;
	String mailId;
	long contactNumber;
	
	public Student(int id, String name, String mailId, long contactNumber) {
		this.id = id;
		this.name = name;
		this.mailId = mailId;
		this.contactNumber = contactNumber;
	}
	
	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", Mail Id=" + mailId + ", Contact Number=" + contactNumber + "]";
	}
}
