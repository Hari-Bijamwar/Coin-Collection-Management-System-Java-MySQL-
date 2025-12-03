package jdbc;

import java.time.LocalDate;
import java.util.Scanner;

public class Test {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		CoinDao coinDao=CoinDao.getRef();
		coinDao.connectSql();

		while(true)
		{
			System.out.println("1.display all");
			System.out.println("2.Add Coin");
			System.out.println("3.delete Coin");
			System.out.println("4.Update coin");
			System.out.println("5.categorize coins based on country,year of minting");
			System.out.println("6.sort based on current value");
			System.out.println("7.search coins");
			int choice=sc.nextInt();
			switch(choice)
			{
				case 1:
					coinDao.displayAllCoins();
					break;
				case 2:
//					System.out.println("Enter id");
//					int id=sc.nextInt();
					do
					{
						
		
					System.out.println("1.Enter single coin");
					System.out.println("2.Bulk data from file");
					choice=sc.nextInt();
					switch(choice)
					{
					case 1:
						sc.nextLine();
						System.out.println("Enter country");
						String country=sc.nextLine();
						System.out.println("Enter denomination");
						int denomination=sc.nextInt();
						System.out.println("Enter year of minting");
						int year=sc.nextInt();
						System.out.println("Enter current value");
						double currValue=sc.nextDouble();
						
						System.out.print("Enter acquired date (yyyy-MM-dd): ");
						String dateStr = sc.next();
						LocalDate date = LocalDate.parse(dateStr);
						if(coinDao.addCoin( country,  denomination,  year,  currValue,date))
						{
							System.out.println("coin added successfully");
						}
						else
						{
							System.out.println("duplicate id , !!  provide new id");
						}
						
						break;
					case 2:
						coinDao.bulkAddCoinsFromFile();
						System.out.println("Coins added successfully");
						break;
					default:
						System.out.println("Enter valid choice");
					}
					System.out.println("press 1 to add more coins");
					int continueFlag=sc.nextInt();
					if(continueFlag!=1)
					{
						break;
					}
					
					
					}while(true);
					
					break;
					
				case 3:
					System.out.println("Enter id");
					int id=sc.nextInt();
					if(coinDao.deleteCoin(id))
					{
						System.out.println("Coin deleted successfully");
					}
					else
					{
						System.out.println("Coin with Entered id doesnt exist");
					}
					break;
				case 4:
				do
				{
					System.out.println("1.update country");
					System.out.println("2.update denomination");
					System.out.println("3.update year of minting");
					System.out.println("4.current value");
					System.out.println("5.acquired date");
					choice=sc.nextInt();
					System.out.println("Enter id");
					id=sc.nextInt();
					boolean updateInfoFlag=false;
			
					switch(choice)
					{
					case 1:
						sc.nextLine();
						System.out.println("Enter new country");
						String country=sc.nextLine();
						updateInfoFlag=coinDao.updateCoinCountry(id, country);
						break;
					case 2:
						System.out.println("Enter new denomination");
						int denomination=sc.nextInt();
						updateInfoFlag=coinDao.updateDenomination(id, denomination);
						break;
					case 3:
						System.out.println("Enter new year of minting");
						int year=sc.nextInt();
						updateInfoFlag=coinDao.updateYearOfMinting(id, year);
						break;
					case 4:
						System.out.println("Enter new current value");
						double currValue=sc.nextDouble();
						updateInfoFlag=coinDao.updateCurrentValue(id, currValue);
						break;
					case 5:
						System.out.println("Enter new  acquired date (yyyy-MM-dd): ");
						String dateStr = sc.next();
						LocalDate date = LocalDate.parse(dateStr);
						updateInfoFlag=coinDao.updateAcquiredDate(id, date);
						break;
					default:
						System.out.println("Enter valid choice");
						break;
						
					}
					
					if(updateInfoFlag)
					{
						System.out.println("Coin info updated successfully");
					}
					else
					{
						System.out.println("Failed to update info of coin");
					}
					System.out.println("do you want to update more then press 1");
					int continueFlag=sc.nextInt();
					if(continueFlag!=1)
					{
						break;
					}
					
				}while(true);
				
				break;
				
				
				case 5:
					do
					{
						System.out.println("1.categorize based on country");
						System.out.println("2.categorize based on year");
						choice=sc.nextInt();
					switch(choice)
					{
						case 1:
							sc.nextLine();
							System.out.println("Enter country");
							String country=sc.nextLine();
							coinDao.selectCoinsBasedOnCountry(country);
							break;
						case 2:
							System.out.println("Enter year");
							int year=sc.nextInt();
							coinDao.selectCoinsBasedOnYearOfMinting(year);
							break;
						default:
							System.out.println("Enter valid choice");
							break;
					}
					
					System.out.println("Do you want to categorize more then press 1");
					int continueFlag=sc.nextInt();
					if(continueFlag!=1)
					{
						break;
					}
					}while(true);
					
					break;
					
				case 6:
					do
					{
						System.out.println("1.Ascending");
						System.out.println("2.Descending");
						choice=sc.nextInt();
						switch(choice)
						{
						case 1:
							coinDao.sortAscBasedOnCurrentVal();
							break;
						case 2:
							coinDao.sortDscBasedOnCurrentVal();
							break;
						default:
							System.out.println("Enter valid choice");
						}
						
						System.out.println("Do you want to sort more then press 1");
						int continueFlag=sc.nextInt();
						if(continueFlag!=1)
						{
							break;
						}
					}while(true);
					break;
					
				case 7:
					do
					{

					System.out.println("1.search based on Country + Denomination");
					System.out.println("2.search based on Country + Year of minting");
					System.out.println("3.search based on Country + Denomination + Year of minting");
					System.out.println("4.search based on Country + Acquired date");
					choice=sc.nextInt();
					sc.nextLine();
					System.out.println("Enter country");
					String country=sc.nextLine();
					switch(choice)
					{
					case 1:
						System.out.println("Enter denomination");
						int denomination=sc.nextInt();
						coinDao.searchBasedOnCountryAndDenomination(country, denomination);
						break;
					case 2:
						System.out.println("Enter year of minting");
						int year=sc.nextInt();
						coinDao.searchBasedOnCountryAndYear(country, year);
						break;
					case 3:
						System.out.println("Enter denomination");
						denomination=sc.nextInt();
						System.out.println("Enter year of minting");
						year=sc.nextInt();
						coinDao.searchBasedOnCountryAndDenominationAndYear(country, denomination, year);
						break;
					case 4:
						System.out.println("Enter acquired date in format yyyy-mm-ddd");
						String dateStr=sc.nextLine();
						LocalDate date=LocalDate.parse(dateStr);
						coinDao.searchBasedOnAcquireDateAndCountry(country, date);
						break;
					
					default:
						System.out.println("Enter valid choice");
					
					}
					
					System.out.println("Do you want to search more then press 1");
					int continueFlag=sc.nextInt();
					if(continueFlag!=1)
					{
						break;
					}
					} while(true);
					break;
					
			}
		}
	}

}
