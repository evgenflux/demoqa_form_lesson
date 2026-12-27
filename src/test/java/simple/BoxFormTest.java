package simple;
import org.junit.jupiter.api.Test;
import static com.codeborne.selenide.Condition.cssClass;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class BoxFormTest extends BaseTest{
    @Test
    void checkFormWithAllParameters(){
        open("/text-box");
        $("#userName").setValue("Bill Murray");
        $("#userEmail").setValue("bvc@google.com");
        $("#currentAddress").setValue("New York");
        $("#permanentAddress").setValue("New York City");
        $("#submit").click();
        $("#output").$("#name").shouldHave(text("Bill Murray"));
        $("#output").$("#email").shouldHave(text("bvc@google.com"));
        $("#output").$("#currentAddress").shouldHave(text("New York"));
        $("#output").$("#permanentAddress").shouldHave(text("New York City"));
    }

    @Test
    void checkFormUserAndEmail(){
        open("/text-box");
        $("#userName").setValue("Bill Murray");
        $("#userEmail").setValue("bvc@google.com");
        $("#submit").click();
        $("#output").$("#name").shouldHave(text("Bill Murray"));
        $("#output").$("#email").shouldHave(text("bvc@google.com"));
    }

    @Test
    void checkFormUser(){
        open("/text-box");
        $("#userName").setValue("Bill Murray");
        $("#submit").click();
        $("#output").$("#name").shouldHave(text("Bill Murray"));
    }

    @Test
    void checkFormCurrentAndPermanentAddress(){
        open("/text-box");
        $("#currentAddress").setValue("New York");
        $("#permanentAddress").setValue("New York City");
        $("#submit").click();
        $("#output").$("#currentAddress").shouldHave(text("New York"));
        $("#output").$("#permanentAddress").shouldHave(text("New York City"));
    }

    @Test
    void checkInvalidFormEmail(){
        open("/text-box");
        $("#userName").setValue("Bill Murray");
        $("#userEmail").setValue("bvcgoogle.com");
        $("#submit").click();
        $("#userEmail").shouldHave(cssClass("field-error"));
    }
}
