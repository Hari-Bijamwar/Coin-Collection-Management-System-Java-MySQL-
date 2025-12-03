package jdbc;

import java.time.LocalDate;

public class Coin {
	int id;
	String country;
	int denomination;
	int yearOfMinting;
	double currentValue;
	LocalDate acquiredDate;
	
	//0 for update;
	//1 for insert;
	//2 for delete;
	int [] changes=new int[3];

	public Coin(int id, String country, int denomination, int yearOfMinting, double currentValue,
			LocalDate acquiredDate) {
	
		this.id = id;
		this.country = country;
		this.denomination = denomination;
		this.yearOfMinting = yearOfMinting;
		this.currentValue = currentValue;
		this.acquiredDate = acquiredDate;
		
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public int getDenomination() {
		return denomination;
	}

	public void setDenomination(int denomination) {
		this.denomination = denomination;
	}

	public int getYearOfMinting() {
		return yearOfMinting;
	}

	public void setYearOfMinting(int yearOfMinting) {
		this.yearOfMinting = yearOfMinting;
	}

	public double getCurrentValue() {
		return currentValue;
	}

	public void setCurrentValue(double currentValue) {
		this.currentValue = currentValue;
	}

	public LocalDate getAcquiredDate() {
		return acquiredDate;
	}

	public void setAcquiredDate(LocalDate acquiredDate) {
		this.acquiredDate = acquiredDate;
	}

	public int[] getChanges() {
		return changes;
	}

	public void setChanges(int[] arr) {
		this.changes = arr;
	}
	
	public void setBitOfChangeArray(int index)
	{
		changes[index]=1;
	}
	
	public void resetChanges()
	{
		for(int i=0;i<changes.length;i++)
		{
			changes[i]=0;
	
		}
	}

	@Override
	public String toString() {
		return "Coin [id=" + id + ", country=" + country + ", denomination=" + denomination + ", yearOfMinting="
				+ yearOfMinting + ", currentValue=" + currentValue + ", acquiredDate=" + acquiredDate + "]";
	}

	
		
		
	
	
	
	
}
