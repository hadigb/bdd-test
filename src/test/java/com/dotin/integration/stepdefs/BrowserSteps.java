package com.dotin.integration.stepdefs;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.commons.lang3.StringUtils;
import org.joda.time.DateTime;
import org.openqa.selenium.By;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;

import java.net.URI;
import java.net.URISyntaxException;
import java.time.Duration;
import java.util.*;
import java.util.function.Function;
import java.util.function.Supplier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

/**
 * @author h.ghahramanzadeh on  12/24/2025 
 */
public class BrowserSteps extends CucumberSpringBootTest {
    private static final Logger logger = LoggerFactory.getLogger(BrowserSteps.class);

    protected WebDriver driver;
    String cookieKey;
    private static final int TIMEOUT_IN_SECONDS = 5;
    private static final int PUllING_INTERVAL_IN_SECONDS = 1;
    private static final int COOKIE_TTL_IN_MINUTES = 1;

    @Value("${selenium.show.browser:true}")
    private Boolean showBrowser;

    @Before(value = "@BrowserSteps")
    public void initializeDriver() {
        logger.debug("Starting BrowserSteps");

        startBrowser(getGeneralOptions());

    }

    @Before(value = "@MobileBrowserSteps")
    public void initializeMobileDriver() {
        logger.debug("Starting MobileBrowserSteps");
        ChromeOptions options = getGeneralOptions();
        Map<String, String> mobileEmulation = new HashMap<>();
        mobileEmulation.put("deviceName", "Nexus 5");
        options.setExperimentalOption("mobileEmulation", mobileEmulation);
        startBrowser(options);
    }


    @After(value = "@BrowserSteps")
    public void closeDesktopBrowser() {
        closeBrowser();
        logger.debug("End BrowserSteps");
    }

    @After(value = "@MobileBrowserSteps")
    public void closeMobileBrowser() {
        closeBrowser();
        logger.debug("End MobileBrowserSteps");
    }

    public void delayElementToBeDisplayed(By by) {
        new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(TIMEOUT_IN_SECONDS))
                .pollingEvery(Duration.ofSeconds(PUllING_INTERVAL_IN_SECONDS))
                .ignoring(NoSuchElementException.class)
                .until((Function<WebDriver, Object>) driver -> driver.findElement(by).isDisplayed());
    }

    public void delayElementToBeEnabled(By by) {

        new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(TIMEOUT_IN_SECONDS))
                .pollingEvery(Duration.ofSeconds(PUllING_INTERVAL_IN_SECONDS))
                .ignoring(NoSuchElementException.class)
                .until((Function<WebDriver, Object>) driver -> driver.findElement(by).isEnabled());

    }

    public void delayElementToHasValue(By by, String key, String value) {

        new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(TIMEOUT_IN_SECONDS))
                .pollingEvery(Duration.ofSeconds(PUllING_INTERVAL_IN_SECONDS))
                .ignoring(NoSuchElementException.class)
                .until((Function<WebDriver, Object>) driver -> driver.findElement(by).getAttribute(key).contains(value));

    }

    public void delayWithCondition(Supplier<Boolean> condition) {
        new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(TIMEOUT_IN_SECONDS))
                .pollingEvery(Duration.ofSeconds(PUllING_INTERVAL_IN_SECONDS))
                .ignoring(NoSuchElementException.class)
                .until((Function<WebDriver, Object>) driver -> condition);

    }

    public WebElement waitElementToBeVisible(By by) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(TIMEOUT_IN_SECONDS));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(by));
    }

    public WebElement waitElementToBeClickable(By by) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(TIMEOUT_IN_SECONDS));
        return wait.until(ExpectedConditions.elementToBeClickable(by));
    }

    public void addCookie(String key, String value) {
        cookieKey = key;
        Cookie seleniumTestCookie = new Cookie(key, value, "/", new DateTime().plusMinutes(COOKIE_TTL_IN_MINUTES).toDate());
        driver.get(baseUrl());
        driver.manage().addCookie(seleniumTestCookie);
    }

    public void deleteCookie(String key) {
        driver.get(baseUrl());
        Set<Cookie> cookies = driver.manage().getCookies();
        List<Cookie> cookie = cookies.stream().filter(c -> Objects.equals(c.getName(), key)).toList();
        logger.info("found {} cookie with key: {}", cookie.size(), key);
        cookie.forEach(c -> driver.manage().deleteCookie(c));
    }

    public void openPage(URI uri) {
        driver.get(uri.toString());
    }

    public String getPageTitle() {
        String title = driver.getTitle();
        logger.info("current page title is {}", title);
        return title;
    }

    public String getPageUri() {
        String uri = driver.getCurrentUrl();
        logger.info("current uri is {}", uri);
        return uri;
    }

    public void clickFieldWithId(String id) {

        logger.info("clicking field with id {}", id);
        waitElementToBeClickable(By.id(id)).click();
    }

    public void clickFieldWithName(String name) {
        driver.findElement(new By.ByName(name)).click();
    }

    public void fillField(By by, String value) {
        logger.info("fill field with id {} value {}", by.toString(), value);
        driver.findElement(by).sendKeys(value);
    }


    public void submitForm() {
        WebElement submitFormInput = findElement("input", "submit")
                .orElseGet(() -> findElement("button", "submit").orElseThrow(() -> new RuntimeException("NO_SUCH_ELEMENT")));
        submitFormInput.submit();
    }

    private Optional<WebElement> findElement(String tagName, String elementType) {
        return driver.findElements(By.tagName(tagName)).stream().filter(p -> Objects.equals(p.getDomAttribute("type"), elementType)).findFirst();
    }


    public void submitButtonWithId(String id) {
        driver.findElement(new By.ById(id)).submit();
    }

    public void clickButtonWithId(String id) {
        driver.findElement(new By.ById(id)).click();
    }

    public WebElement findElement(By by) {
        return driver.findElement(by);
    }

    public String getPageSource() {
        return driver.getPageSource();
    }

    private ChromeOptions getGeneralOptions() {
        ChromeOptions options = new ChromeOptions();

        //this option added to bypass insure certificate
        options.setAcceptInsecureCerts(true);

        options.addArguments("--force-dark-mode");

        if (!showBrowser) {
            options.addArguments("--headless=new");
        }
        return options;
    }

    private void startBrowser(ChromeOptions options) {
        //add web driver for test
        System.setProperty("webdriver.chrome.driver", "driver/selenium-chrome-driver-4.27.0.jar");
        System.setProperty("webdriver.http.factory", "jdk-http-client");
        System.setProperty("https.protocols", "TLSv1.2,TLSv1.3");

        logger.debug("Starting WebDriverManager");
        WebDriverManager.chromedriver().setup();
        logger.debug("end WebDriverManager");

        //start chrome
        logger.debug("Starting ChromeDriver");
        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        logger.debug("end ChromeDriver");
    }

    private void closeBrowser() {
        if (StringUtils.isNotEmpty(cookieKey)) {
            deleteCookie(cookieKey);
        }
        driver.quit();
    }

    @Given("user open {string} page")
    public void open_page(String pageUri) throws URISyntaxException {
        openPage(new URI(pageUri));
    }

    @Given("cookie with key {string} and value {string} exist")
    public void set_cookie(String key, String value) {
        addCookie(key, value);
    }

    @When("user submits form")
    public void submit_form() {
        submitForm();
    }

    @When("user enters {string} into {string} field")
    public void enter_field_data(String value, String fieldName) {
        fillField(By.name(fieldName), value);
    }

    @Then("user should be navigated to {string} page")
    public void check_page_name(String pageName) {
        logger.info("check page title is {}", pageName);
        new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(TIMEOUT_IN_SECONDS))
                .pollingEvery(Duration.ofSeconds(PUllING_INTERVAL_IN_SECONDS))
                .ignoring(NoSuchElementException.class)
                .until((Function<WebDriver, Object>) driver -> driver.getTitle().equals(pageName));
    }

    @Then("user should not see {string} page")
    public void user_not_see_page(String pageName) {
        logger.info("check page title is {}", pageName);
        assertNotEquals(pageName, getPageTitle());
    }

    @Then("user should see text {string}")
    public void user_see_text(String message) {
        delayWithCondition(() -> StringUtils.isNotEmpty(this.findElement(By.id("text")).getText()));
        assertEquals(message, this.findElement(By.id("text")).getText());
    }

    @Then("user should see massage {string}")
    public void user_see_message(String message) {
        delayWithCondition(() -> StringUtils.isNotEmpty(this.findElement(By.id("message")).getText()));
        assertEquals(message, this.findElement(By.id("message")).getText());
    }

}
