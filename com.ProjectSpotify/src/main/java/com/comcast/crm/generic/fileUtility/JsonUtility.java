package com.comcast.crm.generic.fileUtility;

import java.io.FileNotFoundException;
import java.io.FileReader;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class JsonUtility {
	public String getDataFromJsonFile(String key) throws Exception {
		FileReader fileR =new FileReader("./configAppData/appCommonData.json");
		//read common data from json file
		//step1: parse json physical file in to java object using JSONParse class
		JSONParser parser= new JSONParser();
	   Object obj=parser.parse(fileR);
	
	//convert java object to json object using downcasting
	JSONObject map = (JSONObject) obj;
	String data =(String) map.get(key);
	return data;
			
	}

}
