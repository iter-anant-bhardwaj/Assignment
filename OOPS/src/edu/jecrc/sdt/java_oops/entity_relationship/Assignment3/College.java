/**
 * 
 */
package edu.jecrc.sdt.java_oops.entity_relationship.Assignment3;

/**
 * 
 */
public class College {
	private int collegeId;
    private String collegeName;
    private String collegeAddress;
    private Department department;

    public College() {

    }

    public College(int collegeId, String collegeName, String collegeAddress) {
        this.collegeId = collegeId;
        this.collegeName = collegeName;
        this.collegeAddress = collegeAddress;
    }

    public int getCollegeId() {
        return collegeId;
    }

    public void setCollegeId(int collegeId) {
        this.collegeId = collegeId;
    }

    public String getCollegeName() {
        return collegeName;
    }

    public void setCollegeName(String collegeName) {
        this.collegeName = collegeName;
    }

    public String getCollegeAddress() {
        return collegeAddress;
    }

    public void setCollegeAddress(String collegeAddress) {
        this.collegeAddress = collegeAddress;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public void displayCollegeDetails() {
        System.out.println("College Details : ");
        System.out.println("-------------------");
        System.out.println("College Id : " + getCollegeId());
        System.out.println("College Name : " + getCollegeName());
        System.out.println("College Address : " + getCollegeAddress());
        System.out.println();
    }

    // ---------------- CRUD FOR DEPARTMENT ----------------

    public void createDepartment(Department department) {
        if (department != null) {
            if ((department.getDepId() != 0) &&
                (department.getDepName() != null) &&
                (department.getDepHead() != null)) {

                this.department = department;
                System.out.println("Department Created!");
            }
        } else {
            System.out.println("Department already exists!");
        }
    }

    public void readDepartment() {
        this.department.displayDepartmentDetails();
    }

    public void updateDepartment(int depId, String depName, String depHead) {
        if ((depId != 0) && (depName != null) && (depHead != null)) {
            if (this.getDepartment().getDepId() == depId) {

                this.getDepartment().setDepName(depName);
                this.getDepartment().setDepHead(depHead);

                System.out.println("Department Updated!");
            } else {
                System.out.println("Department not updated!");
            }
        }
    }

    public void deleteDepartment(int depId) {
        if (depId != 0) {
            if (this.getDepartment().getDepId() == depId) {

                this.department = null;
                System.out.println("Department Deleted!");
            } else {
                System.out.println("Department not Deleted!");
            }
        }
    }
}
