package jdbc;
import java.io.File;
import java.io.FileNotFoundException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class CoinDao {
	int counter;
	static CoinDao coinDao=new CoinDao();
	ArrayList<Coin> coins=new ArrayList<Coin>();
	ArrayList<Coin> deletedCoins=new ArrayList<Coin>();
	
	private CoinDao() {
		
	}

	public static CoinDao getRef()
	{
		return coinDao;
		
	}
	public void connectSql()
	{
			Connection con = null;
	        Statement stmt = null;
	        ResultSet rs = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con=DriverManager.getConnection("jdbc:mysql://localhost:3306/coincollectiondb","root","777666@Pb");
			stmt=con.createStatement();
			String query="select * from coins";
			rs=stmt.executeQuery(query);
			
			while(rs.next())
			{
				int id=rs.getInt(1);
				String country=rs.getString(2);
				int denomination=rs.getInt(3);
				int yearOfMinting=rs.getInt(4);
				double currentValue=rs.getDouble(5);
				LocalDate date = rs.getDate(6).toLocalDate();
//				System.out.println("ID: " + id);
//				System.out.println("Country: " + country);
//				System.out.println("Denomination: " + denomination);
//				System.out.println("Year of Minting: " + yearOfMinting);
//				System.out.println("Current Value: " + currentValue);
//				System.out.println("Acquired Date: " + date);
				coins.add(new Coin(id, country, denomination, yearOfMinting, currentValue, date));
				
			}
			
			String query1="select max(id) from coins";
			ResultSet rs1=stmt.executeQuery(query1);
			rs1.next();
			counter=rs1.getInt(1);
			System.out.println("counter "+ counter);
			
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		finally {
		    try { if(rs != null) rs.close(); }
		    catch(Exception e) {
		    	System.out.println("result set not closed");
		    }
		    
		    try { if(stmt != null) stmt.close(); } 
		    catch(Exception e) {
		    	System.out.println("statement not closed");
		    }
		    
		    try { if(con != null) con.close(); } 
		    catch(Exception e) {
		    	System.out.println("connection not closed");
		    }
		}
		
		
	}
	
	
	public boolean addCoin( String country, int denomination, int yearOfMinting, double currentValue,
			LocalDate acquiredDate)
	{
		
			int id=++counter;
			Coin c=new Coin(id, country, denomination, yearOfMinting, currentValue, acquiredDate);
			c.setBitOfChangeArray(1);
			coins.add(c);
			System.out.println("coin added successfully");
			return true;
		
		

	}
	public void bulkAddCoinsFromFile()
	{
		try {
			Scanner sc =new Scanner( new File("coindata.txt"));
			while(sc.hasNext())
			{
				String line=sc.nextLine();
				String[]bulkCoinData=line.split(",");
				int id=++counter;
				String country=bulkCoinData[0];
				int denomination=Integer.parseInt(bulkCoinData[1]);
				int year=Integer.parseInt(bulkCoinData[2]);
				double currVal=Double.parseDouble(bulkCoinData[3]);
				LocalDate date=LocalDate.parse(bulkCoinData[4]);
				coins.add(new Coin(id,country,denomination,year,currVal,date));
			}
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			System.out.println("File not found");
		}
	}
	
	public boolean deleteCoin(int id)
	{
		for(Coin ref:coins)
		{
			if(ref.getId()==id)
			{
				deletedCoins.add(ref);
				ref.setBitOfChangeArray(2);
				coins.remove(ref);
				return true;
			}
		}
		return false;
	}
	
	public Coin getCoinById(int id)
	{
		for(Coin ref: coins)
		{
			if(ref.id==id)
			{
				return ref;
			}
		}
		return null;
	}
	
	public boolean updateCoinCountry(int id,String country)
	{
		Coin c1=getCoinById(id);
		if(c1!=null)
		{
			c1.setCountry(country);
			c1.setBitOfChangeArray(0);
			return true;
		}
		
		return false;
	}
	
	public boolean updateDenomination(int id,int denomination)
	{
		Coin c1=getCoinById(id);
		if(c1!=null)
		{
			c1.setDenomination(denomination);
			c1.setBitOfChangeArray(0);
			return true;
		}
		
		return false;
	}
	
	public boolean updateYearOfMinting(int id,int yearOfMinting)
	{
		Coin c1=getCoinById(id);
		if(c1!=null)
		{
			c1.setYearOfMinting(yearOfMinting);
			c1.setBitOfChangeArray(0);
			return true;
		}
		
		return false;
	}
	public boolean updateCurrentValue(int id,double currentValue)
	{
		Coin c1=getCoinById(id);
		if(c1!=null)
		{
			c1.setCurrentValue(currentValue);
			c1.setBitOfChangeArray(0);
			return true;
		}
		
		return false;
	}
	public boolean updateAcquiredDate(int id,LocalDate acquiredDate)
	{
		Coin c1=getCoinById(id);
		if(c1!=null)
		{
			c1.setAcquiredDate(acquiredDate);
			c1.setBitOfChangeArray(0);
			return true;
		}
		
		return false;
	}
	
	
	
	public void selectCoinsBasedOnCountry(String country)
	{
		ArrayList<Coin> sameCountryCoins=new ArrayList<Coin>(); 
		for(Coin ref:coins)
		{
			if(country.equalsIgnoreCase(ref.getCountry()))
			{
				sameCountryCoins.add(ref);
				System.out.println(ref);
			}
		}
	}
	public void selectCoinsBasedOnYearOfMinting(int year)
	{
		ArrayList<Coin> sameYearCoins=new ArrayList<Coin>(); 
		for(Coin ref:coins)
		{
			if(ref.getYearOfMinting()==year)
			{
				sameYearCoins.add(ref);
				System.out.println(ref);
			}
		}
	}
	
	public void sortAscBasedOnCurrentVal()
	{
		Collections.sort(coins,new Comparator<Coin>() {
			@Override
			public int compare(Coin o1, Coin o2) {
				return Double.compare(o1.getCurrentValue(), o2.getCurrentValue());
			}
		});
	}
	public void sortDscBasedOnCurrentVal()
	{
		Collections.sort(coins,new Comparator<Coin>() {
			@Override
			public int compare(Coin o1, Coin o2) {
				return Double.compare(o2.getCurrentValue(),o1.getCurrentValue());
			}

		});
	}
	
	
	public void searchBasedOnCountryAndDenomination(String country,int denomination)
	{
		for(Coin ref:coins)
		{
			if(country.equalsIgnoreCase(ref.getCountry()) && ref.getDenomination()==denomination )
			{
				System.out.println(ref);
			}
		}
	}
	
	public void searchBasedOnCountryAndYear(String country,int year)
	{
		for(Coin ref:coins)
		{
			if(country.equalsIgnoreCase(ref.getCountry()) && ref.getYearOfMinting()==year )
			{
				System.out.println(ref);
			}
		}
	}
	public void searchBasedOnCountryAndDenominationAndYear(String country,int denomination,int year)
	{
		for(Coin ref:coins)
		{
			if(country.equalsIgnoreCase(ref.getCountry()) && ref.getYearOfMinting()==year && ref.getDenomination()==denomination)
		
			{
				System.out.println(ref);
			}
		}
	}
	
	public void searchBasedOnAcquireDateAndCountry(String country,LocalDate date)
	{
		for(Coin ref:coins)
		{
			if(country.equalsIgnoreCase(ref.getCountry()) && date.equals(ref.getAcquiredDate()))
		
			{
				System.out.println(ref);
			}
		}
	}
	
	public void displayAllCoins()
	{
		for(Coin ref:coins)
		{
			System.out.println(ref);
		}
	}
	public boolean storeDataToDb()
	{
		Connection con=null;
		int response=0;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con=DriverManager.getConnection("jdbc:mysql://localhost:3306/coincollectiondb","root","777666@Pb");
			String updateQuery = "update coins set country=?, denomination=?, year_of_minting=?, current_value=?, acquired_date=? WHERE id=?";
			String deleteQuery="delete from coins where id=?";
			String insertQuery="insert into coins(id,country, denomination, year_of_minting, current_value, acquired_date) values(?,?,?,?,?,?)  ";
			
			
			for(Coin ref:deletedCoins)
			{
				
					PreparedStatement pstmt= con.prepareStatement(deleteQuery);
					pstmt.setInt(1, ref.getId());
					response=pstmt.executeUpdate();
					pstmt.close();
					
				
			}
			
			deletedCoins.clear();

			
			for(Coin ref: coins)
			{
				int [] changes=ref.getChanges();
			
				if(changes[1]==1)
				{
					PreparedStatement pstmt= con.prepareStatement(insertQuery);
					pstmt.setInt(1, ref.getId());
					pstmt.setString(2, ref.getCountry());
					pstmt.setInt(3,ref.getDenomination());
					pstmt.setInt(4,ref.getYearOfMinting());
					pstmt.setDouble(5, ref.getCurrentValue());
					
					
					LocalDate ld = ref.getAcquiredDate();
					pstmt.setDate(6, java.sql.Date.valueOf(ld));

					response=pstmt.executeUpdate();
					pstmt.close();
			
				}
				
				else if (changes[0]==1)
				{
					PreparedStatement pstmt= con.prepareStatement(updateQuery);
				
					pstmt.setString(1, ref.getCountry());
					pstmt.setInt(2,ref.getDenomination());
					pstmt.setInt(3,ref.getYearOfMinting());
					pstmt.setDouble(4, ref.getCurrentValue());	
					LocalDate ld = ref.getAcquiredDate();
					pstmt.setDate(5, java.sql.Date.valueOf(ld));
					pstmt.setInt(6, ref.getId());
					response=pstmt.executeUpdate();
					pstmt.close();
					
				}
				ref.resetChanges();
			}
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		finally {
		    try { if(con != null) con.close(); } catch(Exception e) {}
		}
		if(response!=0)
		{
			return true;
		}
		
		return false;
	}


}
