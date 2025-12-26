package stepDefinitions;

import Pages.IsItFriday;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import static org.junit.Assert.assertEquals;

public class FridayYetSteps {

    String today;
    String actualAnswer;

    @Given("today is {string}")
    public void today_is(String today)
    {
        this.today = today;
    }

    @When("I ask whether it's friday yet")
    public void ask_friday_yet()
    {
        actualAnswer = IsItFriday.isItFriday(today);
    }

    @Then("I should be told {string}")
    public void told(String expectedAnswer)
    {
        assertEquals(expectedAnswer,actualAnswer);
    }

}
