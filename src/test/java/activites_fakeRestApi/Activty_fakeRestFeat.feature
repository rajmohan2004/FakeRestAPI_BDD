# Author Rajmohan T

Feature:CRUD Operations on FakeRestApi

Background:
  Given FakeRestAPI Base URI is set "https://fakerestapi.azurewebsites.net/"
  
Scenario:CRUD Operations on the Fake Rest API

When the I send POST request to create pet at "api/v1/Activities" 
Then the response status should be 200

When the I send GET request to get the pet at "api/v1/Activities/{id}" 
Then the response status should be 200

When the I send PUT request to update pet at "api/v1/Activities/{id}" 
Then the response status should be 200

When the I send DELETE request to delete the pet at "api/v1/Activities/{id}"
Then the response status should be 200



