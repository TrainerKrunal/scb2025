# JavaScript Fetch API and Promise Demo

The Fetch API is used to make HTTP requests in JavaScript. It returns a Promise, which allows you to handle asynchronous operations easily.

## Example: Fetching Data from an API

```html
<!DOCTYPE html>
<html>
<head>
    <title>Fetch API and Promise Demo</title>
</head>
<body>
    <h2>Fetch API Demo</h2>
    <button onclick="fetchData()">Fetch User</button>
    <div id="result"></div>

    <script>
    function fetchData() {
        // Using Fetch API to get data from a public API
        fetch('https://jsonplaceholder.typicode.com/users/1')
            .then(function(response) {
                // The response is a Promise, so we return response.json()
                return response.json();
            })
            .then(function(data) {
                // This .then() receives the parsed JSON data
                document.getElementById('result').innerHTML =
                    `<strong>Name:</strong> ${data.name}<br><strong>Email:</strong> ${data.email}`;
            })
            .catch(function(error) {
                // Handle any errors
                document.getElementById('result').innerHTML = 'Error: ' + error;
            });
    }
    </script>
</body>
</html>
```

## How it works
- `fetch(url)` returns a Promise.
- The first `.then()` handles the response and parses it as JSON.
- The second `.then()` uses the data.
- `.catch()` handles any errors.

This is a simple demo to show how Fetch API and Promises work together in JavaScript.
