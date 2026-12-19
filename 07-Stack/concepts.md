
# Stack - Core Concepts

## 1. Definition

Stack is a linear data structure that follows
LIFO (Last In, First Out).

The last inserted element is removed first.

## 2. Basic Operations

| Operation | Description | Time |
|---|---|---|
| push() | Insert element | O(1) |
| pop() | Remove top element | O(1) |
| peek() | Read top element | O(1) |
| isEmpty() | Check empty | O(1) |
| size() | Get number of elements | O(1) |

## 3. Java Implementation

```java
Stack<Integer> stack = new Stack<>();

stack.push(10);
stack.push(20);

stack.peek();  // 20
stack.pop();   // Removes 20
stack.isEmpty();
```

Import:

```java
import java.util.Stack;
```

## 4. Important Rules

1. Stack follows LIFO.
2. Duplicates are allowed.
3. Check isEmpty() before pop() and peek() when necessary.
4. peek() does not remove the element.
5. pop() removes and returns the top element.

## 5. Common Stack Applications

- Parentheses matching
- Expression evaluation
- Undo / Redo operations
- Backspace simulation
- Adjacent duplicate removal
- Monotonic Stack
- Next Greater Element
- Collision simulation
- Min Stack

## 6. Stack vs Queue

| Stack | Queue |
|---|---|
| LIFO | FIFO |
| push() | offer() |
| pop() | poll() |
| peek() | peek() |
