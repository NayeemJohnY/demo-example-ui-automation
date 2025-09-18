package tests;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.testng.ITestContext;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.RegistrationPage;

public class RegistrationTest extends BaseTest {


public List<Map<String, String>> getData(){
    List<Map<String, String>> list = new ArrayList<>();
    for (int i = 0; i < 50; i++) {
         list.add(Map.of(
            "username",
            "user1",
            "email",
            "validEmail " + i + "@email.com",
            "age",
            "20",
            "password",
            "password@123" + i));
      }
          return list;
    }

  @Test(dataProvider = "TestData", groups= {"regression", "smoke"})
  public void testShouldAbleToRegisterWithValidInput(
      Map<String, String> userDetails, ITestContext testContext) {
    RegistrationPage registrationPage = new RegistrationPage(driver);
    registrationPage.register(userDetails);
    registrationPage.verifySuccessMessage();
    testContext.setAttribute("userDetails", userDetails);
  }

  @DataProvider(name = "TestData")
  public Object[][] dataProvider() {

        return (Object[][]) getData().toArray();
  }
//     return new Object[][] {
//       {
//         Map.of(
//             "username",
//             "user1",
//             "email",
//             "validemail@email.com",
//             "age",
//             "20",
//             "password",
//             "password@123")
//       },
//       {
//         Map.of(
//             "username",
//             "user1",
//             "email",
//             "validemail@email.com",
//             "age",
//             "18",
//             "password",
//             "123456789")
//       },
//       {
//         Map.of(
//             "username",
//             "user1",
//             "email",
//             "validemail@email.com",
//             "age",
//             "19",
//             "password",
//             "12345678")
//       }
//     };
//   }

  // @Test
  // public void testShouldNotAllowUserToRegisterWithExistingEmail(){
  //      Map<String, String> userDetails = Map.of(
  //         "username", "user1", "email", "alreadyuser@email.com", "age", "19", "password",
  // "password@123");
  //     RegistrationPage registrationPage = new RegistrationPage(driver);
  //     registrationPage.register(userDetails);
  // }
  @Test(groups= {"regression"}, dependsOnGroups = {"testShouldAbleToRegisterWithValidInput"})
  public void testShouldNotAllowUserToRegisterWithExistingEmail(ITestContext testContext) {
    RegistrationPage registrationPage = new RegistrationPage(driver);
    registrationPage.register((Map<String, String>) testContext.getAttribute("userDetails"));
    registrationPage.verifyErrorMessage();
  }

  @Test
  public void testShouldShowErrorMessageOnInvalidEmail(){
        Map<String, String> userDetails =
        Map.of(
            "username",
            "user1",
            "email",
            "alreadyuser@",
            "age",
            "19",
            "password",
            "password@123");
    RegistrationPage registrationPage = new RegistrationPage(driver);
    registrationPage.register(userDetails);
    registrationPage.verifyErrorMessage();
  }

   @Test
  public void testShouldShowErrorWhenPasswordLengthIsLessThan8(){
        Map<String, String> userDetails =
        Map.of(
            "username",
            "user1",
            "email",
            "alreadyuser@",
            "age",
            "19",
            "password",
            "passwor");
    RegistrationPage registrationPage = new RegistrationPage(driver);
    registrationPage.register(userDetails);
    registrationPage.verifyErrorMessage();
  }
}
