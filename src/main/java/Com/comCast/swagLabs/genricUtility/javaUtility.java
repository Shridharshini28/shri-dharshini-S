package Com.comCast.swagLabs.genricUtility;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Random;
import java.util.UUID;
import org.apache.poi.hpsf.Date;
public class javaUtility {	
//To Get a Random Number
public int getRandomnumber() {
	Random ran=new Random();
	int random_num=ran.nextInt(2000);
	return random_num;
}
//To Get the System date
public String getSystemData() {
	Date date=new Date();
	String System_date = date.toString();
	return System_date;
}
//To Current Date in required format
public String getcurrentDate() {
	Date date=new Date();
	SimpleDateFormat sdf=new SimpleDateFormat("dd-MM-yyyy");
	String format = sdf.format(date);
	return format;	
}
//To get date in required format
public String getCurrentDatewithRequired_date(int days) {
	Date date=new Date();
	SimpleDateFormat sid=new SimpleDateFormat("dd-MM-yyyy");
	String formatdata = sid.format(date);
	Calendar cal = sid.getCalendar();
	cal.add(Calendar.DAY_OF_MONTH, days);
	String DataRequired = sid.format(cal.getTime());
	return DataRequired;
}
//To get a 10 dight random number
public Long getTenDigitRandomnum() {
	Random ran= new Random();
	Long number=(long)(10000000000L+(ran.nextDouble()*9999999999L));
	return number;
}
public String getRandomData() {
	UUID data=UUID.randomUUID();
	String ranData = data.toString().replaceAll("[^a-zA-Z]", "");
	return ranData;
}
public String getCurrentDateWithTime() {
	Date date=new Date();
	SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy-mm-ss");
	String currentdata = sdf.format(date);
	return currentdata;
}

















}
