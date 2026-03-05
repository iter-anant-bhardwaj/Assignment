/**
 * 
 */
package edu.jecrc.sdt.java_oops.entity_relationship;

/**
 * 
 */
public class Engine {
	private double cc;
	private String coolingSystem;
	private int cylinderNumber;
	
	public Engine(double cc, String coolingSystem, int cylinderNumber) {
		this.cc = cc;
		this.coolingSystem = coolingSystem;
		this.cylinderNumber = cylinderNumber;
	}

	public double getCc() {
		return cc;
	}

	public String getCoolingSystem() {
		return coolingSystem;
	}

	public int getCylinderNumber() {
		return cylinderNumber;
	}
	
	public void displayEngineDetails() {
		System.out.println("Engine Details");
		System.out.println("-----------------------");
		System.out.println("cc : "+getCc());
		System.out.println("CoolingSystem : "+getCoolingSystem());
		System.out.println("CylinderNumber : "+getCylinderNumber());
		System.out.println();
	}
}
