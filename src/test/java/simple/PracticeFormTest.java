package simple;
import org.junit.jupiter.api.Test;
import static com.codeborne.selenide.CollectionCondition.texts;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.*;

public class PracticeFormTest extends BaseTest{
    @Test
    void checkPositiveAllParameters(){
        open("/automation-practice-form");
        $("#firstName").setValue("Bob");
        $("#lastName").setValue("Green");
        $("#userEmail").setValue("bvc@google.com");
        $("#gender-radio-1").click();
        $("#userNumber").setValue("5343434244");
        $("#dateOfBirthInput").click();
        $(".react-datepicker__month-select").selectOption("January");
        $(".react-datepicker__year-select").selectOption("1990");
        $(".react-datepicker__month-container").$(byText("5")).click();
        $("#subjectsInput").setValue("Computer Science").pressEnter();
        $("#hobbies-checkbox-1").click();
        $("#hobbies-checkbox-2").click();
        $("#hobbies-checkbox-3").click();
        $("#uploadPicture").uploadFromClasspath("images.jpg");
        $("#currentAddress").setValue("Washington");
        $("#state").click();
        $("#stateCity-wrapper").$(byText("NCR")).click();
        $("#city").click();
        $("#stateCity-wrapper").$(byText("Delhi")).click();
        $("#submit").click();
        $(".modal-content").shouldBe(visible);
        $("#example-modal-sizes-title-lg").shouldHave(text("Thanks for submitting the form"));
        $$(".modal-body tbody tr").shouldHave(texts("Student Name Bob Green", "Student Email bvc@google.com",
                "Gender Male", "Mobile 5343434244", "Date of Birth 05 January,1990", "Subjects Computer Science", "Hobbies Sports," +
                        " Reading, Music", "Picture", "Address Washington", "State and City NCR Delhi"));
    }

    @Test
    void setRequiredElement(){
        open("/automation-practice-form");
        $("#firstName").setValue("Bob");
        $("#lastName").setValue("Green");
        $("#gender-radio-1").click();
        $("#userNumber").setValue("5343434244");
        $("#dateOfBirthInput").click();
        $(".react-datepicker__month-select").selectOption("January");
        $(".react-datepicker__year-select").selectOption("1990");
        $(".react-datepicker__month-container").$(byText("5")).click();
        $("#submit").click();
        $(".modal-content").shouldBe(visible);
        $("#example-modal-sizes-title-lg").shouldHave(text("Thanks for submitting the form"));
        $$(".modal-body tbody tr").shouldHave(texts("Student Name Bob Green", "Student Email",
                "Gender Male", "Mobile 5343434244", "Date of Birth 05 January,1990", "Subjects", "Hobbies", "Picture",
                "Address", "State and City"));
    }

    @Test
    void checkNegativeNameIsEmpty(){
        open("/automation-practice-form");
        $("#lastName").setValue("Green");
        $("#gender-radio-1").click();
        $("#userNumber").setValue("5343434244");
        $("#dateOfBirthInput").click();
        $(".react-datepicker__month-select").selectOption("January");
        $(".react-datepicker__year-select").selectOption("1990");
        $(".react-datepicker__month-container").$(byText("5")).click();
        $("#submit").click();
        $(".modal-content").shouldNot(exist);
        $("#userForm").shouldHave(cssClass("was-validated"));
        $("#firstName:invalid").should(exist);
    }

    @Test
    void checkNegativeSurnameEmpty(){
        open("/automation-practice-form");
        $("#firstName").setValue("Bob");
        $("#gender-radio-1").click();
        $("#userNumber").setValue("5343434244");
        $("#dateOfBirthInput").click();
        $(".react-datepicker__month-select").selectOption("January");
        $(".react-datepicker__year-select").selectOption("1990");
        $(".react-datepicker__month-container").$(byText("5")).click();
        $("#submit").click();
        $(".modal-content").shouldNot(exist);
        $("#userForm").shouldHave(cssClass("was-validated"));
        $("#lastName:invalid").should(exist);
    }

    @Test
    void checkNegativeUserTelephoneIsEmpty(){
        open("/automation-practice-form");
        $("#firstName").setValue("Bob");
        $("#lastName").setValue("Green");
        $("#gender-radio-1").click();
        $("#dateOfBirthInput").click();
        $(".react-datepicker__month-select").selectOption("January");
        $(".react-datepicker__year-select").selectOption("1990");
        $(".react-datepicker__month-container").$(byText("5")).click();
        $("#submit").click();
        $(".modal-content").shouldNot(exist);
        $("#userForm").shouldHave(cssClass("was-validated"));
        $("#userNumber:invalid").should(exist);
    }

    @Test
    void checkNegativeGenderIsEmpty(){
        open("/automation-practice-form");
        $("#firstName").setValue("Bob");
        $("#lastName").setValue("Green");
        $("#userNumber").setValue("5343434244");
        $("#dateOfBirthInput").click();
        $(".react-datepicker__month-select").selectOption("January");
        $(".react-datepicker__year-select").selectOption("1990");
        $(".react-datepicker__month-container").$(byText("5")).click();
        $("#submit").click();
        $(".modal-content").shouldNot(exist);
        $("#userForm").shouldHave(cssClass("was-validated"));
        $("[name=gender]:invalid").should(exist);
    }

    @Test
    void checkNegativeAllRequiredElementIsEmpty(){
        open("/automation-practice-form");
        $("#userEmail").setValue("bvc@google.com");
        $("#subjectsInput").setValue("Computer Science").pressEnter();
        $("#hobbies-checkbox-1").click();
        $("#hobbies-checkbox-2").click();
        $("#hobbies-checkbox-3").click();
        $("#currentAddress").setValue("Washington");
        $("#state").click();
        $("#stateCity-wrapper").$(byText("NCR")).click();
        $("#city").click();
        $("#stateCity-wrapper").$(byText("Delhi")).click();
        $("#submit").click();
        $(".modal-content").shouldNot(exist);
        $("#userForm").shouldHave(cssClass("was-validated"));
        $("#firstName:invalid").should(exist);
        $("#lastName:invalid").should(exist);
        $("#userNumber:invalid").should(exist);
        $("[name=gender]:invalid").should(exist);
    }
}
