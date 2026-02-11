package com.arnab.driver;

import com.arnab.utils.PropertyUtil;
import io.github.bonigarcia.wdm.WebDriverManager;
import jdk.internal.org.jline.terminal.TerminalBuilder;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class DriverFactory {
    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    //preventing parallel usage of driver factory rather ensuring static way to access it
    private DriverFactory() {
    }

    public static void initDriver() {
        String browser = PropertyUtil.getProperty("browser");
        String executionMode = PropertyUtil.getProperty("executionMode");

        if (executionMode.equalsIgnoreCase("docker")) {
            System.out.println("Docker driver has been initialized");
            initDockerDriver(browser);

        }
        else  {
            System.out.println("local browser has been initialized");
            initLocalDriver(browser)         ;
        }

        getDriver().manage().window().maximize();
        getDriver().get(PropertyUtil.getProperty("baseUrl"));
    }

    public static void initLocalDriver(String browser) {
        //String browser = PropertyUtil.getProperty("browser");

        switch (browser.toLowerCase()) {
//            case "docker_chrome":
//              driver.set( WebDriverManager.chromedriver().browserInDocker().enableVnc().enableRecording().create());
//              break;

            case "chrome":
                WebDriverManager.chromedriver().setup();
                driver.set(new ChromeDriver());
                break;

            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                driver.set(new FirefoxDriver());
                break;

            case "edge":
                WebDriverManager.edgedriver().setup();
                driver.set(new EdgeDriver());
                break;

            default:
                throw new RuntimeException("Unsupported browser: " + browser);
        }


    }

    private static void initDockerDriver(String browser) {

        switch (browser.toLowerCase()) {

            case "chrome":
                driver.set(
                        WebDriverManager.chromedriver()
                                .browserInDocker()
                                .create()
                );
                break;

            case "firefox":
                driver.set(
                        WebDriverManager.firefoxdriver()
                                .browserInDocker()
                                .create()
                );
                break;

            default:
                throw new RuntimeException("Unsupported browser for Docker: " + browser);
        }
    }



    public static WebDriver getDriver() {
        return driver.get();
    }

    public static void quitDriver() {
        if (driver.get() != null) {
            driver.get().quit();
            driver.remove();
        }
    }
}
