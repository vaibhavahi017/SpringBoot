package com.controller;

import org.springframework.stereotype.Component;

//@Component("")
public class Chip {
	
	 private String chipCompany;
	 
	 private String typeOfchip;
	 private String manufactureDate;
	 
	 public Chip  () {
		 
	 }

	 public String getChipCompany() {
		 return chipCompany;
	 }

	 public void setChipCompany(String chipCompany) {
		 this.chipCompany = chipCompany;
	 }

	 public String getTypeOfchip() {
		 return typeOfchip;
	 }

	 public void setTypeOfchip(String typeOfchip) {
		 this.typeOfchip = typeOfchip;
	 }

	 public String getManufactureDate() {
		 return manufactureDate;
	 }

	 public void setManufactureDate(String manufactureDate) {
		 this.manufactureDate = manufactureDate;
	 }

	 @Override
	 public String toString() {
		return "Chip [chipCompany=" + chipCompany + ", typeOfchip=" + typeOfchip + ", manufactureDate="
				+ manufactureDate + "]";
	 }
	 
	 

}
