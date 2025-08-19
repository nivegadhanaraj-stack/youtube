package demo.wrappers;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Wrappers {
   private static WebDriver driver;

    public static void setDriver(WebDriver driverRef) {
        driver = driverRef;
    }

    public static void clickElement(WebElement element) {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(element));
            element.click();
            System.out.println("Clicked on element: " + element);
        } catch (Exception e) {
            System.err.println("Error clicking element: " + e.getMessage());
        }
    }

    public static void enterText(WebElement element, String text) {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOf(element));
            element.clear();
            element.sendKeys(text);
            System.out.println("Entered text: " + text);
        } catch (Exception e) {
            System.err.println("Error entering text: " + e.getMessage());
        }
    }

    public static String getElementText(WebElement element) {
        try {
            return new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOf(element)).getText();
        } catch (Exception e) {
            System.err.println("Error getting text: " + e.getMessage());
            return null;
        }
    }

    public static void clickElementUsingJS(WebElement element) {
        try{
    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
     ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        }
        catch(Exception e){
            System.err.println("Error entering text: " + e.getMessage());
        }
}

    public static long convertViewTextToNumber(String viewText) {
    viewText = viewText.replace("views", "").trim().toUpperCase();
    double num = 0;

    if (viewText.endsWith("K")) {
        num = Double.parseDouble(viewText.replace("K", "")) * 1_000;
    } else if (viewText.endsWith("M")) {
        num = Double.parseDouble(viewText.replace("M", "")) * 1_000_000;
    } else if (viewText.endsWith("B")) {
        num = Double.parseDouble(viewText.replace("B", "")) * 1_000_000_000;
    } else {
        num = Double.parseDouble(viewText.replaceAll("[^0-9]", ""));
    }

    return (long) num;
}
}

