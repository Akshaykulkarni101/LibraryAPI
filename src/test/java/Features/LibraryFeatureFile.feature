Feature: Validate JsonPlaceHolder API's
Scenario Outline: Validate if JSONPlaceholder post is working correctly
		Given CreatePostAPI payload with "<title>" "<body>" and <userId>
		When user calls "CreatePostAPI" using "POST" http request
		Then the API call is success with status code 201
		And the "id" in the response body is present
		
		Given store the "id" from the response
		
		When user calls "GetPostAPI" using "GET" http request
		Then the API call is success with status code 404
		# JSONPlaceholder does not persist POST data, hence GET returns 404
		
		When  user calls "UpdatePostAPI" using "PATCH" http request
		Then the API call is success with status code 200
		
	 	When user calls "DeletePostAPI" using "DELETE" http request
	 	Then the API call is success with status code 200
		
Examples:
       | title     | body              | userId |
       | Kulkarni  | learn API testing | 1      |
       | Akshay    | learn Selenium    | 2      |
       | kik       | loop              | 3      |
      
      

		

      
  
	
		