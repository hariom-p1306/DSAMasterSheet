# Java DSA Revision – Hashing, Bit Manipulation & Comparison Methods

## Topics Covered
1. HashMap Fundamentals
2. `keySet()`, `values()` and `entrySet()`
3. Frequency Counting
4. LeetCode 136 – Single Number
5. LeetCode 137 – Single Number II
6. Bit Manipulation
7. Java Comparison Methods (`==`, `equals()`, etc.)

---

# 1. HashMap Fundamentals

HashMap stores data in Key-Value pairs.

```java
HashMap<Integer, Integer> map = new HashMap<>();

map.put(10, 2);
map.put(20, 3);
map.put(30, 1);
```

| Method | Purpose |
|---|---|
| `put(key, value)` | Insert or update |
| `get(key)` | Get value using key |
| `containsKey(key)` | Check whether key exists |
| `containsValue(value)` | Check whether value exists |
| `getOrDefault(key, defaultValue)` | Get value or default |
| `remove(key)` | Remove entry |
| `size()` | Number of entries |
| `keySet()` | Return all unique keys |
| `values()` | Return all values |
| `entrySet()` | Return key-value pairs |

## 1.1 keySet()

`map.keySet()` returns all unique keys present in HashMap.

```java
for (int num : map.keySet()) {
    System.out.println(num);
}
```

Important:
- `num` represents the key.
- HashMap does not guarantee insertion order.
- Duplicate keys are not allowed.

## 1.2 values()

`map.values()` returns all values stored in HashMap.

```java
for (int freq : map.values()) {
    System.out.println(freq);
}
```

Limitation: We get only values, not their corresponding keys.

For example, if frequency is 1, we cannot directly identify which element has frequency 1 using only `values()`.

## 1.3 entrySet()

`entrySet()` provides both key and value together.

```java
for (Map.Entry<Integer, Integer> entry : map.entrySet()) {

    int num = entry.getKey();
    int freq = entry.getValue();

    if (freq == 1) {
        System.out.println(num);
    }
}
```

| Method | Returns |
|---|---|
| `keySet()` | Keys |
| `values()` | Values |
| `entrySet()` | Key + Value |

**Remember:** When both key and value are required, `entrySet()` is a useful choice.

---

# 2. Frequency Counting

Frequency counting means calculating how many times each element occurs in an array.

Example:

```java
int[] arr = {1, 2, 2, 3, 1, 2};

HashMap<Integer, Integer> map = new HashMap<>();

for (int num : arr) {
    map.put(num, map.getOrDefault(num, 0) + 1);
}

System.out.println(map);
```

Output:

```text
{1=2, 2=3, 3=1}
```

### Understanding getOrDefault()

```java
map.getOrDefault(num, 0) + 1
```

- If key exists, return its current frequency.
- If key does not exist, return 0.
- Add 1 to the returned value.
- Update the frequency using `put()`.

### Traditional approach

```java
for (int i = 0; i < arr.length; i++) {

    if (map.containsKey(arr[i])) {
        map.put(arr[i], map.get(arr[i]) + 1);
    } else {
        map.put(arr[i], 1);
    }
}
```

### Shorter approach

```java
for (int num : arr) {
    map.put(num, map.getOrDefault(num, 0) + 1);
}
```

Both approaches perform the same frequency-counting operation.

### Finding an element with frequency 1

```java
int val = 0;

for (int num : map.keySet()) {

    if (map.get(num) == 1) {
        val = num;
        break;
    }
}
```

Explanation:
- `keySet()` gives each unique element.
- `map.get(num)` returns its frequency.
- `if (map.get(num) == 1)` checks whether it occurs once.
- `val = num` stores the element.
- `break` terminates the loop.

Important: If multiple elements have frequency 1, this code returns the first one encountered in HashMap iteration order, not necessarily the smallest or first in the original array.

---

# 3. LeetCode 136 – Single Number

**Problem:** Every element appears twice except one element. Find that single element.

Example:

```text
Input:  [4, 1, 2, 1, 2]
Output: 4
```

## Approach 1: HashMap Frequency Counting

```java
class Solution {
    public int singleNumber(int[] nums) {

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        for (int num : map.keySet()) {
            if (map.get(num) == 1) {
                return num;
            }
        }

        return 0;
    }
}
```

### Complexity

| Complexity | Value |
|---|---|
| Time | O(n) average |
| Space | O(n) |

## Approach 2: XOR

```java
class Solution {
    public int singleNumber(int[] nums) {

        int ans = 0;

        for (int num : nums) {
            ans ^= num;
        }

        return ans;
    }
}
```

### XOR Properties

| Operation | Result |
|---|---|
| `a ^ a` | 0 |
| `a ^ 0` | a |
| `a ^ b ^ a` | b |

Why does XOR work?

Every duplicate number cancels itself because:

```text
a ^ a = 0
```

Only the single number remains.

### Complexity

| Complexity | Value |
|---|---|
| Time | O(n) |
| Space | O(1) |

**Learning:** LeetCode 136 can be solved optimally using XOR.

---

# 4. LeetCode 137 – Single Number II

**Problem:** Every element appears three times except one element that appears once. Find the single element.

Example:

```text
Input:  [2, 2, 3, 2]
Output: 3
```

## Approach 1: HashMap Frequency Counting

```java
class Solution {
    public int singleNumber(int[] nums) {

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        for (int num : map.keySet()) {
            if (map.get(num) == 1) {
                return num;
            }
        }

        return 0;
    }
}
```

Complexity:

- Time: O(n) average
- Space: O(n)

Limitation: HashMap stores frequencies for distinct elements, so auxiliary space can grow with input size.

---

# 5. Bit Manipulation – Bit Counting Approach

**Goal:** Solve LeetCode 137 using O(1) extra space.

### Step 1: Understand Binary

```text
2 = 0010
2 = 0010
3 = 0011
2 = 0010
```

Count the number of set bits (1s) at every bit position.

| Bit Position | Number of 1s | Remainder after % 3 |
|---|---:|---:|
| 0 | 1 | 1 |
| 1 | 4 | 1 |
| 2 | 0 | 0 |
| 3 | 0 | 0 |

The remaining bits form:

```text
0011 = 3
```

### Java Code

```java
class Solution {
    public int singleNumber(int[] nums) {

        int ans = 0;

        for (int i = 0; i < 32; i++) {

            int count = 0;

            for (int num : nums) {

                if ((num & (1 << i)) != 0) {
                    count++;
                }
            }

            if (count % 3 != 0) {
                ans |= (1 << i);
            }
        }

        return ans;
    }
}
```

### Line-by-Line Explanation

**1. Initialize answer**

```java
int ans = 0;
```

Stores the final single number.

**2. Iterate through all 32 bit positions**

```java
for (int i = 0; i < 32; i++)
```

Java int contains 32 bits, including the sign bit.

**3. Count set bits**

```java
int count = 0;
```

Counts the number of 1s at the current bit position.

**4. Shift operation**

```java
1 << i
```

Left-shifts binary 1 by i positions.

| i | 1 << i | Binary |
|---|---:|---|
| 0 | 1 | 0001 |
| 1 | 2 | 0010 |
| 2 | 4 | 0100 |
| 3 | 8 | 1000 |

**5. Bitwise AND**

```java
(num & (1 << i)) != 0
```

Checks whether the current bit position of `num` is set to 1.

Example:

```text
num      = 0011
1 << 1   = 0010
           ----
AND      = 0010
```

Since the result is not zero, increment the count.

```java
count++;
```

**6. Modulo operation**

```java
if (count % 3 != 0)
```

If the number of set bits is not divisible by 3, the single element has a 1 at this bit position.

**7. Bitwise OR**

```java
ans |= (1 << i);
```

Sets the corresponding bit in the answer.

### Complexity

| Complexity | Value |
|---|---|
| Time | O(32 × n) = O(n) |
| Extra Space | O(1) |

Important:
- O(1) time is not possible for an arbitrary unsorted input in this problem.
- O(1) space is possible.
- The loop always executes 32 times, independent of input size.

---

# 6. Other Approaches for LeetCode 137

| Approach | Time | Space |
|---|---|---|
| HashMap | O(n) average | O(n) |
| Bit Counting | O(32n) | O(1) |
| Ones and Twos | O(n) | O(1) |
| Sorting | O(n log n) | Depends on implementation |

## Ones and Twos – Bitmask Approach

```java
class Solution {
    public int singleNumber(int[] nums) {

        int ones = 0;
        int twos = 0;

        for (int num : nums) {

            ones = (ones ^ num) & ~twos;

            twos = (twos ^ num) & ~ones;
        }

        return ones;
    }
}
```

Concept:

- `ones` maintains bits seen once.
- `twos` maintains bits seen twice.
- On the third occurrence, the bit gets removed from both states.
- After processing all elements, `ones` contains the single number.

Complexity:

- Time: O(n)
- Extra Space: O(1)

Note: This approach needs a separate binary dry run to understand the bitmask transitions.

## Sorting Approach

```java
class Solution {
    public int singleNumber(int[] nums) {

        Arrays.sort(nums);

        int i = 0;

        while (i < nums.length - 2) {

            if (nums[i] != nums[i + 1]) {
                return nums[i];
            }

            i += 3;
        }

        return nums[nums.length - 1];
    }
}
```

Sorting groups identical elements together.

Note: `Arrays.sort()` modifies the original array. Its auxiliary space is implementation-dependent.

---

# 7. Java Comparison Methods

Important distinction:

| Operator / Method | Purpose |
|---|---|
| `==` | Primitive value or object reference comparison |
| `.equals()` | Logical object equality, if implemented by the class |
| `Objects.equals(a,b)` | Null-safe equality comparison |
| `compareTo()` | Lexicographical or natural ordering comparison |

## 7.1 Primitive Comparison

```java
int a = 10;
int b = 10;

System.out.println(a == b); // true
```

Primitive types:

- int
- long
- double
- float
- char
- boolean
- short
- byte

For primitive values, use `==` for equality.

## 7.2 String Comparison

```java
String a = new String("Java");
String b = new String("Java");

System.out.println(a == b);      // false
System.out.println(a.equals(b)); // true
```

Why?

- `==` compares object references.
- `equals()` compares String content.

### Important String Methods

```java
a.equals(b);
a.equalsIgnoreCase(b);
a.compareTo(b);
a.compareToIgnoreCase(b);
```

`compareTo()`:
- 0 means equal.
- Negative means first String comes before second.
- Positive means first String comes after second.

## 7.3 Integer Wrapper Comparison

```java
Integer a = 100;
Integer b = 100;

System.out.println(a == b);      // true (commonly cached)
System.out.println(a.equals(b)); // true
```

```java
Integer x = 200;
Integer y = 200;

System.out.println(x == y);      // typically false
System.out.println(x.equals(y)); // true
```

Important: Java commonly caches Integer values from -128 to 127. Never depend on `==` for wrapper object value equality.

## 7.4 Objects.equals()

```java
String a = null;
String b = "Java";

System.out.println(Objects.equals(a, b)); // false
```

`Objects.equals()` safely handles null references.

But:

```java
a.equals(b);
```

Throws NullPointerException if `a` is null.

## 7.5 Array Comparison

```java
int[] a = {1, 2, 3};
int[] b = {1, 2, 3};

System.out.println(a == b); // false
```

Correct content comparison:

```java
System.out.println(Arrays.equals(a, b)); // true
```

For multidimensional arrays:

```java
int[][] x = {{1, 2}, {3, 4}};
int[][] y = {{1, 2}, {3, 4}};

System.out.println(Arrays.deepEquals(x, y)); // true
```

## 7.6 ArrayList Comparison

```java
ArrayList<Integer> a =
    new ArrayList<>(Arrays.asList(1, 2, 3));

ArrayList<Integer> b =
    new ArrayList<>(Arrays.asList(1, 2, 3));

System.out.println(a.equals(b)); // true
```

ArrayList equality:
- Compares elements.
- Order matters.

## 7.7 HashSet Comparison

```java
HashSet<Integer> a =
    new HashSet<>(Arrays.asList(1, 2, 3));

HashSet<Integer> b =
    new HashSet<>(Arrays.asList(3, 2, 1));

System.out.println(a.equals(b)); // true
```

HashSet equality:
- Compares elements.
- Order does not matter.

## 7.8 HashMap Comparison

```java
HashMap<Integer, Integer> a = new HashMap<>();
a.put(1, 10);
a.put(2, 20);

HashMap<Integer, Integer> b = new HashMap<>();
b.put(2, 20);
b.put(1, 10);

System.out.println(a.equals(b)); // true
```

HashMap equality compares key-value mappings, not insertion order.

## 7.9 Important Collection Methods

| Method | Purpose |
|---|---|
| `contains()` | Check whether collection contains an element |
| `containsKey()` | Check whether HashMap contains a key |
| `containsValue()` | Check whether HashMap contains a value |
| `equals()` | Compare logical contents |
| `hashCode()` | Hash code used by hash-based collections |

Important: HashMap and HashSet use `hashCode()` and `equals()` to identify matching keys/elements. Equal objects must have equal hash codes.

---

# 8. Quick Revision Cheat Sheet

| Situation | What to use |
|---|---|
| Compare int values | `a == b` |
| Compare long values | `a == b` |
| Compare char values | `a == b` |
| Compare boolean values | `a == b` |
| Compare String content | `a.equals(b)` |
| Ignore String case | `a.equalsIgnoreCase(b)` |
| Compare String ordering | `a.compareTo(b)` |
| Compare Integer objects | `a.equals(b)` |
| Null-safe comparison | `Objects.equals(a,b)` |
| Compare array content | `Arrays.equals(a,b)` |
| Compare 2D arrays | `Arrays.deepEquals(a,b)` |
| Compare ArrayList | `list1.equals(list2)` |
| Compare HashSet | `set1.equals(set2)` |
| Compare HashMap | `map1.equals(map2)` |

---

# 9. LeetCode Problems Covered

| Problem | Number | Concept |
|---|---:|---|
| Single Number | 136 | HashMap, XOR |
| Single Number II | 137 | Frequency, Bit Counting, Bitmask |

## Key Learnings

- HashMap stores key-value pairs.
- `keySet()` returns keys.
- `values()` returns values.
- `entrySet()` returns key-value pairs.
- `getOrDefault()` simplifies frequency counting.
- XOR cancels duplicate pairs.
- Bit Counting uses modulo 3 to identify a unique number.
- Ones and Twos maintain bit occurrence states.
- O(1) space does not mean O(1) time.
- `==` and `.equals()` have different purposes.
- Arrays require `Arrays.equals()` for content comparison.
- Collections have their own logical equality behavior.

## Revision Status

- [x] HashMap basics
- [x] keySet(), values(), entrySet()
- [x] Frequency counting
- [x] LeetCode 136 – Single Number
- [x] LeetCode 137 – Single Number II (Bit Counting)
- [ ] Ones and Twos – Detailed binary dry run
- [x] Java comparison methods

**Next Revision Target:** Continue Hashing with Contains Duplicate (217), Two Sum (1), Majority Element (169), and Intersection of Two Arrays (349).
