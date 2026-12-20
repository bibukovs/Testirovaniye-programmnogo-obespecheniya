Feature: Credit API Testing

  Scenario: Create a credit
    Given the credit service is running
    When I send a POST request to "/api/create" with body:
      """
      {
        "email": "test@example.com",
        "amount": 10000
      }
      """
    Then the response status code should be 201
    And the response body should contain "Card created successfully"