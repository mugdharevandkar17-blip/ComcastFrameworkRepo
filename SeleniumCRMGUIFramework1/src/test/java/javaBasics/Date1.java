package javaBasics;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class Date1 {

	
	public static void main(String[] args) {
		Date obj=new Date();
		//===To get date with all info===
		System.out.println(obj.toString());
		
		SimpleDateFormat sim=new SimpleDateFormat("dd-MM-yyyy");
		String actd = sim.format(obj);
		System.out.println(actd);
		
		Calendar cal=sim.getCalendar();
		cal.add(Calendar.DAY_OF_MONTH,30);
		String dataRequires = sim.format(cal.getTime());
		System.out.println(dataRequires);
		
		
	}

}
