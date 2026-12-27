import org.junit.jupiter.api.Test;


public class TestPracticeForm extends TestBase{

  PagePracticeForm pagePracticeForm = new PagePracticeForm();

  @Override
  protected String getPagePath(){
    return "/automation-practice-form";
  }


  @Test
  void checkPositiveRequiredElement(){
    pagePracticeForm.setRequiredElement("Bob","Anderson","5343434244");
    pagePracticeForm.confirmInput();
    pagePracticeForm.checkValidResult(
            "Thanks for submitting the form",
            "Bob Anderson",
            "Male",
            "5343434244");
  }

  @Test
  void checkPositiveAllElement(){
    pagePracticeForm.setRequiredElement("Bob","Anderson","5343434244");
    pagePracticeForm.setUserEmailPlaceholder("bvc@google.com");
    pagePracticeForm.setBirthday("January","1992","1");
    pagePracticeForm.setSubjectsInputPlaceholder("Computer Science");
    pagePracticeForm.setHobbiesCheckBoxMusic();
    pagePracticeForm.setHobbiesCheckBoxSports();
    pagePracticeForm.setHobbiesCheckBoxReading();
    pagePracticeForm.setCurrentAddressPlaceholder("Washington");
    pagePracticeForm.searchState("NCR");
    pagePracticeForm.searchCity("Delhi");
    pagePracticeForm.confirmInput();
    pagePracticeForm.checkValidResult("Thanks for submitting the form", "Bob Anderson",
            "bvc@google.com", "5343434244", "01 January,1992", "Computer Science","Music, Sports, Reading", "Male",
            "Washington", "NCR Delhi");
  }

  @Test
  void checkNegativeNameIsEmpty(){
    pagePracticeForm.setSurname("Anderson");
    pagePracticeForm.setGenderFemale();
    pagePracticeForm.setMobileNumber("5343434244");
    pagePracticeForm.confirmInput();
    pagePracticeForm.checkInvalidResultName();
  }

  @Test
  void checkNegativeSurnameEmpty(){
    pagePracticeForm.setName("Bob");
    pagePracticeForm.setGenderFemale();
    pagePracticeForm.setMobileNumber("5343434244");
    pagePracticeForm.confirmInput();
    pagePracticeForm.checkInvalidResultSurname();
  }

  @Test
  void checkNegativeUserTelephoneIsEmpty(){
    pagePracticeForm.setName("Bob");
    pagePracticeForm.setSurname("Anderson");
    pagePracticeForm.setGenderSelectorOther();
    pagePracticeForm.confirmInput();
    pagePracticeForm.checkInvalidResultMobileTelephone();
  }

  @Test
  void checkNegativeGenderIsEmpty(){
    pagePracticeForm.setName("Bob");
    pagePracticeForm.setSurname("Anderson");
    pagePracticeForm.setMobileNumber("5343434244");
    pagePracticeForm.confirmInput();
    pagePracticeForm.checkInvalidResultGender();
  }

  @Test
  void checkNegativeAllRequiredElementIsEmpty(){
    pagePracticeForm.setUserEmailPlaceholder("bvc@google.com");
    pagePracticeForm.setBirthday("January","1992","1");
    pagePracticeForm.setSubjectsInputPlaceholder("Computer Science");
    pagePracticeForm.setHobbiesCheckBoxMusic();
    pagePracticeForm.setHobbiesCheckBoxSports();
    pagePracticeForm.setHobbiesCheckBoxReading();
    pagePracticeForm.setCurrentAddressPlaceholder("Washington");
    pagePracticeForm.searchState("NCR");
    pagePracticeForm.searchCity("Delhi");
    pagePracticeForm.confirmInput();
    pagePracticeForm.checkInvalidResultGender();
    pagePracticeForm.checkInvalidResultName();
    pagePracticeForm.checkInvalidResultSurname();
    pagePracticeForm.checkInvalidResultMobileTelephone();
  }

}
