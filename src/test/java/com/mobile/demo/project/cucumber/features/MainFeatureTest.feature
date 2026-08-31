Feature: MainFeatureTest.feature

  @Test
  Scenario: Test scenario
    Given The user installs the application
    When Click GET STARTED button
    And Insert the credentials "111707", "amationDev", "P@ssword08"
    And Click Login
    Then The user is taken to the Location selection screen