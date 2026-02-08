Feature: Object API validation

  Scenario Outline: Verify an item can be created
    Given an item with name "<name>"
    And CPU model "<cpu>"
    And price "<price>"
    When the request to add the item is made
    Then response status should be 200
    And the item name should be "<name>"
    Examples:
      | name                 | cpu           | price   |
      | Apple MacBook Pro 16 | Intel Core i9 | 1849.99 |
      | MacBook Air M2       | Apple M2      | 1299    |
      | Dell XPS 15          | Intel i7      | 1499.50 |
      | Lenovo ThinkPad X1   | Intel i5      | 999     |

  Scenario Outline: Fail to create an item with invalid data
    Given an item with name "<name>"
    And CPU model "<cpu>"
    And price "<price>"
    When the request to add the item is made
    Then response status should be 400
    Then error message should contain "<error_message>"
    Examples:
      | name | cpu | price | error_message          |
      |      | i7  | 1000  | Name is required       |
      | Test |     | 1000  | CPU model is required  |
      | Test | i5  | -500  | Price must be positive |

  Scenario Outline: Ability to return an item
    Given an item with name "<name>"
    And CPU model "<cpu>"
    And price "<price>"
    When the request to add the item is made
    And I request the item by id
    Then response status should be 200
    Examples:
      | name        | cpu | price |
      | Test Device | M2  | 999   |
      | QA Laptop   | i7  | 1200  |


  Scenario: Ability to list multiple items
    When I request all objects
    Then response status should be 200

  Scenario: Request non-existing object
    When I request invalid id
    Then response status should be 404
