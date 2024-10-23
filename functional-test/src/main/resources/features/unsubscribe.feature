Feature: Test unsubscribe endpoint

  Scenario: Unsubscribe API
    When I send a PUT request to "/unsubscribe/123"
    Then the response status code should be 202

  Scenario: Get List Mail API
    When I send a PUT request to "/unsubscribe/123"
    Then the response status code should be 403
