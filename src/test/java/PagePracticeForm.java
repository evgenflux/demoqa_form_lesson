import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selectors.byName;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;

public class PagePracticeForm {
    private static final SelenideElement firstNamePlaceholder = $("#firstName");
    private static final SelenideElement lastNamePlaceholder = $("#lastName");
    private static final SelenideElement userEmailPlaceholder = $("#userEmail");
    private static final SelenideElement genderSelectorMale = $("#gender-radio-1");
    private static final SelenideElement genderSelectorFemale = $("#gender-radio-2");
    private static final SelenideElement genderSelectorOther = $("#gender-radio-3");
    private static final SelenideElement mobileNumberPlaceholder = $("#userNumber");
    private static final SelenideElement dateOfBirthInput = $("#dateOfBirthInput");
    private static final SelenideElement calendarDateOfBirth = $(".react-datepicker__month-container");
    private static final SelenideElement monthOfBirthSelect = $(".react-datepicker__month-select");
    private static final SelenideElement yearOfBirthSelect = $(".react-datepicker__year-select");
    private static final SelenideElement subjectsInputPlaceholder = $("#subjectsInput");
    private static final SelenideElement hobbiesCheckBoxSports = $("#hobbies-checkbox-1");
    private static final SelenideElement hobbiesCheckBoxReading = $("#hobbies-checkbox-2");
    private static final SelenideElement hobbiesCheckBoxMusic = $(byText("Music"));
    private static final SelenideElement currentAddressPlaceholder = $("#currentAddress");
    private static final SelenideElement stateCityWrapper = $("#stateCity-wrapper");
    private static final SelenideElement selectState = $("#state");
    private static final SelenideElement selectCity = $("#city");
    private static final SelenideElement submitButton = $("#submit");
    private static final SelenideElement modalContentWindow = $(".modal-content");
    private static final SelenideElement exampleModelTittle = $("#example-modal-sizes-title-lg");


    public void setRequiredElement(String name, String surname,String mobileNumber){
        setName(name);
        setSurname(surname);
        setGenderMale();
        setMobileNumber(mobileNumber);
    }


    public void checkValidResult(){
        modalContentWindow.shouldBe(visible);
        exampleModelTittle.shouldHave(text("Thanks for submitting the form"));
    }

    public void checkInvalidResultName(){
        $("#firstName:invalid").should(exist);
    }

    public void checkInvalidResultSurname(){
        $("#lastName:invalid").should(exist);
    }

    public void checkInvalidResultMobileTelephone(){
        $("#userNumber:invalid").should(exist);
    }

    public void checkInvalidResultGender(){
        $("[name=gender]:invalid").should(exist);

    }

    public void setName(String name){
        firstNamePlaceholder.setValue(name);
    }

    public void setSurname(String surname){
        lastNamePlaceholder.setValue(surname);
    }

    public void setGenderMale(){
        genderSelectorMale.click();
    }

    public void setGenderFemale(){
        genderSelectorFemale.click();
    }

    public void setGenderSelectorOther(){
        genderSelectorOther.click();
    }

    public void setMobileNumber(String mobileNumber){
        mobileNumberPlaceholder.setValue(mobileNumber);
    }

    public void setUserEmailPlaceholder(String email){
        userEmailPlaceholder.setValue(email);
    }

    public void setBirthday(){
        dateOfBirthInput.click();
        monthOfBirthSelect.selectOption("January");
        yearOfBirthSelect.selectOption("1992");
        calendarDateOfBirth.$(byText("1")).click();
    }

    public void setSubjectsInputPlaceholder(String subject){
        subjectsInputPlaceholder.setValue(subject).pressEnter();
    }

    public void setHobbiesCheckBoxMusic(){
        hobbiesCheckBoxMusic.click();
    }

    public void setHobbiesCheckBoxSports(){
        hobbiesCheckBoxSports.click();
    }

    public void setHobbiesCheckBoxReading(){
        hobbiesCheckBoxReading.click();
    }

    public void setCurrentAddressPlaceholder(String address){
        currentAddressPlaceholder.setValue(address);
    }


    public void searchState (String state){
        selectState.click();
        stateCityWrapper.$(byText(state)).click();

    }

    public void searchCity(String city){
        selectCity.click();
        stateCityWrapper.$(byText(city)).click();

    }

    public void confirmInput(){
        submitButton.click();
    }

}
