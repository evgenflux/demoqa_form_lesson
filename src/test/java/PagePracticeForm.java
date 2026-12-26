import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;

public class PagePracticeForm {

    private static final SelenideElement firstNamePlaceholder = $("#firstName");
    private static final SelenideElement lastNamePlaceholder = $("#lastName");
    private static final SelenideElement userEmailPlaceholder = $("#userEmail");
    private static final SelenideElement genderSelectorMale = $(byText("Male"));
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




    public void setAllElements(){
        firstNamePlaceholder.setValue("Bob");
        lastNamePlaceholder.setValue("Anderson");
        userEmailPlaceholder.setValue("BobAnderson@gmail.com");
        genderSelectorMale.click();
        mobileNumberPlaceholder.setValue("4581515151");
        setBirthday();
        subjectsInputPlaceholder.setValue("Computer Science").pressEnter();
        hobbiesCheckBoxMusic.click();
        currentAddressPlaceholder.setValue("Washington");
        searchState();
        searchCity();
        submitButton.click();
    }

    public void checkResult(){
        modalContentWindow.shouldBe(visible);
        exampleModelTittle.shouldHave(text("Thanks for submitting the form"));


    }


    public void setBirthday(){
        dateOfBirthInput.click();
        monthOfBirthSelect.selectOption("January");
        yearOfBirthSelect.selectOption("1992");
        calendarDateOfBirth.$(byText("1")).click();

    }


    public void searchState (){
        selectState.click();
        stateCityWrapper.$(byText("NCR")).click();

    }

    public void searchCity(){
        selectCity.click();
        stateCityWrapper.$(byText("Delhi")).click();

    }

}
