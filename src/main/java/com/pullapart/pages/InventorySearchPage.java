package com.pullapart.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Response;
import com.pullapart.locators.InventorySearchPageLocators;
import org.testng.Assert;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class InventorySearchPage extends BasePage {

    public InventorySearchPage(Page page) {
        super(page);
    }

    public void searchInventory(String location, String make, String model, String result) {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        //Find the Select Location combo box and click
        InventorySearchPageLocators isp = new InventorySearchPageLocators(page);
        Locator locationField = isp.getLocationsField();
        locationField.click();
        //Click on the searched option
        Locator selection = isp.getSearchResult(location);
        selection.click();
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        //Select Make
        Locator selectMakeField = isp.getMakeField();
        selectMakeField.click();
        Locator makeSearchBox = isp.getSearchBox("Search for Make");
        makeSearchBox.fill(make);
        makeSearchBox.press("Enter");

        //Select Model
        Locator selectModel = isp.getSelectionCombo("Select Model");
        selectModel.click();
        Locator modelSearchBox = isp.getSearchBox("Search for Model");
        modelSearchBox.fill(model);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        Locator modelSelection = isp.getSearchResult(result);
        modelSelection.press("Enter");

        //Click on search button
        Locator button = isp.getSearchButton();
        button.click();

    }

    public void verifySearchSuccessful(String make, String model) {
        InventorySearchPageLocators searchPage = new InventorySearchPageLocators(page);
        Response resp = page.waitForResponse(r -> r.url().startsWith("https://inventoryservice.pullapart.com/Model/OnYard")
                        && r.status() == 200, searchPage::zeroSearchResult);
        //see if search returned zero results
        Locator zero = searchPage.zeroSearchResult();
        if (zero.isVisible()) {
            Assert.assertTrue(zero.isVisible());
        } else {
            Assert.assertTrue(searchPage.exactMatchResult().isVisible());
            Locator rows = page.locator(InventorySearchPageLocators.RESULT_TABLE_ROLE_XPATH);
            Locator makeModelRow = rows.filter(new Locator.FilterOptions().setHasText(make))
                    .filter(new Locator.FilterOptions().setHasText(model));
            assertThat(makeModelRow.first()).isVisible();
        }
    }
}
