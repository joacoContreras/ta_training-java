package com.epam.training.joaquin_contreras.steps;

import static org.assertj.core.api.Assertions.assertThat;

import com.epam.training.joaquin_contreras.driver.DriverManager;
import com.epam.training.joaquin_contreras.pages.InventoryPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import java.util.Comparator;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class InventorySteps {

    private static final Logger logger = LoggerFactory.getLogger(InventorySteps.class);

    private InventoryPage getInventoryPage() {
        return new InventoryPage(DriverManager.getDriver());
    }

    @When("the user selects {string} in sorting dropdown")
    public void userSelectsInSortingDropdown(String optionText) {
        logger.info("Step: selecting '{}' in sorting dropdown", optionText);
        getInventoryPage().selectSortOption(optionText);
    }

    @Then("items should be sorted according to {string}")
    public void itemsShouldBeSortedAccordingTo(String sortOption) {
        logger.info("Step: verifying items are sorted according to '{}'", sortOption);
        InventoryPage inventoryPage = getInventoryPage();

        switch (sortOption) {
            case "Name (A to Z)" ->
                    assertItemsSorted(inventoryPage.getProductNames(), Comparator.naturalOrder(), "Product names");
            case "Name (Z to A)" ->
                    assertItemsSorted(inventoryPage.getProductNames(), Comparator.reverseOrder(), "Product names");
            case "Price (low to high)" ->
                    assertItemsSorted(inventoryPage.getProductPrices(), Comparator.naturalOrder(), "Product prices");
            case "Price (high to low)" ->
                    assertItemsSorted(inventoryPage.getProductPrices(), Comparator.reverseOrder(), "Product prices");
            default -> throw new IllegalArgumentException("Unsupported sorting option: " + sortOption);
        }
    }

    private <T extends Comparable<? super T>> void assertItemsSorted(
            List<T> actualItems, Comparator<? super T> comparator, String description) {
        assertThat(actualItems)
                .as("%s should not be empty", description)
                .isNotEmpty();

        List<T> expectedItems = actualItems.stream().sorted(comparator).toList();
        logger.info("Expected: {}, Actual: {}", expectedItems, actualItems);
        assertThat(actualItems)
                .as("%s should be sorted", description)
                .containsExactlyElementsOf(expectedItems);
    }
}
