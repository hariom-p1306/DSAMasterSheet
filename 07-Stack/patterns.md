# Stack – Problem Solving Patterns

Stack follows **LIFO (Last In, First Out)**. It is useful when we need to maintain previous elements, process nested structures, remove recent elements, or find relationships between elements.

---

## Pattern 1: Matching Brackets

**Used in:**
- LC 20 – Valid Parentheses
- LC 1249 – Minimum Remove to Make Valid Parentheses

**Idea:**

Use Stack to match opening and closing brackets.

**Approach:**
- Push opening brackets into Stack.
- When a closing bracket appears, check the Stack top.
- If it matches, pop the opening bracket.
- If it does not match or Stack is empty, handle it as invalid.
- At the end, check whether unmatched opening brackets remain.

**Key Concept:** Last opened bracket must be closed first.

---

## Pattern 2: Data Structure Simulation

**Used in:**
- LC 225 – Implement Stack using Queues
- LC 232 – Implement Queue using Stacks

**Idea:**

Use one data structure's operations to simulate the behaviour of another data structure.

**Approach:**
- Understand the difference between FIFO and LIFO.
- Use two Queues to implement Stack behaviour.
- Use two Stacks to implement Queue behaviour.
- Arrange elements so that the required element is available for removal.

**Key Concept:** Change the order of elements to achieve the required behaviour.

---

## Pattern 3: Auxiliary Stack

**Used in:**
- LC 155 – Min Stack

**Idea:**

Maintain an additional Stack to store useful information and make operations efficient.

**Approach:**
- Use one normal Stack to store all elements.
- Use another Stack to track minimum values.
- Update the auxiliary Stack during push and pop.
- Retrieve the minimum without traversing the entire Stack.

**Key Concept:** Maintain extra information to achieve O(1) operations.

---

## Pattern 4: Stack-based Simulation

**Used in:**
- LC 682 – Baseball Game
- LC 735 – Asteroid Collision

**Idea:**

Use Stack to maintain previous states and process new operations based on existing elements.

**Approach:**
- Push new values when no removal or collision is required.
- Use peek() to inspect the most recent element.
- Use pop() when an element needs to be removed.
- Continue processing until the current operation is resolved.

**Key Concept:** The latest stored element can affect the current operation.

---

## Pattern 5: Adjacent Character Cancellation

**Used in:**
- LC 1047 – Remove All Adjacent Duplicates In String
- LC 1544 – Make The String Great
- LC 1209 – Remove All Adjacent Duplicates in String II

**Idea:**

Remove adjacent characters when they satisfy a specific cancellation condition.

**Approach:**
- Traverse the string character by character.
- Compare the current character with Stack top.
- If the cancellation condition is satisfied, pop the Stack top.
- Otherwise, push the current character.
- For LC 1209, maintain character frequency along with the Stack.

**Key Concept:** Removing one pair can create another adjacent pair, so process dynamically.

---

## Pattern 6: Backspace / Deletion Simulation

**Used in:**
- LC 844 – Backspace String Compare
- LC 2390 – Removing Stars From a String

**Idea:**

Use Stack to simulate deletion of the most recently added character.

**Approach:**
- Push normal characters into Stack.
- When a deletion symbol appears, remove the previous character.
- If Stack is empty, handle deletion according to the problem conditions.
- Build the final processed string.

**Key Concept:** A deletion operation affects the most recently added character.

---

## Pattern 7: Expression Evaluation and Nested Structures

**Used in:**
- LC 150 – Evaluate Reverse Polish Notation
- LC 394 – Decode String

**Idea:**

Use Stack to process expressions or nested structures in the correct order.

**Approach:**
- For expression evaluation, push operands into Stack.
- When an operator appears, pop the required operands.
- Perform the operation and push the result back.
- For nested structures, maintain previous strings and repetition counts using Stack.

**Key Concept:** Stack helps process expressions and nested operations in the required order.

---

## Pattern 8: Monotonic Stack

**Used in:**
- LC 496 – Next Greater Element I
- LC 739 – Daily Temperatures
- LC 901 – Online Stock Span
- LC 503 – Next Greater Element II

**Idea:**

Maintain elements in increasing or decreasing order inside Stack to efficiently find the next greater or smaller element.

**Approach:**
- Traverse the array.
- Compare the current element with Stack top.
- Pop elements while the required monotonic condition is violated.
- Use the current element to resolve previous elements when applicable.
- Push the current index or value into Stack.

**Key Concept:** Each element is generally pushed and popped at most once, giving O(n) time complexity.

---

## Pattern 9: Previous / Next Greater or Smaller Element

**Used in:**
- LC 496 – Next Greater Element I
- LC 739 – Daily Temperatures
- LC 503 – Next Greater Element II
- LC 84 – Largest Rectangle in Histogram

**Idea:**

Use a Monotonic Stack to find the nearest greater or smaller element on either side.

**Approach:**
- Decide whether the problem asks for greater or smaller elements.
- Decide whether the required element is on the left or right.
- Maintain the appropriate increasing or decreasing Stack.
- Store indices when distance or position is required.

**Key Concept:** Monotonic Stack avoids repeatedly scanning the array.

---

## Pattern 10: Histogram / Boundary Contribution

**Used in:**
- LC 84 – Largest Rectangle in Histogram
- LC 42 – Trapping Rain Water

**Idea:**

Use Stack to identify boundaries that determine the width or amount of a region.

**Approach:**
- Maintain indices in a suitable Monotonic Stack.
- Identify previous and next boundaries.
- Calculate width or trapped water using the relevant heights.
- Update the maximum area or total water.

**Key Concept:** Previous and next smaller/greater boundaries help calculate contributions efficiently.

---

## Pattern Recognition Summary

| If the problem asks for... | Think about... |
|---|---|
| Matching brackets | Matching Brackets |
| Implementing one DS using another | Data Structure Simulation |
| Minimum / maximum in O(1) | Auxiliary Stack |
| Removing recent elements | Stack-based Simulation |
| Adjacent duplicate removal | Character Cancellation |
| Backspace or deletion | Deletion Simulation |
| Expression or nested string | Expression / Nested Structures |
| Next Greater / Smaller Element | Monotonic Stack |
| Nearest boundaries / Maximum Area | Histogram / Boundary Contribution |

---

## Important Complexity Observation

For many Stack problems:

- **Time Complexity:** O(n)
- **Space Complexity:** O(n)

For Monotonic Stack problems, each element is generally pushed and popped at most once, which helps achieve O(n) time complexity.