package com.pullapart.locators;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.AriaRole;
import com.pullapart.pages.BasePage;
import com.microsoft.playwright.Page;

import java.util.regex.Pattern;

public class InventorySearchPageLocators extends BasePage {

    public InventorySearchPageLocators(Page page) {
        super(page);
    }

    public Locator getSelectionCombo(String selection) {
        return page.getByRole(AriaRole.SEARCHBOX, new Page.GetByRoleOptions().setName(selection));
    }

    /**
     * get locator for Locations field
     * @return
     */
    public Locator getLocationsField() {
        return page.getByRole(AriaRole.LIST).filter(new Locator.FilterOptions().setHasText(Pattern.compile("^$"))).first();
    }

    /**
     * get locator for select make
     * @return
     */
    public Locator getMakeField() {
        return page.locator("//span[contains(@class, 'select2-selection__placeholder')][contains(., 'Select Make')]");
    }

    public Locator getSearchBox(String setName) {
        return page.getByRole(AriaRole.SEARCHBOX, new Page.GetByRoleOptions().setName(setName));
    }

//    public Locator getSearchBox(String setName) {
//        return page.getByRole(AriaRole.SEARCHBOX, new Page.GetByRoleOptions().setName("Search for Make"));
//    }

    public Locator getSearchResult(String search) {
        return page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(search).setExact(true));
    }

    public Locator getSearchButton() {
        return page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Search")).first();
    }

    public Locator zeroSearchResult() {
        return page.getByText("Sorry, we couldn't");
    }

    public Locator exactMatchResult() {
        return page.getByText("Exact Match");
    }

    public static final String RESULT_TABLE_ROLE_XPATH = "//div[contains(@data-sortable-table, 'inventorySearchExact')]//div[@class='fl-table']";

}
