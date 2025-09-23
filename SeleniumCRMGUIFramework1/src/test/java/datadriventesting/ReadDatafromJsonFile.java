package datadriventesting;

import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class ReadDatafromJsonFile {

	public static void main(String[] args) throws Throwable, IOException, ParseException {
     
		//step1: parse Json physical file in to java object using JsonParse Class
		JSONParser parser=new JSONParser();
		Object obj = parser.parse(new FileReader("D:\\User\\Desktop\\ExcelFile\\commondata2.json"));
		
		//step2: passing object to JSONObject(downcasting) , that i can easily capturing the data from JSONOBJECT using get method
		JSONObject map=(JSONObject)obj;
		
		//step3: get the value from JSON file using key
		System.out.println(map.get("url"));
		System.out.println(map.get("password"));
		
	}
	

}
