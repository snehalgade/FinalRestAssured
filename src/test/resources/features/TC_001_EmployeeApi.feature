Feature: Test End to End Employee Apis
Scenario: Create new Employee
	When User create new employee without Authentication
	Then User validate response First name should be string type
	Then User validate response Content type should be "application/json"
	Then User validate response json schema
