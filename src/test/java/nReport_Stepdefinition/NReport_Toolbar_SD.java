package nReport_Stepdefinition;

import java.io.IOException;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import nReport_Action.NReport_Toolbar_Action;

public class NReport_Toolbar_SD {

	NReport_Toolbar_Action NReport_Toolbar_Actionobj=new NReport_Toolbar_Action();

	
	@Given("Verify that the clean view is enabled in the toolbar")
	public void verify_that_the_clean_view_is_enabled_in_the_toolbar() throws InterruptedException, IOException {
		NReport_Toolbar_Actionobj.BodyMatterPara();
		NReport_Toolbar_Actionobj.CleanView();
	}


	//	Special character

	@Given("Check the special character is enabled is on the author correction tool page")
	public void check_the_special_character_is_enabled_is_on_the_author_correction_tool_page() throws InterruptedException, IOException {
		NReport_Toolbar_Actionobj.BodyMatterPara();
		NReport_Toolbar_Actionobj.Specialcharacter();
	}


	//find&replacement

	@Given("Move to the author correction tool page and click find button")
	public void move_to_the_author_correction_tool_page_and_click_find_button() throws InterruptedException, IOException {
		NReport_Toolbar_Actionobj.BodyMatterPara();
		NReport_Toolbar_Actionobj.ToggleFindandReplace();
	}

	//validate reference
	@Given("Verify that the validate reference working properly.")
	public void verify_that_the_validate_reference_working_properly() throws InterruptedException {
		NReport_Toolbar_Actionobj.referencevalidation();
	}

	//spell check


	@Given("User inserts misspelled text into the editor and User enables spellcheck from the dropdown")
	public void user_inserts_misspelled_text_into_the_editor_and_user_enables_spellcheck_from_the_dropdown() throws InterruptedException, IOException {
		NReport_Toolbar_Actionobj.TextSpellcheck();
		NReport_Toolbar_Actionobj.EnalbeSpellchecker();
	}

	@When("User clicks on a suggestion to correct the word then the word should be corrected and not underlined")
	public void user_clicks_on_a_suggestion_to_correct_the_word_then_the_word_should_be_corrected_and_not_underlined() throws InterruptedException, IOException {
		NReport_Toolbar_Actionobj.SpellcheckSuggestion();
	}

}
