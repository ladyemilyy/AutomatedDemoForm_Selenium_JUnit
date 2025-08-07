package org.example;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class PracticeFormPage {

    private WebDriverWait wait;
    private WebDriver driver;

    @FindBy(xpath = "//*[@id=\"firstName\"]")   private WebElement firstName;
    @FindBy(xpath = "//*[@id=\"lastName\"]")    private WebElement lastName;
    @FindBy(xpath = "//*[@id=\"userEmail\"]")   private WebElement userEmail;
    @FindBy(xpath = "//*[@id=\"genterWrapper\"]/div[2]") private WebElement genderFields;
    @FindBy(xpath = "//*[@id=\"genterWrapper\"]/div[2]/div[1]/label") private WebElement male;
    @FindBy(xpath = "//*[@id=\"gender-radio-1\"]") private WebElement maleRadioButton;
    @FindBy(xpath = "//*[@id=\"genterWrapper\"]/div[2]/div[2]/label") private WebElement female;
    @FindBy(xpath = "//*[@id=\"gender-radio-2\"]") private WebElement femaleRadioButton;
    @FindBy(xpath = "//*[@id=\"genterWrapper\"]/div[2]/div[3]/label") private WebElement other;
    @FindBy(xpath = "//*[@id=\"gender-radio-3\"]") private WebElement otherRadioButton;
    @FindBy(xpath = "//*[@id=\"userNumber\"]")  private WebElement userNumber;
    @FindBy(xpath = "//*[@id=\"dateOfBirthInput\"]")    private WebElement dateOfBirth;

    @FindBy(id = "dateOfBirthInput")
    private WebElement dateOfBirthInput;

    @FindBy(css = "select.react-datepicker__year-select")
    private WebElement yearDropdown;

    @FindBy(css = "select.react-datepicker__month-select")
    private WebElement monthDropdown;

    @FindBy(xpath = "//div[contains(@class,'react-datepicker__day') and text()='%s']")
    private WebElement dayCell; // Use String.format to inject the day number


    @FindBy(id = "subjectsInput") private WebElement subjects;
    @FindBy(css = ".subjects-auto-complete__multi-value__label")
    private List<WebElement> selectedSubjects;


    @FindBy(xpath = "//*[@id=\"hobbiesWrapper\"]/div[2]/div[1]/label") private WebElement sports;
    @FindBy(xpath = "//*[@id=\"hobbiesWrapper\"]/div[2]/div[2]/label") private WebElement reading;
    @FindBy(xpath = "//*[@id=\"hobbiesWrapper\"]/div[2]/div[3]/label") private WebElement music;
    @FindBy(xpath = "//*[@id=\"currentAddress\"]") private WebElement currentAddress;
    @FindBy(xpath = "//*[@id=\"state\"]/div/div[1]/div[1]") private WebElement selectState;
    @FindBy(xpath = "//*[@id=\"city\"]/div/div[1]/div[1]") private WebElement selectCity;
    @FindBy(xpath = "//*[@id=\"submit\"]") private WebElement submitButton;

    // Constructor
    public PracticeFormPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(1));
        PageFactory.initElements(driver, this);
    }

    public boolean isFirstNameVisible(){
        return wait.until(ExpectedConditions.visibilityOf(firstName)).isDisplayed();
    }

    public boolean isLastNameVisible() {
        return wait.until(ExpectedConditions.visibilityOf(lastName)).isDisplayed();
    }


    // Add public getters for other elements as needed
    public WebElement getFirstName() {return firstName;}

    public void enterFirstName(String name) {firstName.sendKeys(name);}

    public WebElement getLastName() {return lastName;}

    public void enterLastName(String name) {lastName.sendKeys(name);}

    public boolean isEmailVisible(){return wait.until(ExpectedConditions.visibilityOf(userEmail)).isDisplayed();}

    public void enterUserEmail(String email) {userEmail.sendKeys(email);}

    public WebElement getUserEmail() {return userEmail;}

    public boolean isGenderFieldVisible(){return wait.until(ExpectedConditions.visibilityOf(genderFields)).isDisplayed();}

    public void selectMale() {male.click();}

    public boolean isMaleSelected(){return maleRadioButton.isSelected();}

    public void selectFemale() {female.click();}

    public boolean isFemaleSelected(){return femaleRadioButton.isSelected();}

    public void selectOther() {other.click();}

    public boolean isOtherSelected(){return otherRadioButton.isSelected();}

    public boolean isMobileFieldVisible(){return wait.until(ExpectedConditions.visibilityOf(userNumber)).isDisplayed();}

    public WebElement getUserNumber(){return userNumber;}

    public void enterUserNumber(String number) {userNumber.sendKeys(number);}

    public boolean isDateFieldVisible(){return wait.until(ExpectedConditions.visibilityOf(dateOfBirth)).isDisplayed();}

    public void selectDate(String date){dateOfBirth.click(); dateOfBirth.clear(); dateOfBirth.sendKeys(date);}

    public WebElement getDateOfBirth(){return dateOfBirth;}

    // Opens the date picker
    public void openDatePicker() {
        wait.until(ExpectedConditions.elementToBeClickable(dateOfBirthInput)).click();
    }

    // Selects a specific year
    public void selectYear(String year) {
        Select select = new Select(wait.until(ExpectedConditions.visibilityOf(yearDropdown)));
        select.selectByVisibleText(year);
    }

    // Selects a specific month
    public void selectMonth(String monthName) {
        Select select = new Select(wait.until(ExpectedConditions.visibilityOf(monthDropdown)));
        select.selectByVisibleText(monthName);
    }

    // Selects a specific day
    public void selectDay(int day) {
        String xpath = String.format("//div[contains(@class,'react-datepicker__day') and text()='%d']", day);
        WebElement dayElement = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpath)));
        dayElement.click();
    }

    public WebElement getDateOfBirthInput(){ return dateOfBirthInput;}

    public void enterSubject(String subject){subjects.sendKeys(subject); subjects.sendKeys(Keys.ENTER);}

    public WebElement getSubjects(){return subjects;}

    public boolean isSubjectSelected(String subject) {
        for (WebElement element : selectedSubjects) {
            if (element.getText().equalsIgnoreCase(subject)) {
                return true;
            }
        }
        return false;
    }


}

