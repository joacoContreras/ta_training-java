@sorting
Feature: Product Sorting Functionality
  As a standard user of SauceDemo
  I want to sort products by different criteria
  So that I can easily find the items I am looking for

  Background:
    Given the user is on the SauceDemo login page
    And the user logs in as standard_user

  Scenario Outline: UC-<case> Sort by <sortOption>
    When the user selects "<sortOption>" in sorting dropdown
    Then items should be sorted according to "<sortOption>"

    Examples:
      | case | sortOption              |
      | 1    | Name (A to Z)           |
      | 2    | Name (Z to A)           |
      | 3    | Price (low to high)     |
      | 4    | Price (high to low)     |
