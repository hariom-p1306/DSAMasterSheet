
# Stack - Problem Solving & Learning

## Stack Practice Roadmap

### Level 1 - Stack Fundamentals

- [x] LC 20 - Valid Parentheses
- [x] LC 225 - Implement Stack using Queues
- [x] LC 232 - Implement Queue using Stacks
- [x] LC 155 - Min Stack

### Level 2 - Stack Applications

- [x] LC 682 - Baseball Game
- [x] LC 1047 - Remove All Adjacent Duplicates In String
- [x] LC 1544 - Make The String Great
- [x] LC 844 - Backspace String Compare

### Level 3 - Medium

- [ ] LC 150 - Evaluate Reverse Polish Notation
- [ ] LC 394 - Decode String

---

# Level 1 - Stack Fundamentals

## 1. LC 20 - Valid Parentheses

**Pattern:** Matching Brackets using Stack

### What I Learned
- Stack follows LIFO (Last In, First Out).
- Opening brackets are pushed into Stack.
- Closing brackets are compared with the top element.
- The most recently opened bracket must close first.

### Important Logic
- Opening bracket: push().
- Closing bracket: check isEmpty(), then compare peek().
- If brackets match: pop().
- At the end, Stack must be empty.

### Important Observations
- Check Stack empty before pop() or peek().
- Correct order of brackets is important.
- Matching brackets alone is not enough; nesting must also be correct.

### Complexity
Time: O(n)
Space: O(n)

---

## 2. LC 225 - Implement Stack using Queues

**Pattern:** Data Structure Implementation

### What I Learned
- Queue follows FIFO.
- Stack follows LIFO.
- A Queue can simulate Stack behaviour using two Queues.

### Important Logic
- Insert the new element into q2.
- Transfer all existing q1 elements into q2.
- Swap q1 and q2 references.
- The newest element stays at the front of q1.

### Important Observation
Swapping is used to keep q1 as the main Queue and q2 as the empty temporary Queue.

### Complexity
push(): O(n)
pop(): O(1)
top(): O(1)
empty(): O(1)

---

## 3. LC 232 - Implement Queue using Stacks

**Pattern:** Data Structure Implementation

### What I Learned
- Two Stacks can simulate Queue behaviour.
- stack1 stores incoming elements.
- stack2 stores elements in reverse order for removal.

### Important Logic
- push(): Insert into stack1.
- pop(): If stack2 is empty, transfer all elements from stack1 to stack2, then pop.
- peek(): Same transfer logic, but use peek().
- empty(): Both Stacks must be empty.

### Important Observations
- Do not transfer stack1 while stack2 still contains older elements.
- Queue must follow FIFO even though both underlying structures follow LIFO.
- Individual transfer can take O(n), but operations are amortized O(1).

### Complexity
push(): O(1)
pop(): Amortized O(1)
peek(): Amortized O(1)
empty(): O(1)

---

## 4. LC 155 - Min Stack

**Pattern:** Auxiliary Stack

### What I Learned
- Normal Stack stores all elements.
- minStack tracks minimum values.
- getMin() can return the minimum in O(1).

### Important Logic
- Push every value into the normal Stack.
- Push into minStack when it is empty or the new value is <= current minimum.
- During pop(), compare both Stack tops.
- If both tops are equal, pop from minStack too.
- Always pop from the normal Stack.

### Important Observations
- Use <= instead of < to handle duplicate minimum values.
- Previous minimum values are preserved in minStack.
- Do not remove an element from minStack when the normal Stack top is not the current minimum.

### Complexity
push(): O(1)
pop(): O(1)
top(): O(1)
getMin(): O(1)
Space: O(n)

---

# Level 2 - Stack Applications

## 5. LC 682 - Baseball Game

**Pattern:** Stack-based Simulation

### What I Learned
- Stack can maintain a history of scores.
- Different operations modify the previous scores.

### Important Logic
- Integer: Push new score.
- C: Cancel the previous score using pop().
- D: Double the previous score and push it.
- +: Add the previous two scores and push the result.

### Important Observations
- Use peek() when the previous score must remain.
- Use pop() when the previous score must be removed.
- For +, temporarily pop the top, read the next top, restore the first score, then push the sum.
- Use Integer.parseInt() to convert numeric String tokens into int.
- Use equals() for String comparison, not ==.

### Mistake I Learned From
Using pop() for the D operation removed the original score. This caused an EmptyStackException later during the + operation.

Correct idea: Read the previous score with peek() and push its double.

### Complexity
Time: O(n)
Space: O(n)

---

## 6. LC 1047 - Remove All Adjacent Duplicates In String

**Pattern:** Adjacent Duplicate Removal

### What I Learned
- Compare the current character with Stack top.
- If both are equal, remove the previous character.
- Otherwise, push the current character.

### Important Logic
- If Stack is not empty and peek() == current character: pop().
- Otherwise: push().

### Important Observations
- Use char comparison with ==.
- String characters can be accessed using charAt() or toCharArray().
- StringBuilder can build the final answer.
- StringBuilder can also simulate Stack behaviour using append(), charAt() and deleteCharAt().

### Complexity
Time: O(n)
Space: O(n)

---

## 7. LC 1544 - Make The String Great

**Pattern:** Adjacent Character Cancellation

### What I Learned
- Remove adjacent characters when they represent the same alphabet in opposite cases.
- Example: aA, Aa, bB and Bb.

### Important Logic
- Compare the current character with Stack top.
- Remove both when one is uppercase and the other is lowercase of the same alphabet.
- Otherwise, push the current character.

### Important Observations
- Character comparison uses ==.
- Character.isUpperCase() and Character.isLowerCase() can identify cases.
- Math.abs(stack.peek() - ch) == 32 works for English uppercase/lowercase letter pairs in Java.
- StringBuilder is not a Stack, but can simulate Stack behaviour.

### Complexity
Time: O(n)
Space: O(n)

---

## 8. LC 844 - Backspace String Compare

**Pattern:** String Simulation using Stack

### What I Learned
- '#' represents a backspace.
- A backspace removes the previous character.
- If Stack is empty, backspace does nothing.
- Process both strings independently, then compare the results.

### Important Logic
- Normal character: push().
- '#': if Stack is not empty, pop().
- Convert the processed Stack into a String.
- Compare both final strings.

### Important Observations
- Always check isEmpty() before pop().
- Use toCharArray() with correct capitalization.
- Use StringBuilder.append() to build the result.
- Use toString().equals() to compare StringBuilder contents.

### Mistakes I Learned From
- tocharArray() is incorrect; correct method is toCharArray().
- append(sb1) does not remove elements from Stack; append(m.pop()) is needed.
- StringBuilder.equals() is not suitable for comparing contents.
- Original input strings should not be compared directly; compare processed results.

### Complexity
Time: O(n + m)
Space: O(n + m)

---

# Key Java Methods Learned

| Method | Purpose |
|---|---|
| push() | Insert into Stack |
| pop() | Remove top |
| peek() | Read top without removing |
| isEmpty() | Check whether Stack is empty |
| equals() | Compare String contents |
| parseInt() | Convert String to int |
| toCharArray() | Convert String into char array |
| append() | Add content to StringBuilder |
| toString() | Convert StringBuilder to String |
| reverse() | Reverse StringBuilder |

---

# Pending Problems

- [ ] LC 150 - Evaluate Reverse Polish Notation
- [ ] LC 394 - Decode String
