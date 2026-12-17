package com.pullapart.tests;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Response;
import com.pullapart.locators.InventorySearchPageLocators;
import com.pullapart.pages.InventorySearchPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;


public class SearchInventoryTest extends BaseTest {

    @Test(dataProvider = "dataProvider", groups = {"basicsearch"}, description = "test to search inventory")
    public void testSearchInventory(String location, String make, String model, String result) {
        InventorySearchPage searchPage = new InventorySearchPage(page);
        searchPage.searchInventory(location, make, model, result);
        searchPage.verifySearchSuccessful(make, model);
    }

}
