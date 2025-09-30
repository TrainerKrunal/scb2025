# JavaScript Function Expressions and Named Function Expressions

## Function Expression
A function expression is a way to define a function inside an expression, usually assigned to a variable. Function expressions can be anonymous (without a name) or named.

**Syntax:**
```js
const greet = function() {
  console.log("Hello!");
};

greet(); // Output: Hello!
```

Here, the function is assigned to the variable `greet`. You can call the function using the variable name.

## Named Function Expression
A named function expression is similar to a function expression, but the function has its own name. This name is only available inside the function itself (useful for recursion or debugging).

**Syntax:**
```js
const factorial = function fact(n) {
  if (n <= 1) return 1;
  return n * fact(n - 1); // Uses the function's own name
};

console.log(factorial(5)); // Output: 120
```

In this example, `fact` is the function's name, but you call it using the variable `factorial`. The name `fact` is only accessible inside the function body.

## Example of Named Function Expression in Use
```js
// Named Function Expression
y = function subtract(a, b) {
    return a - b;
};

function myFunction1() {
    document.getElementById("demo2").innerHTML = y(4, 3);
}
```

## Key Points
- Function expressions can be anonymous or named.
- Named function expressions are useful for recursion and debugging.
- Function expressions are not hoisted, so they cannot be used before they are defined.

Use function expressions to create flexible and powerful code structures in JavaScript.
