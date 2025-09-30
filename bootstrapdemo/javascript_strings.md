# JavaScript Strings: Methods and Descriptions

JavaScript strings are sequences of characters used to represent text. The String object provides many useful methods for working with strings. Below are some commonly used string methods and their descriptions:

| Method              | Description                                                                                   |
|---------------------|-----------------------------------------------------------------------------------------------|
| `String.charAt`     | Returns a string representing the character at the given index.                                |
| `String.charCodeAt` | Returns a number representing the UTF-16 code unit value of the character at the given index. |
| `String.concat`     | Returns a new string containing the concatenation of the given strings.                       |
| `String.endsWith`   | Returns true if the string ends with the given string, otherwise false.                       |
| `String.includes`   | Returns true if the string contains the given string, otherwise false.                        |
| `String.indexOf`    | Returns the index within the string of the first occurrence of the specified value, or -1 if not found. |
| `String.startsWith` | Returns true if the string starts with the given string, otherwise false.                     |
| `String.toLowerCase`| Returns a new string with all the uppercase characters converted to lowercase.                |
| `String.toUpperCase`| Returns a new string with all the lowercase characters converted to uppercase.                |
| `String.toString`   | Returns the string representation of the specified object.                                    |

## Examples

```js
const str = "Hello, World!";

console.log(str.charAt(0));        // "H"
console.log(str.charCodeAt(0));    // 72
console.log(str.concat(" JS"));    // "Hello, World! JS"
console.log(str.endsWith("!"));    // true
console.log(str.includes("World")); // true
console.log(str.indexOf("o"));     // 4
console.log(str.startsWith("He")); // true
console.log(str.toLowerCase());    // "hello, world!"
console.log(str.toUpperCase());    // "HELLO, WORLD!"
console.log(str.toString());       // "Hello, World!"
```

Use these methods to manipulate and inspect strings in JavaScript programs.
