@dropdown
  Feature:
    @ddvalidation
    Scenario: Validate the dropdown
      Given user logged into page
      When user clicked on dropdown
      Then all options should be displayed and sort price low to high

    @newTabValidation
    Scenario: Validate the new tab
      Given user logged into page
      When user click on new tab
      Then he is able to switch to new tab