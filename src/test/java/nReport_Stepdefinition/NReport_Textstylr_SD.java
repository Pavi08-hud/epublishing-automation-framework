package nReport_Stepdefinition;

import java.io.IOException;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import nReport_Action.NReport_Textstylr_Action;

public class NReport_Textstylr_SD {

	NReport_Textstylr_Action NReport_Textstylr_Actionobj=new NReport_Textstylr_Action();

	@Given("Verify bold formatting is applied when a single word is selected and Bold button is clicked.")
	public void verify_bold_formatting_is_applied_when_a_single_word_is_selected_and_bold_button_is_clicked() throws InterruptedException, IOException {
		NReport_Textstylr_Actionobj.singlewordbold();

	}

	@When("Verify bold formatting is applied when multiple words are selected and Bold button is clicked.")
	public void verify_bold_formatting_is_applied_when_multiple_words_are_selected_and_bold_button_is_clicked() throws InterruptedException, IOException {


	}

	@Then("Verify that the keyboard shortcut Ctrl + B applies bold formatting to selected text.")
	public void verify_that_the_keyboard_shortcut_ctrl_b_or_cmd_b_on_mac_applies_bold_formatting_to_selected_text() throws InterruptedException, IOException {


	}

	//italic
	@Given("Verify italic formatting is applied when a single word is selected and italic button is clicked.")
	public void verify_italic_formatting_is_applied_when_a_single_word_is_selected_and_italic_button_is_clicked() throws InterruptedException, IOException {
		NReport_Textstylr_Actionobj.singleworditalic();

	}

	@When("Verify italic formatting is applied when multiple words are selected and italic button is clicked.")
	public void verify_italic_formatting_is_applied_when_multiple_words_are_selected_and_italic_button_is_clicked() throws InterruptedException, IOException {


	}
	@Then("Verify that the keyboard shortcut Ctrl + i applies bold formatting to selected text.")
	public void verify_that_the_keyboard_shortcut_ctrl_i_applies_bold_formatting_to_selected_text() throws InterruptedException, IOException {

	}

	@Given("Verify underline formatting is applied when a single word is selected and underline button is clicked.")
	public void verify_underline_formatting_is_applied_when_a_single_word_is_selected_and_underline_button_is_clicked() throws InterruptedException, IOException {
		NReport_Textstylr_Actionobj.singlewordunderline();

	}

	@When("Verify underline formatting is applied when multiple words are selected and underline button is clicked.")
	public void verify_underline_formatting_is_applied_when_multiple_words_are_selected_and_underline_button_is_clicked() throws InterruptedException, IOException {


	}
	@Then("Verify that the keyboard shortcut Ctrl + u applies bold formatting to selected text.")
	public void verify_that_the_keyboard_shortcut_ctrl_u_applies_bold_formatting_to_selected_text() throws InterruptedException, IOException {

	}

	@Given("Verify subscript formatting is applied when a single word is selected and subscript button is clicked.")
	public void verify_subscript_formatting_is_applied_when_a_single_word_is_selected_and_subscript_button_is_clicked() throws InterruptedException, IOException {
		NReport_Textstylr_Actionobj.singlewordsubscript();

	}

	@When("Verify subscript formatting is applied when multiple words are selected and subscript button is clicked.")
	public void verify_subscript_formatting_is_applied_when_multiple_words_are_selected_and_subscript_button_is_clicked() throws InterruptedException, IOException {


	}

	@Given("Verify superscript formatting is applied when a single word is selected and superscript button is clicked.")
	public void verify_superscript_formatting_is_applied_when_a_single_word_is_selected_and_superscript_button_is_clicked() throws InterruptedException, IOException {

		NReport_Textstylr_Actionobj.singlewordSuperscript();
	}

	@When("Verify superscript formatting is applied when multiple words are selected and superscript button is clicked.")
	public void verify_superscript_formatting_is_applied_when_multiple_words_are_selected_and_superscript_button_is_clicked() throws InterruptedException, IOException {


	}


	//Uppercase
	@Given("User is on the author correction tool page and selects the text")
	public void user_is_on_the_author_correction_tool_page_and_selects_the_text() throws InterruptedException, IOException {
		NReport_Textstylr_Actionobj.AAUppercase();
	}

	@Given("Verify the uppercase button is clickable and entered text smallcase should be converted to uppercase and check the chosen uppercase text has been changed to regular text.")
	public void verify_the_uppercase_button_is_clickable_and_entered_text_smallcase_should_be_converted_to_uppercase_and_check_the_chosen_uppercase_text_has_been_changed_to_regular_text() throws InterruptedException, IOException {
		//		NReport_Textstylr_Actionobj.ClickUppercase();
	}

	@Then("Add text {string} in the inteface and check the inserted text have changed to Uppercase")
	public void add_text_in_the_inteface_and_check_the_inserted_text_have_changed_to_uppercase(String string) throws InterruptedException, IOException {
		//		NReport_Textstylr_Actionobj.BigToSmallcase();
	}

	@Then("Inserted text in another format as {string} and check these text foemat has changed to uppercase")
	public void inserted_text_in_another_format_as_and_check_these_text_foemat_has_changed_to_uppercase(String string) throws InterruptedException, IOException {
		//		NReport_Textstylr_Actionobj.SmallToBigcase();
	}

	//  Lowercase  
	@Given("The user chooses the text on the author correction tool page.")
	public void the_user_chooses_the_text_on_the_author_correction_tool_page() throws InterruptedException, IOException {
		NReport_Textstylr_Actionobj.aaLowercase();
	}

	@Then("Check the text scenario {string} is working.")
	public void check_the_text_scenario_is_working(String string) throws InterruptedException, IOException {
		//		NReport_Textstylr_Actionobj.Lowercase01();
	}

	@Then("Also check this another scenario {string} is working correcting in lowescase")
	public void also_check_this_another_scenario_is_working_correcting_in_lowescase(String string) throws InterruptedException, IOException {
		//		NReport_Textstylr_Actionobj.Lowecase02();
	}

	//    Capitalize
	@Given("User is on the author correction tool page and enter the text as unique.")
	public void user_is_on_the_author_correction_tool_page_and_enter_the_text_as_unique() throws InterruptedException, IOException {
		NReport_Textstylr_Actionobj.AaCapitalize();
	}



	@Then("verify that the text scenario {string} is functioning correctly.")
	public void verify_that_the_text_scenario_is_functioning_correctly(String string) throws InterruptedException, IOException {
		//		NReport_Textstylr_Actionobj.NewCapitalize();
	}  

	//    Smallcaps
	@Given("The user enters the text as offers while on the author correction tool page.")
	public void the_user_enters_the_text_as_offers_while_on_the_author_correction_tool_page() throws InterruptedException, IOException {
		NReport_Textstylr_Actionobj.TTSmallcaps();
	}

	@When("Check that the Uppercase text has text is transformed to Smallcaps")
	public void check_that_the_uppercase_text_has_text_is_transformed_to_smallcaps() throws InterruptedException, IOException {
		//		NReport_Textstylr_Actionobj.UpperToSmaller();

	}
}
