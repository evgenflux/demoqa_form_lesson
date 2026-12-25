import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;


import static com.codeborne.selenide.Selenide.closeWebDriver;

public class TestBase {


    @BeforeAll
    static void BeforeAll(){
        Configuration.baseUrl = "https://demoqa.com/automation-practice-form";
        Configuration.timeout = 10000;
    }

    @AfterEach
    void AfterEach(){
        closeWebDriver();
    }
}
