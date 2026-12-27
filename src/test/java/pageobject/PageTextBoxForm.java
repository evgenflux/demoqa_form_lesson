package pageobject;
import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Condition.cssClass;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;

public class PageTextBoxForm {
    private final SelenideElement fullUserName = $("#userName");
    private final SelenideElement userEmail = $("#userEmail");
    private final SelenideElement currentAddress = $("#currentAddress");
    private final SelenideElement permanentAddress = $("#permanentAddress");
    private final SelenideElement submitButton = $("#submit");
    private final SelenideElement outputBlock = $("#output");


    public void checkElementsInput(String fieldId, String expectedValue){
        outputBlock.$("#" + fieldId).shouldHave(text(expectedValue));
    }

    public void checkOutputUserName(String name){
        checkElementsInput("name",name);
    }

    public void checkOutputUserEmail(String email){
        checkElementsInput("email",email);
    }

    public void checkOutputCurrentAddress(String currentAddress){
        checkElementsInput("currentAddress",currentAddress);
    }

    public void checkPermanentAddress(String permanentAddress){
        checkElementsInput("permanentAddress", permanentAddress);
    }

    public void checkInvalidEmail(){
        userEmail.shouldHave(cssClass("field-error"));
    }

    public void setFullUserName(String name){
        fullUserName.setValue(name);
    }

    public void setUserEmail(String email){
        userEmail.setValue(email);
    }

    public void setCurrentAddress(String address){
        currentAddress.setValue(address);
    }

    public void setPermanentAddress(String permAddress){
        permanentAddress.setValue(permAddress);
    }

    public void confirmChanges(){
        submitButton.click();
    }

}
