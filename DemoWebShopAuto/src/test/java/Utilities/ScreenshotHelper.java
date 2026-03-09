//package Utilities;
//
//import java.io.File;
//import org.openqa.selenium.OutputType;
//import org.openqa.selenium.TakesScreenshot;
//import org.openqa.selenium.io.FileHandler;
//
//public class ScreenshotHelper {
//
//public static void takeScreenshot() throws Exception
//{
//
//TakesScreenshot ts = (TakesScreenshot) DriverFactory.driver;
//
//File src = ts.getScreenshotAs(OutputType.FILE);
//
//File dest = new File("screenshot.png");
//
//FileHandler.copy(src, dest);
//
//}
//
//}