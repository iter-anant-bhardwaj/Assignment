/**
 * 
 */
package edu.jecrc.sdt.java_oops.entity_relationship.Assignment3;


/**
 * 
 */
public class Department {
	private int depId;
	private String depName;
	private String depHead;
	private Student student;
	
	public Department() {
		
	}

	public Department(int depId, String depName, String depHead) {
		super();
		this.depId = depId;
		this.depName = depName;
		this.depHead = depHead;
	}

	public int getDepId() {
		return depId;
	}

	public void setDepId(int depId) {
		this.depId = depId;
	}

	public String getDepName() {
		return depName;
	}

	public void setDepName(String depName) {
		this.depName = depName;
	}

	public String getDepHead() {
		return depHead;
	}

	public void setDepHead(String depHead) {
		this.depHead = depHead;
	}
	
	
	public Student getStudent() {
		return student;
	}

	public void setStudent(Student student) {
		this.student = student;
	}

	public void displayDepartmentDetails() {
		System.out.println("Department Details : ");
		System.out.println("-------------------");
		System.out.println("Department Id : "+getDepId());
		System.out.println("Department Name : "+getDepName());
		System.out.println("Department HEad : "+getDepHead());
		System.out.println();
	}
	public void createStudent(Student student) {
		if(student != null) {
			if((student.getId() != 0) && (student.getName() != null) && (student.getMailId() != null) && (student.getContactNumber() != 0)) {
				this.student = student;
				System.out.println("Student Created!");
			}
		}
		else {
			System.out.println("Student already exists!");
		}
	}
	
	public void readStudent() {
		this.student.displayStudentDetails();
	}
	
	public void updateStudent(int id,String name,String mailId,long contactNumber) {
		if((id != 0) && (name != null) && (mailId != null) && (contactNumber != 0)) {
			if(this.getStudent().getId() == id) {
				this.getStudent().setName(name);
				this.getStudent().setMailId(mailId);
				this.getStudent().setContactNumber(contactNumber);
				System.out.println("Student Updated!");
			}
			else {
				System.out.println("Student not updated!");
			}
		}
	}
	public void deleteStudent (int id) {
		if(id != 0) {
			if((this.getStudent().getId() == id)) {
				this.student = null;
				System.out.println("Student Deleted!");
			}
			else{
				System.out.println("Student not Deleted!");
			}
		}
	}
}
