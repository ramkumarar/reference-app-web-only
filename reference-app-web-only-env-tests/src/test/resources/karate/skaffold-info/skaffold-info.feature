Feature: Info API endpoint

  Scenario: info resource returns service details
    Given url baseUrl + '/v1/info'
    When method get
    Then status 200
    And match response.serviceName == '#string'
    And match response.version == '#string'
    And match response.description == '#string'
    And match response.template == '#string'