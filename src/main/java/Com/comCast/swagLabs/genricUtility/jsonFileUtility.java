package Com.comCast.swagLabs.genricUtility;

import java.io.FileNotFoundException;
import java.io.FileReader;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class jsonFileUtility {
	public String ReadDataFromJeson(String Key) throws Throwable {
	FileReader file =new FileReader(ipathConstant.jesonpath);
	JSONParser par = new JSONParser();
	Object obj = par.parse(file);
	JSONObject jobj=(JSONObject)obj;
	  String value = jobj.get(Key).toString();
	  return value;
	}
}
