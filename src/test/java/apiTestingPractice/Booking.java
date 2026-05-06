package apiTestingPractice;
import apiTestingPractice.BookingDates;

public class Booking  {
	//Remember to give private access modifier
	//remember to use names same as given in json
	private String firstname;
	private String lastname;
	private int  totalPrice;
	private boolean depositpaid;


	private BookingDates bookingdate = new BookingDates();
	private String additionalneeds;
	
	//mandatory empty constructor
	public Booking()
	{
		
	}
	//getter setter with exact matching names (camel case) 
	public void setBookingdates(BookingDates dates)
	{
		this.bookingdate=dates;
		
	}
	//Setters getters both are mandatory
	public BookingDates getbookingdates ()
	{
		return bookingdate;
		
	}
	public void setFirstname(String fname)
	{
		this.firstname=fname;
	}
	
	public String getFirstName()
	{
		return firstname;
	}
	public void setLastname(String lname)
	{
		this.lastname=lname;
	}
	public String getLastname( )
	{
		 return lastname;
	}
	
	public void setTotalprice(int totalPrice)
	{
		this.totalPrice=totalPrice;
	}
	public int getTotalPrice() {
		return totalPrice;
	}
	
	public void setAdditionalneeds(String additionalneeds)
	{
		this.additionalneeds=additionalneeds;
	}
	public String getAdditionalneeds( ) {
		return additionalneeds ;
	}
	
	public void setDepositpaid(boolean depositpaid)
	{
		this.depositpaid=depositpaid;
	}
	//boolean fields - getter becomes is 
	public boolean isDepositpaid() {
		return depositpaid;
	}
}
