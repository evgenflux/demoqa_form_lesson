package pageobject;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.CollectionCondition.texts;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class PagePracticeForm {
    private final SelenideElement firstNameInput = $("#firstName");
    private final SelenideElement lastNameInput = $("#lastName");
    private final SelenideElement userEmailInput = $("#userEmail");
    private final SelenideElement genderSelectorMale = $("#gender-radio-1");
    private final SelenideElement genderSelectorFemale = $("#gender-radio-2");
    private final SelenideElement genderSelectorOther = $("#gender-radio-3");
    private final SelenideElement mobileNumberInput = $("#userNumber");
    private final SelenideElement dateOfBirthInput = $("#dateOfBirthInput");
    private final SelenideElement calendarDateOfBirth = $(".react-datepicker__month-container");
    private final SelenideElement monthOfBirthSelect = $(".react-datepicker__month-select");
    private final SelenideElement yearOfBirthSelect = $(".react-datepicker__year-select");
    private final SelenideElement subjectsInput = $("#subjectsInput");
    private final SelenideElement hobbiesCheckBoxSports = $("#hobbies-checkbox-1");
    private final SelenideElement hobbiesCheckBoxReading = $("#hobbies-checkbox-2");
    private final SelenideElement hobbiesCheckBoxMusic = $("#hobbies-checkbox-3");
    private final SelenideElement currentAddressInput = $("#currentAddress");
    private final SelenideElement stateCityWrapper = $("#stateCity-wrapper");
    private final SelenideElement selectState = $("#state");
    private final SelenideElement selectCity = $("#city");
    private final SelenideElement submitButton = $("#submit");
    private final SelenideElement modalContentWindow = $(".modal-content");
    private final SelenideElement exampleModalTittle = $("#example-modal-sizes-title-lg");
    private final ElementsCollection modalBody = $$(".modal-body tbody tr");


    public void setRequiredElement(String name, String surname,String mobileNumber){
        setName(name);
        setSurname(surname);
        setGenderMale();
        setMobileNumber(mobileNumber);
    }

    public void checkValidResult(String modalTittle, String... expectedRows){
        modalContentWindow.shouldBe(visible);
        exampleModalTittle.shouldHave(text(modalTittle));
            modalBody.shouldHave(texts(expectedRows));
    }

    public void checkInvalidResultModalContent(){
        modalContentWindow.shouldNot(exist);
    }

    public void checkFormIsNotSubmitted(){
        $("#userForm").shouldHave(cssClass("was-validated"));
    }

    public void checkInvalidResultName(){
        checkFormIsNotSubmitted();
        $("#firstName:invalid").should(exist);
    }

    public void checkInvalidResultSurname(){
        checkFormIsNotSubmitted();
        $("#lastName:invalid").should(exist);
    }

    public void checkInvalidResultMobileTelephone(){
        checkFormIsNotSubmitted();
        $("#userNumber:invalid").should(exist);
    }

    public void checkInvalidResultGender(){
        checkFormIsNotSubmitted();
        $("[name=gender]:invalid").should(exist);
    }

    public void setName(String name){
        firstNameInput.setValue(name);
    }

    public void setSurname(String surname){
        lastNameInput.setValue(surname);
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
        mobileNumberInput.setValue(mobileNumber);
    }

    public void setUserEmailPlaceholder(String email){
        userEmailInput.setValue(email);
    }

    public void setBirthday(String month,String year, String day){
        dateOfBirthInput.click();
        monthOfBirthSelect.shouldBe(visible);
        monthOfBirthSelect.selectOption(month);
        yearOfBirthSelect.selectOption(year);
        calendarDateOfBirth.$(byText(day)).click();
    }

    public void setSubjectsInputPlaceholder(String subject){
        subjectsInput.setValue(subject).pressEnter();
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
        currentAddressInput.setValue(address);
    }

    public void searchState (String state){
        selectState.click();
        stateCityWrapper.$(byText(state)).click();
    }

    public void searchCity(String city){
        selectCity.click();
        stateCityWrapper.$(byText(city)).click();
    }

    public void confirmInput(){submitButton.click();
    }
}
