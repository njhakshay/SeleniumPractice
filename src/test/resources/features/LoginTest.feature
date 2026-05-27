@regression
  Feature: User login test
    @sampleTest
    Scenario: testing user login
      Given user is on login page
      When user enters username and password
      Then user should see dashboard
