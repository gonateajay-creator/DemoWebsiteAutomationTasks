package Utilities;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {

Properties prop;

public ConfigReader()
{

try
{

FileInputStream fis = new FileInputStream("src/test/resources/config/config.properties");

prop = new Properties();
prop.load(fis);

}

catch(Exception e)
{

System.out.println(e.getMessage());

}

}

public String getBrowser()
{

return prop.getProperty("browser");

}

public String getUrl()
{

return prop.getProperty("url");

}
}