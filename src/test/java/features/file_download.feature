Feature: File Download and Article Search
  I am a User
  I want to search article download a file
  To see if the search is correct and  download is successful

  Scenario: Search article and download file as PDF
    Then The main page is displayed
    When I input 'Sun Wukong' in the search field
    And I click the search button
    Then The article page for 'Sun Wukong' is displayed
    When I click on the tools menu dropdown button
    And I click the DOWNLOAD_AS_PDF option from the tools menu
    Then The download file for 'Sun_Wukong' is displayed
    When I click on the download button
    Then The file should be downloaded successfully
