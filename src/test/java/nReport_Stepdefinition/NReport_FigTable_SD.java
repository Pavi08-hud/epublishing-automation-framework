package nReport_Stepdefinition;

import java.io.IOException;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import nReport_Action.NReport_FigTable_Action;

public class NReport_FigTable_SD {

	NReport_FigTable_Action NReport_FigTable_Actionobj=new NReport_FigTable_Action();
	
	@Given("verify that the figure replacement")
	public void verify_that_the_figure_replacement() throws IOException, InterruptedException {
		NReport_FigTable_Actionobj.replacefig();
		
	}

	@Then("verify that the table footnote feature")
	public void verify_that_the_table_footnote_feature() throws InterruptedException {
		NReport_FigTable_Actionobj.tablefootnote();
		
	}

}
