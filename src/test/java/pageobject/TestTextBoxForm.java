package pageobject;
import org.junit.jupiter.api.Test;
public class TestTextBoxForm extends TestBase {

    PageTextBoxForm textBoxForm = new PageTextBoxForm();
    @Override
    protected String getPagePath() {
        return "/text-box";
    }

    @Test
    void checkFormWithAllParameters(){
        textBoxForm.setFullUserName("Bill Murray");
        textBoxForm.setUserEmail("bvc@google.com");
        textBoxForm.setCurrentAddress("New York");
        textBoxForm.setPermanentAddress("New York City");
        textBoxForm.confirmChanges();
        textBoxForm.checkOutputUserName("Bill Murray");
        textBoxForm.checkOutputUserEmail("bvc@google.com");
        textBoxForm.checkOutputCurrentAddress("New York");
        textBoxForm.checkPermanentAddress("New York City");
    }

    @Test
    void checkFormUserAndEmail(){
        textBoxForm.setFullUserName("Bill Murray");
        textBoxForm.setUserEmail("bvc@google.com");
        textBoxForm.confirmChanges();
        textBoxForm.checkOutputUserName("Bill Murray");
        textBoxForm.checkOutputUserEmail("bvc@google.com");
    }

    @Test
    void checkFormCurrentAndPermanentAddress(){
        textBoxForm.setCurrentAddress("New York");
        textBoxForm.setPermanentAddress("New York City");
        textBoxForm.confirmChanges();
        textBoxForm.checkOutputCurrentAddress("New York");
        textBoxForm.checkPermanentAddress("New York City");
    }

    @Test
    void checkFormName(){
        textBoxForm.setFullUserName("Bill Murray");
        textBoxForm.confirmChanges();
        textBoxForm.checkOutputUserName("Bill Murray");
    }

    @Test
    void checkFormCurrentAddress(){
        textBoxForm.setCurrentAddress("New York");
        textBoxForm.confirmChanges();
        textBoxForm.checkOutputCurrentAddress("New York");
    }

    @Test
    void checkInvalidFormEmail(){
        textBoxForm.setFullUserName("Bill Murray");
        textBoxForm.setUserEmail("bvcgoogle.com");
        textBoxForm.confirmChanges();
        textBoxForm.checkInvalidEmail();
    }
}
