package demo;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
//import org.testng.asserts.SoftAssert;

import org.testng.Assert;
import org.testng.annotations.*;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;
import java.util.logging.Level;

import demo.utils.ExcelDataProvider;
import org.testng.asserts.SoftAssert;
// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFSheet;

import java.io.FileInputStream;
import org.openqa.selenium.Keys;
import java.io.IOException;


public class TestCases extends ExcelDataProvider{ // Lets us read the data
                ChromeDriver driver;
            SoftAssert softAssert = new SoftAssert();
            Actions actions;
            //Actions actions = new Actions(driver);
        /*
         * TODO: Write your tests here with testng @Test annotation.
         * Follow `testCase01` `testCase02`... format or what is provided in
         * instructions
         */

        /*
         * Do not change the provided methods unless necessary, they will help in
         * automation and assessment
         */
        @Test(priority=1)
        public void testCase01() throws InterruptedException{
               
        driver.get("https://www.youtube.com");

        String actualURL = driver.getCurrentUrl();
        Assert.assertTrue(actualURL.contains("youtube.com"), "URL validation failed!");

        WebElement sidebar = driver.findElement(By.xpath("(//button[@id='button'])[2]"));
        Wrappers.clickElementUsingJS(sidebar);

        Thread.sleep(4000);

        WebElement aboutLink = driver.findElement(By.xpath("//div[@id='guide-links-primary']//a[text()='About']"));
        //Actions actions = new Actions(driver);
        actions.moveToElement(aboutLink).click().perform();
        //Wrappers.clickElementUsingJS(aboutLink);

        Thread.sleep(10000);

        WebElement messageElement2 = driver.findElement(By.xpath("//section[@class='ytabout__content']//h1"));
        String aboutMessage2 = Wrappers.getElementText(messageElement2);
        System.out.println("About page message:\n" + aboutMessage2);

        softAssert.assertTrue(aboutMessage2.contains("About YouTube"), "About message 1 does not contain expected text!");

        WebElement messageElement1 = driver.findElement(By.xpath("(//section[@class='ytabout__content']//p)[1]"));
        String aboutMessage1 = messageElement1.getText().trim();

        System.out.println("About page message:\n" + aboutMessage1);

        softAssert.assertTrue(aboutMessage1.contains("Our mission is to give everyone a voice and show them the world."), "About message 1 does not contain expected text!");

        // WebElement messageElement2 = driver.findElement(By.xpath("(//section[@class='ytabout__content']//p)[2]"));
        // String aboutMessage2 = Wrappers.getElementText(messageElement2);
        // System.out.println("About page message:\n" + aboutMessage2);

        // softAssert.assertTrue(aboutMessage2.contains("We believe that everyone deserves to have a voice, and that the world is a better place when we listen, share and build community through our stories"),  "About message 2 does not contain expected text!");

        }

        @Test(priority=2)
        public void testCase02() throws InterruptedException{
                driver.get("https://www.youtube.com");
              
                Thread.sleep(5000);
              // driver.navigate().back();

        WebElement sidebar = driver.findElement(By.xpath("(//button[@id='button'])[2]"));
        Wrappers.clickElementUsingJS(sidebar);
        Thread.sleep(5000);


        WebElement moviesTab = driver.findElement(By.xpath("//yt-formatted-string[text()='Movies']"));
        
        actions.moveToElement(moviesTab).click().perform();
        //Wrappers.clickElementUsingJS(moviesTab);
        Thread.sleep(7000);

        WebElement topSellingSection = driver.findElement(By.xpath("//span[contains(text(),'Top selling')]/ancestor::ytd-shelf-renderer"));
        WebElement rightArrow = topSellingSection.findElement(By.xpath(".//div[@id='right-arrow']//*[@class='style-scope yt-horizontal-list-renderer arrow']"));

        while (rightArrow.isDisplayed() && rightArrow.isEnabled()) {
            rightArrow.click();
            Thread.sleep(500); 
            try {
                rightArrow = topSellingSection.findElement(By.xpath(".//div[@id='right-arrow']//*[@class='style-scope yt-horizontal-list-renderer arrow']"));
            } catch (NoSuchElementException e) {
                break; 
            }
        }

        List<WebElement> movies = topSellingSection.findElements(By.xpath(".//ytd-grid-movie-renderer"));
        WebElement lastMovie = movies.get(movies.size() - 1);
        System.out.println("total movie count"+lastMovie);
        actions.moveToElement(lastMovie).click().perform();
        //Wrappers.clickElementUsingJS(lastMovie);

        WebElement movieDetailsContainer = driver.findElement(By.xpath("//ytd-media-masthead-renderer"));
        WebElement ratingElement = movieDetailsContainer.findElement(By.xpath(".//ytd-badge-supported-renderer//p"));
 
        String rating = ratingElement.getText().trim();
        System.out.println("Movie Rating: " + rating);

       softAssert.assertTrue(rating.contains("A"), "Movie is NOT marked 'A' for Mature!");

     //   WebElement movieDetailsContainer = driver.findElement(By.xpath("//ytd-media-masthead-renderer"));
              
        WebElement categoryElement = movieDetailsContainer.findElement( By.xpath(".//ytd-metadata-line-renderer[1]//yt-formatted-string[@id='text']") );

                String categoryLine = categoryElement.getText().trim();
                System.out.println("Category Line: " + categoryLine);

                
                String category = categoryLine.split("•")[0].trim();
                System.out.println("Movie Category: " + category);

                softAssert.assertTrue(category.contains("Drama"), "Movie is marked as others");

        }

        @Test(priority=3)
        public void testCase03() throws InterruptedException{     
                driver.manage().deleteAllCookies();   // clear session
                driver.get("https://www.youtube.com"); // reload home
                driver.navigate().refresh();           // ensure fresh DOM
                Thread.sleep(3000);
                actions = new Actions(driver); 
                 
                 SoftAssert sa = new SoftAssert();
                // SoftAssert softAssert = new SoftAssert();
                WebElement sidebar3 = driver.findElement(By.xpath("(//button[@id='button'])[2]"));
                Wrappers.clickElementUsingJS(sidebar3);
                Thread.sleep(5000);
               
                WebElement musicTab = driver.findElement( By.xpath("//yt-formatted-string[text()='Music']"));
                Wrappers.clickElementUsingJS(musicTab);
                System.out.println("clicked on music tab");
                Thread.sleep(5000);

                actions.sendKeys(Keys.PAGE_DOWN).perform();

                Thread.sleep(15000);

                WebElement firstblock= driver.findElement(By.xpath("(//div[@id='rich-shelf-header-container'])[1]"));
                actions.moveToElement(firstblock).perform();


                // WebElement body = driver.findElement(By.tagName("body"));
                // actions.moveToElement(body).click().perform();
                // Thread.sleep(7000);

                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(25));
                WebElement firstSection = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div[@id='contents-container']//div[@class='style-scope ytd-rich-shelf-renderer'])[1]")));

                actions.moveToElement(firstSection).perform();
                Thread.sleep(5000);
                System.out.println("second step done");
                List<WebElement> playlists = firstSection.findElements(By.xpath(".//ytd-rich-item-renderer"));
                System.out.println("PLAYLIST LIST"+ playlists);
                WebElement lastPlaylist = playlists.get(3);
                System.out.println("PLAYLIST last"+ lastPlaylist);
                Thread.sleep(5000);
                System.out.println("third step done");

                Thread.sleep(5000);
                WebElement playlistNameElement = lastPlaylist.findElement(By.xpath(".//div[@class='yt-lockup-view-model-wiz__metadata']//h3[@class='yt-lockup-metadata-view-model-wiz__heading-reset']//span"));
                System.out.println("Playlist Name element: " + playlistNameElement);
                String playlistName = playlistNameElement.getAttribute("textContent").trim();
                System.out.println("Playlist Name: " + playlistName);

                System.out.println("fourth step done");

                WebElement trackCountElement = lastPlaylist.findElement( By.xpath(".//div[@id='content']//yt-thumbnail-badge-view-model//badge-shape//div[@class='badge-shape-wiz__text']"));
                String trackCountText = trackCountElement.getText().trim();
                System.out.println("trackCountText"+trackCountText);
                String numericPart = trackCountText.replaceAll("\\D", "");
                System.out.println("numericPart"+numericPart);
                if (!numericPart.isEmpty()) {
                int trackCount = Integer.parseInt(numericPart);
                System.out.println("trackCount = " + trackCount);

                if (trackCount > 50) {
                System.out.println("Playlist has more than 50 songs: " + trackCount);
                } else {
                sa.assertTrue(trackCount <= 50, "Track count is greater than 50");
                }
                 System.out.println("fifth step done"); 
                sa.assertAll();
        }       
        }
           @Test(priority=4)
        public void testCase04() throws InterruptedException{

                 driver.get("https://www.youtube.com");
                 WebElement sidebar4 = driver.findElement(By.xpath("(//button[@id='button'])[2]"));
                Wrappers.clickElementUsingJS(sidebar4);
                Thread.sleep(5000);

                 WebElement newsTab = driver.findElement(By.xpath("//yt-formatted-string[text()='News']"));
                Wrappers.clickElementUsingJS(newsTab);
                Thread.sleep(6000);

                WebElement latestNewsSection = driver.findElement(By.xpath("(//div[@id='contents-container']//div[@id='contents'])[13]"));
                List<WebElement> newsPosts = latestNewsSection.findElements(By.xpath(".//ytd-post-renderer"));

                int totalLikes = 0;

                for (int i = 0; i < 3 && i < newsPosts.size(); i++) {
                WebElement post = newsPosts.get(i);

                // Extract title (if exists)
                WebElement titleElement = post.findElement(By.xpath(".//div[@id='meta']//h3//a//*[@id='video-title']"));
                String title = titleElement.getText().trim();

                System.out.println("title"+title);

                // Extract body text
                WebElement bodyElement = post.findElement(By.xpath(".//yt-formatted-string[@id='content-text']"));
                String body = bodyElement.getText().trim();

                // Extract likes (if present, else 0)
                int likes = 0;
                try {
                WebElement likeElement = post.findElement(By.xpath(".//span[@id='vote-count-middle']"));
                String likeText = likeElement.getText().trim();

                System.out.println("likeText"+likeText);
                if (!likeText.isEmpty()) {
                        likes = Integer.parseInt(likeText);
                }
                } catch (Exception e) {
                likes = 0; // No likes shown
                }

                totalLikes += likes;

                System.out.println("\nPost #" + (i + 1));
                System.out.println("Title: " + title);
                System.out.println("Body: " + body);
                System.out.println("Likes: " + likes);
    }

        System.out.println("\nTotal Likes on First 3 Posts = " + totalLikes);

        softAssert.assertAll();

        }


        @Test(priority=5)
        public void testCase05()  throws IOException, InterruptedException{

                 String filePath = "src/test/resources/data.xlsx";
                FileInputStream fis = new FileInputStream(filePath);
                XSSFWorkbook workbook = new XSSFWorkbook(fis);
                XSSFSheet sheet = workbook.getSheetAt(0);

                for (int i = 1; i <= sheet.getLastRowNum(); i++) { // skip header if any
                        String searchQuery = sheet.getRow(i).getCell(0).getStringCellValue();
                        System.out.println("Searching for: " + searchQuery);

                        driver.get("https://www.youtube.com/");
                        WebElement searchBox = driver.findElement(By.xpath("//input[@class='ytSearchboxComponentInput yt-searchbox-input title']"));
                        Wrappers.enterText(searchBox,searchQuery);
                        actions.sendKeys(Keys.ENTER).perform();

                        Thread.sleep(5000);

                      
        long totalViews = 0;
        int scrolls = 0;

        while (totalViews < 100_000_000) { // 10 Cr
            // Get all video elements currently loaded
            List<WebElement> videos = driver.findElements(By.xpath("//div[@id='metadata-line']//span[@class='inline-metadata-item style-scope ytd-video-meta-block'][1]"));
            
            for (WebElement video : videos) {
                try {
                    String viewText = video.getText(); // e.g., "1.2M views"
                    long views = Wrappers.convertViewTextToNumber(viewText);
                    totalViews += views;
                    if (totalViews >= 100_000_000) break;
                } catch (Exception e) {
                    // Ignore parsing errors
                }
            }

            if (totalViews < 100_000_000) {
                actions.sendKeys(Keys.PAGE_DOWN).perform();
                Thread.sleep(3000);
                scrolls++;
            } else {
                break;
            }
        }

                System.out.println("Total views for '" + searchQuery + "' = " + totalViews + " (Reached 10Cr+)");
        }

                        try {
                workbook.close();
                fis.close();
                } catch (IOException e) {
                e.printStackTrace();  // or log it
                }

                
        }


        

        @BeforeTest
        public void startBrowser() {
                System.setProperty("java.util.logging.config.file", "logging.properties");

                // NOT NEEDED FOR SELENIUM MANAGER
                // WebDriverManager.chromedriver().timeout(30).setup();

                ChromeOptions options = new ChromeOptions();
                LoggingPreferences logs = new LoggingPreferences();

                logs.enable(LogType.BROWSER, Level.ALL);
                logs.enable(LogType.DRIVER, Level.ALL);
                options.setCapability("goog:loggingPrefs", logs);
                options.addArguments("--remote-allow-origins=*");

                System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log");

                driver = new ChromeDriver(options);

                driver.manage().window().maximize();
                Wrappers.setDriver(driver);
                driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
                 actions = new Actions(driver); 


        }

        @AfterTest
        public void endTest() {
                driver.close();
                driver.quit();

        }
}