package KiranTest.Data;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public class DataReader {

	public List<HashMap<String, String>> jsonDatatoMap(String path) throws IOException
	{
		
		String jsonData = FileUtils.readFileToString(new File(path), StandardCharsets.UTF_8);

		//jackson
		
		ObjectMapper map=new ObjectMapper();
		
	List<HashMap<String,String>> data=	map.readValue(jsonData, new TypeReference<List <HashMap< String,String>>>(){});
		
		return data;
		
	}
	
	
	
	
	
	
	
	
	
}
