package com.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("Chitti-Robo")
public class Robot {
	@Autowired
	private Chip chip;
	//robotManufatureName
	@Value("${robotManufatureName}")
	private String robotmanufactureName;
	@Value("${robotPower}")
	private String robotPower;
	private boolean isActivated;
	
	

	public void makeRobotActivated() {
		String chipType=chip.getTypeOfchip();
		
		if(chipType.equals("green")) {
			this.setActivated(true);
			System.out.println("Activated");
		}else {
			System.out.println("Activate on your own RISK!!!");
		}
	}
	
	public Robot() {
		
	}

	public Chip getChip() {
		return chip;
	}

	public void setChip(Chip chip) {
		this.chip = chip;
	}

	public String getRobotmanufactureName() {
		return robotmanufactureName;
	}

	public void setRobotmanufactureName(String robotmanufactureName) {
		this.robotmanufactureName = robotmanufactureName;
	}

	public String getRobotPower() {
		return robotPower;
	}

	public void setRobotPower(String robotPower) {
		this.robotPower = robotPower;
	}

	public boolean isActivated() {
		return isActivated;
	}

	public void setActivated(boolean isActivated) {
		this.isActivated = isActivated;
	}
	

	@Override
	public String toString() {
		return "Robot [chip=" + chip + ", robotmanufactureName=" + robotmanufactureName + ", robotPower=" + robotPower
				+ ", isActivated=" + isActivated + "]";
	}
	

}
