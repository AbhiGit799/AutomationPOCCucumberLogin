Feature: Is it friday yet?
  Scenario Outline: Today is or is not friday
    Given today is "<day>"
    When I ask whether it's friday yet
    Then I should be told "<answer>"

    Examples:
      |  day    |   answer  |
      | Friday  |  TGIF     |
      | Sunday  |  Nope     |

