Feature: Validating Place APIs
  @AddPlace @Regression
  Scenario Outline: Verify if Place is being added successfully using AddPlaceAPI
    Given Add Place Payload with "<name>" "<language>" "<address>"
    When user calls "addPlaceAPI" with "POST" http request
    Then the API call got success with status code 200
    And "status" in response body is "OK"
    And "scope" in response body is "APP"
    ##Extract placeID from above and place it below
    And verify_place_ID created maps to "<name>" using "getPlaceAPI"
    Examples:
      | name        | language | address            |
      | Frontline   | French   | 29, side layout    |
    #  | Green House | English  | 12, main street    |
     # | Sea View    | Spanish  | 45, beach road     |

  @DeletePlace @Regression
  Scenario: Verify DeletePlace functionality is working
    Given DeletePlace payload
    When user calls "deletePlaceAPI" with "POST" http request
    Then the API call got success with status code 200
    And "status" in response body is "OK"
