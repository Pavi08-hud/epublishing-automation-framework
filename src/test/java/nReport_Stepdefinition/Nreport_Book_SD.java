package nReport_Stepdefinition;

import java.io.IOException;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import nReport_Action.NReport_Book_Action;

public class Nreport_Book_SD {


	NReport_Book_Action NReport_Book_Actionobj= new NReport_Book_Action();


	@Given("the user is on the reference input page and user selects the {string} option then user enters a Book formatted reference string and clicks on the Next button")
	public void the_user_is_on_the_reference_input_page_and_user_selects_the_option_then_user_enters_a_book_formatted_reference_string_and_clicks_on_the_next_button(String string) throws InterruptedException, IOException {
		NReport_Book_Actionobj.ReferenceDOI();
		NReport_Book_Actionobj.book();
	}


	@Then("In Book Reference, Add the datas in issue and doi field Check the preview whether all the tag details are display correctly")
	public void in_book_reference_add_the_datas_in_issue_and_doi_field_check_the_preview_whether_all_the_tag_details_are_display_correctly() throws InterruptedException, IOException {
		NReport_Book_Actionobj.referencetext();
		NReport_Book_Actionobj.book(); 
	}

	@Then("In Book Reference, Once all necessary data has been entered, the user should  be allowed to save the updated reference then check reference is saved.")
	public void in_book_reference_once_all_necessary_data_has_been_entered_the_user_should_be_allowed_to_save_the_updated_reference_then_check_reference_is_saved() throws InterruptedException, IOException {
		NReport_Book_Actionobj.manualtext();
		NReport_Book_Actionobj.book();
	}

}
