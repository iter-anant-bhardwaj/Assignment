/**
 * 
 */
package edu.jecrc.sdt.java_oops.entity_relationship.Assignment3;

/**
 * 
 */
public class University {
	 private int universityId;
	    private String universityName;
	    private String universityLocation;
	    private College college;

	    public University() {

	    }

	    public University(int universityId, String universityName, String universityLocation) {
	        super();
	        this.universityId = universityId;
	        this.universityName = universityName;
	        this.universityLocation = universityLocation;
	    }

	    public int getUniversityId() {
	        return universityId;
	    }

	    public void setUniversityId(int universityId) {
	        this.universityId = universityId;
	    }

	    public String getUniversityName() {
	        return universityName;
	    }

	    public void setUniversityName(String universityName) {
	        this.universityName = universityName;
	    }

	    public String getUniversityLocation() {
	        return universityLocation;
	    }

	    public void setUniversityLocation(String universityLocation) {
	        this.universityLocation = universityLocation;
	    }

	    public College getCollege() {
	        return college;
	    }

	    public void setCollege(College college) {
	        this.college = college;
	    }

	    public void displayUniversityDetails() {
	        System.out.println("University Details : ");
	        System.out.println("-------------------");
	        System.out.println("University Id : " + getUniversityId());
	        System.out.println("University Name : " + getUniversityName());
	        System.out.println("University Location : " + getUniversityLocation());
	        System.out.println();
	    }

	    // ---------------- CRUD FOR COLLEGE ----------------

	    public void createCollege(College college) {
	        if (college != null) {
	            if ((college.getCollegeId() != 0) &&
	                (college.getCollegeName() != null) &&
	                (college.getCollegeAddress() != null)) {

	                this.college = college;
	                System.out.println("College Created!");
	            }
	        } else {
	            System.out.println("College already exists!");
	        }
	    }

	    public void readCollege() {
	        this.college.displayCollegeDetails();
	    }

	    public void updateCollege(int collegeId, String collegeName, String collegeAddress) {
	        if ((collegeId != 0) && (collegeName != null) && (collegeAddress != null)) {
	            if (this.getCollege().getCollegeId() == collegeId) {

	                this.getCollege().setCollegeName(collegeName);
	                this.getCollege().setCollegeAddress(collegeAddress);

	                System.out.println("College Updated!");
	            } else {
	                System.out.println("College not updated!");
	            }
	        }
	    }

	    public void deleteCollege(int collegeId) {
	        if (collegeId != 0) {
	            if (this.getCollege().getCollegeId() == collegeId) {

	                this.college = null;
	                System.out.println("College Deleted!");
	            } else {
	                System.out.println("College not Deleted!");
	            }
	        }
	    }
}
