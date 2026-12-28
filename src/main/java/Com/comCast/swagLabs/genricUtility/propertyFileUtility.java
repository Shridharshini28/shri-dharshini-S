package Com.comCast.swagLabs.genricUtility;

import java.io.FileInputStream;
import java.util.Properties;

public class propertyFileUtility {
public String readDataFromPropertyfile(String key) throws Throwable {
	FileInputStream file=new FileInputStream(ipathConstant.propertypath);
	Properties prop=new Properties();
	prop.load(file);
	String value = prop.getProperty(key);
	return value;
}

}
