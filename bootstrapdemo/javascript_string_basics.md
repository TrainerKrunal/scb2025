# JavaScript Strings: Storing, Manipulating, and Common Methods

JavaScript strings are used for storing and manipulating text. Strings are created by enclosing text in quotes. Here is the basic syntax:

```js
var str = "company";
```

Below are some common scenarios, code examples, and their outputs:

| Scenario                                      | Code Example                | Output     |
|-----------------------------------------------|-----------------------------|------------|
| Find the length of a string                   | `str.length`                | 7          |
| Change to lower case                          | `str.toLowerCase()`         | company    |
| Change to upper case                          | `str.toUpperCase()`         | COMPANY    |
| Get character at specified index              | `str.charAt(3)` or `str[3]` | p          |
| Trim whitespace from both sides of a string   | `str.trim()`                | company    |
| Find a substring inside a string (index)      | `str.indexOf("pan")`       | 3          |
| Extract a substring (slice)                   | `str.slice(3)`              | pany       |

## Example Code

```js
var str = "company";

console.log(str.length);         // 7
console.log(str.toLowerCase());  // company
console.log(str.toUpperCase());  // COMPANY
console.log(str.charAt(3));      // p
console.log(str[3]);             // p
console.log(str.trim());         // company
console.log(str.indexOf("pan")); // 3
console.log(str.slice(3));       // pany
```

Use these methods to work with strings in JavaScript for various text processing tasks.
