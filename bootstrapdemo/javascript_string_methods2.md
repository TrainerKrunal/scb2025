# JavaScript String Methods: Additional Methods and Descriptions

Here are more useful JavaScript string methods, along with their descriptions:

| Method                | Description                                                                                           |
|-----------------------|-------------------------------------------------------------------------------------------------------|
| `String.lastIndexOf`  | Returns the index within the string of the last occurrence of the specified value, or -1 if not found. |
| `String.match`        | Returns a list of matches of a regular expression against a string.                                    |
| `String.matchAll`     | Returns an iterator of all matches of a regular expression against a string.                          |
| `String.padEnd`       | Returns a new string with some content padded to the end of the string.                               |
| `String.repeat`       | Returns a new string which contains the specified number of copies of the string.                     |
| `String.replace`      | Returns a new string with some or all matches of a regular expression replaced by a replacement string.|
| `String.search`       | Returns the index within the string of the first occurrence of the specified value, or -1 if not found.|
| `String.substring`    | Returns a new string containing the characters of the string from the given index to the end of the string.|
| `String.trim`         | Returns a new string with the leading and trailing whitespace removed.                                 |
| `String.trimEnd`      | Returns a new string with the trailing whitespace removed.                                             |
| `String.trimStart`    | Returns a new string with the leading whitespace removed.                                              |

## Examples

```js
const str = "  Hello, World!  ";

console.log(str.lastIndexOf("l"));      // 10
console.log(str.match(/l/g));           // [ 'l', 'l', 'l' ]
console.log([...str.matchAll(/l/g)]);   // Array of match objects
console.log(str.padEnd(20, "*"));       // "  Hello, World!  ****"
console.log(str.repeat(2));             // "  Hello, World!    Hello, World!  "
console.log(str.replace("World", "JS")); // "  Hello, JS!  "
console.log(str.search(/World/));       // 9
console.log(str.substring(2, 7));       // "Hello"
console.log(str.trim());                // "Hello, World!"
console.log(str.trimEnd());             // "  Hello, World!"
console.log(str.trimStart());           // "Hello, World!  "
```

These methods help you manipulate and analyze strings more effectively in JavaScript.
