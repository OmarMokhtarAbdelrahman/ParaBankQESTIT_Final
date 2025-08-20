package accountCreationFeature;

import Utils.BaseTest;
import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;

public class Screenshot extends BaseTest {

    @After
    public void takeScreenshotOnSuccess(Scenario scenario) {
        try {
            if (driver != null && !scenario.isFailed()) {   // only take screenshot if success
                File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

                // create screenshots folder if missing
                File screenshotsDir = new File(System.getProperty("user.dir") + "/screenshots/");
                if (!screenshotsDir.exists()) {
                    screenshotsDir.mkdirs();
                }

                String fileName = scenario.getName().replaceAll(" ", "_") + "_" + System.currentTimeMillis() + ".png";
                File destFile = new File(screenshotsDir, fileName);

                FileUtils.copyFile(srcFile, destFile);
                System.out.println("✅ Screenshot saved: " + destFile.getAbsolutePath());
            } else {
                System.out.println("⚠️ Screenshot skipped (either driver is null or scenario failed).");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        tearDown();
    }
}
