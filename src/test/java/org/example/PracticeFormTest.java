package org.example;

import dev.failsafe.internal.util.Assert;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import javax.swing.plaf.TableHeaderUI;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class PracticeFormTest extends BaseTest{

    @Test()
    public void testAllRequiredFields() throws InterruptedException {
        //first name
        assertTrue(practiceFormPage.isFirstNameVisible());
        practiceFormPage.enterFirstName("John");
        Thread.sleep(1000);
        Assertions.assertEquals("John", practiceFormPage.getFirstName().getAttribute("value"));
        Thread.sleep(1000);

        //last name
        Assertions.assertTrue(practiceFormPage.isLastNameVisible());
        practiceFormPage.enterLastName("Doe");
        Assertions.assertEquals("Doe", practiceFormPage.getLastName().getAttribute("value"), "The Last name does not match what was entered");
        Thread.sleep(1000);

        //email
        Assertions.assertTrue(practiceFormPage.isEmailVisible());
        practiceFormPage.enterUserEmail("johndoe@gmail.com");
        Assertions.assertEquals("johndoe@gmail.com", practiceFormPage.getUserEmail().getAttribute("value"), "The email is does not match what was entered");
        Thread.sleep(1000);

        //gender
        Assertions.assertTrue(practiceFormPage.isGenderFieldVisible());

        //male
        practiceFormPage.selectMale();
        Thread.sleep(1000);
        Assertions.assertTrue(practiceFormPage.isMaleSelected());
        Thread.sleep(100);

        //female
        practiceFormPage.selectFemale();
        Thread.sleep(1000);
        Assertions.assertTrue(practiceFormPage.isFemaleSelected());
        Thread.sleep(1000);

        //other
        practiceFormPage.selectOther();
        Thread.sleep(1000);
        Assertions.assertTrue(practiceFormPage.isOtherSelected());
        Thread.sleep(1000);

        //mobile
        Assertions.assertTrue(practiceFormPage.isMobileFieldVisible());
        practiceFormPage.enterUserNumber("0550986524");
        Thread.sleep(1000);
        Assertions.assertEquals("0550986524", practiceFormPage.getUserNumber().getAttribute("value"));
        Thread.sleep(1000);

        //date
        practiceFormPage.openDatePicker();
        practiceFormPage.selectYear("1995");
        Thread.sleep(1000);
        practiceFormPage.selectMonth("December");
        Thread.sleep(1000);
        practiceFormPage.selectDay(10);
        Assertions.assertEquals("10 Dec 1995", practiceFormPage.getDateOfBirthInput().getAttribute("value"));
        Thread.sleep(1000);

        //subject
        practiceFormPage.enterSubject("English");
        Thread.sleep(1500);
        Assertions.assertTrue(practiceFormPage.isSubjectSelected("English"), "English should be selected");
        practiceFormPage.enterSubject("Computer");
        Thread.sleep(1000);
        Assertions.assertTrue(practiceFormPage.isSubjectSelected("Computer Science"));

        //hobby
        practiceFormPage.selectSportsHobby();
        Thread.sleep(1000);
        practiceFormPage.selectMusicHobby();
        Thread.sleep(1000);
        assertTrue(practiceFormPage.isSportsSelected(), "Sports hobby should be selected");
        assertTrue(practiceFormPage.isMusicSelected(), "Music hobby should be selected");

        //address
        practiceFormPage.enterCurrentAddress("123 Main Street, Accra");
        Thread.sleep(1000);
        Assertions.assertEquals("123 Main Street, Accra", practiceFormPage.getCurrentAddress(), "Current address should match the entered value");

        //state and city
        practiceFormPage.selectState("Haryana");
        Thread.sleep(1000);
        practiceFormPage.selectCity("Karnal");
        Thread.sleep(1000);

        //submit
        Assertions.assertTrue(practiceFormPage.isSubmitButtonVisible());
        practiceFormPage.clickSubmitButton();
        Thread.sleep(5000);

        //Validate Confirmation Message
        Assertions.assertTrue(practiceFormPage.isConfirmationModalDisplayed());
        Assertions.assertEquals("Thanks for submitting the form", practiceFormPage.getModalTitleText());
        practiceFormPage.closeModalWithJS();
        Thread.sleep(2000);
    }


    @Test
    public void testEmptyFields() throws InterruptedException{
        //email
        Assertions.assertTrue(practiceFormPage.isEmailVisible());
        practiceFormPage.enterUserEmail("johndoe@gmail.com");
        Assertions.assertEquals("johndoe@gmail.com", practiceFormPage.getUserEmail().getAttribute("value"), "The email is does not match what was entered");
        Thread.sleep(1000);

        //gender
        Assertions.assertTrue(practiceFormPage.isGenderFieldVisible());
        //male
        practiceFormPage.selectMale();
        Thread.sleep(1000);
        Assertions.assertTrue(practiceFormPage.isMaleSelected());
        Thread.sleep(100);

        //subject
        practiceFormPage.enterSubject("English");
        Thread.sleep(1500);
        Assertions.assertTrue(practiceFormPage.isSubjectSelected("English"), "English should be selected");
        practiceFormPage.enterSubject("Computer");
        Thread.sleep(1000);
        Assertions.assertTrue(practiceFormPage.isSubjectSelected("Computer Science"));

        //hobby
        practiceFormPage.selectSportsHobby();
        Thread.sleep(1000);
        practiceFormPage.selectMusicHobby();
        Thread.sleep(1000);
        assertTrue(practiceFormPage.isSportsSelected(), "Sports hobby should be selected");
        assertTrue(practiceFormPage.isMusicSelected(), "Music hobby should be selected");

        //submit
        Assertions.assertTrue(practiceFormPage.isSubmitButtonVisible());
        practiceFormPage.clickSubmitButton();
        Thread.sleep(5000);
        assertTrue(practiceFormPage.isFirstNameInvalid());
        assertTrue(practiceFormPage.isLastNameInvalid());
        assertTrue(practiceFormPage.isMobileNumberInvalid());
    }
}
