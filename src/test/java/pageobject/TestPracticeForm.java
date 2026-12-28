package pageobject;

import org.junit.jupiter.api.Test;

public class TestPracticeForm extends TestBase {
  PagePracticeForm pagePracticeForm = new PagePracticeForm();

  @Override
  protected String getPagePath(){
    return "/automation-practice-form";
  }

  @Test
  void checkPositiveRequiredElement(){
    pagePracticeForm.setRequiredElement("Bob","Anderson","5343434244");
    pagePracticeForm.setBirthday("December","1992","28");
    pagePracticeForm.confirmInput();
    pagePracticeForm.checkValidResult("Thanks for submitting the form", "Student Name Bob Anderson", "Student Email",
            "Gender Male", "Mobile 5343434244", "Date of Birth 28 December,1992", "Subjects", "Hobbies", "Picture", "Address", "State and City");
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
    pagePracticeForm.checkValidResult("Thanks for submitting the form","Student Name Bob Anderson","Student Email bvc@google.com",
            "Gender Male", "Mobile 5343434244", "Date of Birth 01 January,1992","Subjects Computer Science", "Hobbies Music, Sports, Reading",
            "Picture", "Address Washington", "State and City NCR Delhi");
  }

  @Test
  void checkNegativeNameIsEmpty(){
    pagePracticeForm.setSurname("Anderson");
    pagePracticeForm.setGenderFemale();
    pagePracticeForm.setMobileNumber("5343434244");
    pagePracticeForm.confirmInput();
    pagePracticeForm.checkInvalidResultModalContent();
    pagePracticeForm.checkInvalidResultName();
  }

  @Test
  void checkNegativeSurnameEmpty(){
    pagePracticeForm.setName("Bob");
    pagePracticeForm.setGenderFemale();
    pagePracticeForm.setMobileNumber("5343434244");
    pagePracticeForm.confirmInput();
    pagePracticeForm.checkInvalidResultModalContent();
    pagePracticeForm.checkInvalidResultSurname();
  }

  @Test
  void checkNegativeUserTelephoneIsEmpty(){
    pagePracticeForm.setName("Bob");
    pagePracticeForm.setSurname("Anderson");
    pagePracticeForm.setGenderSelectorOther();
    pagePracticeForm.confirmInput();
    pagePracticeForm.checkInvalidResultModalContent();
    pagePracticeForm.checkInvalidResultMobileTelephone();
  }

  @Test
  void checkNegativeGenderIsEmpty(){
    pagePracticeForm.setName("Bob");
    pagePracticeForm.setSurname("Anderson");
    pagePracticeForm.setMobileNumber("5343434244");
    pagePracticeForm.confirmInput();
    pagePracticeForm.checkInvalidResultModalContent();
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
    pagePracticeForm.checkInvalidResultModalContent();
    pagePracticeForm.checkInvalidResultGender();
    pagePracticeForm.checkInvalidResultName();
    pagePracticeForm.checkInvalidResultSurname();
    pagePracticeForm.checkInvalidResultMobileTelephone();
  }
}
