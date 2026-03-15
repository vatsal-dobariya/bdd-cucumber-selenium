package com.vatsal.pages;

import com.vatsal.utils.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class InventoryPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    @FindBy(className = "title")
    private WebElement pageTitle;

    @FindBy(className = "inventory_item")
    private List<WebElement> productItems;

    @FindBy(css = ".inventory_item_name")
    private List<WebElement> productNames;

    @FindBy(css = ".inventory_item_price")
    private List<WebElement> productPrices;

    @FindBy(id = "react-burger-menu-btn")
    private WebElement menuButton;

    @FindBy(id = "logout_sidebar_link")
    private WebElement logoutLink;

    public InventoryPage() {
        this.driver = DriverManager.getDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public boolean isOnDashboard() {
        try {
            return wait.until(ExpectedConditions.visibilityOf(pageTitle))
                       .getText().equalsIgnoreCase("Products");
        } catch (Exception e) {
            return false;
        }
    }

    public String getPageTitle() {
        return wait.until(ExpectedConditions.visibilityOf(pageTitle)).getText();
    }

    public int getProductCount() {
        return productItems.size();
    }

    public boolean allProductNamesVisible() {
        return productNames.stream().allMatch(el -> el.isDisplayed() && !el.getText().isEmpty());
    }

    public boolean allProductPricesVisible() {
        return productPrices.stream().allMatch(el -> el.isDisplayed() && !el.getText().isEmpty());
    }

    public void addFirstProductToCart() {
        List<WebElement> addButtons = driver.findElements(By.cssSelector(".btn_inventory"));
        if (!addButtons.isEmpty()) addButtons.get(0).click();
    }

    public void removeFirstProductFromCart() {
        List<WebElement> removeButtons = driver.findElements(By.cssSelector(".btn_secondary.btn_inventory"));
        if (!removeButtons.isEmpty()) removeButtons.get(0).click();
    }

    public String getCartBadgeCount() {
        try {
            return driver.findElement(By.className("shopping_cart_badge")).getText();
        } catch (NoSuchElementException e) {
            return "0";
        }
    }

    public void openMenu() {
        menuButton.click();
    }

    public void logout() {
        openMenu();
        wait.until(ExpectedConditions.elementToBeClickable(logoutLink)).click();
    }
}
