import org.junit.jupiter.api.Test;



public class TestPracticeForm extends TestBase{

    PagePracticeForm pagePracticeForm = new PagePracticeForm();


  @Test
    void checkPositive(){
      pagePracticeForm.setAllElements();
      pagePracticeForm.checkResult();
  }
}
